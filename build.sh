#!/bin/bash
# Builds Phone-Designer.apk. Ubuntu packages: openjdk-21-jdk aapt apksigner zipalign libandroid-23-java dalvik-exchange
set -e
cd "$(dirname "$0")"
JAR=/usr/lib/android-sdk/platforms/android-23/android.jar
if [ ! -f signing.p12 ]; then # first build: make your own private signing key
  openssl rand -hex 16 | tr -d '\n' > signing-password.txt
  keytool -genkeypair -storetype PKCS12 -keystore signing.p12 -storepass "$(cat signing-password.txt)" -alias designer -keyalg RSA -keysize 2048 -validity 10950 -dname "CN=Phone Designer"
fi
rm -rf out; mkdir -p out/classes
javac -nowarn -source 8 -target 8 -bootclasspath $JAR -d out/classes $(find src -name '*.java')
dalvik-exchange --dex --min-sdk-version=24 --output=out/classes.dex out/classes
aapt package -f -M AndroidManifest.xml -S res -A assets -I $JAR -F out/raw.apk
(cd out && aapt add raw.apk classes.dex >/dev/null)
zipalign -p -f 4 out/raw.apk out/aligned.apk
apksigner sign --ks signing.p12 --ks-pass file:signing-password.txt --min-sdk-version 24 --out Phone-Designer.apk out/aligned.apk
rm -f Phone-Designer.apk.idsig
