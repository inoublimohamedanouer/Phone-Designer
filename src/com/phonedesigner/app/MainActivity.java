package com.phonedesigner.app;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.IOException;
import java.io.OutputStream;

/** Shows the designer page and gives it real saving, copying and storage. */
public class MainActivity extends Activity {
    private static final int OPEN = 1, SAVE = 2;
    private WebView web;
    private ClipboardManager clipboard;
    private SharedPreferences store;
    private ValueCallback<Uri[]> chooser;
    private String pending;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        store = getSharedPreferences("designer", MODE_PRIVATE);
        if (state != null) pending = state.getString("pending");
        web = new WebView(this);
        web.setBackgroundColor(0);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setTextZoom(100);
        web.addJavascriptInterface(new Phone(), "Phone");
        web.setWebViewClient(new WebViewClient() {
            @Override
            @SuppressWarnings("deprecation")
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return true; // only the built-in page is ever shown
            }
        });
        web.setWebChromeClient(new WebChromeClient() {
            @Override
            public boolean onShowFileChooser(WebView view, ValueCallback<Uri[]> callback, FileChooserParams params) {
                if (chooser != null) chooser.onReceiveValue(null);
                chooser = callback;
                Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType("*/*");
                try {
                    startActivityForResult(i, OPEN);
                } catch (RuntimeException e) {
                    chooser = null;
                    callback.onReceiveValue(null);
                }
                return true;
            }
        });
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        out.putString("pending", pending);
    }

    @Override
    protected void onActivityResult(int request, int result, Intent data) {
        Uri uri = result == RESULT_OK && data != null ? data.getData() : null;
        if (request == OPEN && chooser != null) {
            chooser.onReceiveValue(uri == null ? null : new Uri[] {uri});
            chooser = null;
        } else if (request == SAVE) {
            boolean ok = false;
            if (uri != null && pending != null) {
                try (OutputStream o = getContentResolver().openOutputStream(uri, "wt")) {
                    o.write(pending.getBytes("UTF-8"));
                    ok = true;
                } catch (IOException | RuntimeException e) {
                    ok = false;
                }
            }
            pending = null;
            web.evaluateJavascript("window.saved&&saved(" + ok + ")", null);
        }
    }

    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        web.evaluateJavascript("window.goBack?goBack():false", new ValueCallback<String>() {
            @Override
            public void onReceiveValue(String handled) {
                if (!"true".equals(handled)) moveTaskToBack(true);
            }
        });
    }

    @Override
    protected void onDestroy() {
        web.destroy();
        super.onDestroy();
    }

    private class Phone {
        @JavascriptInterface
        public void copy(String text) {
            clipboard.setPrimaryClip(ClipData.newPlainText("code", text));
        }

        @JavascriptInterface
        public String paste() {
            ClipData c = clipboard.getPrimaryClip();
            if (c == null || c.getItemCount() == 0) return "";
            CharSequence t = c.getItemAt(0).coerceToText(MainActivity.this);
            return t == null ? "" : t.toString();
        }

        @JavascriptInterface
        public void keep(String state) {
            store.edit().putString("state", state).apply();
        }

        @JavascriptInterface
        public String kept() {
            return store.getString("state", "null");
        }

        @JavascriptInterface
        public void save(final String name, final String text) {
            runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    pending = text;
                    Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                    i.addCategory(Intent.CATEGORY_OPENABLE);
                    i.setType("application/octet-stream");
                    i.putExtra(Intent.EXTRA_TITLE, name);
                    try {
                        startActivityForResult(i, SAVE);
                    } catch (RuntimeException e) {
                        web.evaluateJavascript("window.saved&&saved(false)", null);
                    }
                }
            });
        }
    }
}
