# Phone Designer

**Créez des interfaces PyQt5 directement sur votre téléphone Android.**

🇹🇳 **Conçu avant tout pour les élèves tunisiens** qui apprennent Python et la création d'interfaces avec PyQt5.

Phone Designer est une application gratuite. Elle s'adresse d'abord aux élèves tunisiens et à leurs enseignants, surtout quand un ordinateur n'est pas toujours disponible. Elle reste ouverte à toute personne qui apprend PyQt5.

On dessine une fenêtre avec le doigt (boutons, zones de texte, listes, tableaux…), on récupère un vrai fichier `window.ui`, puis on écrit soi-même le code Python. Le même programme fonctionne sur le téléphone avec Pydroid 3 et sur un ordinateur avec PyQt5.

<p>
  <img src="docs/images/1-widgets.png" width="240" alt="La palette de widgets et la fenêtre en cours de création">
  <img src="docs/images/2-proprietes.png" width="240" alt="Les propriétés d'un bouton">
  <img src="docs/images/7-resultat.png" width="240" alt="Le programme terminé, qui affiche Bonjour Amira">
</p>

**[Télécharger la dernière version (APK)](../../releases/latest)**

## Sommaire

- [Fonctionnalités](#fonctionnalités)
- [Installer l'application](#installer-lapplication)
- [Préparer Pydroid 3 (une seule fois)](#préparer-pydroid-3-une-seule-fois)
- [Tutoriel : votre premier programme](#tutoriel--votre-premier-programme)
- [Utilisation sur ordinateur](#utilisation-sur-ordinateur)
- [En cas de problème](#en-cas-de-problème)
- [Compiler l'application](#compiler-lapplication)

## Fonctionnalités

- 10 widgets : `QLabel`, `QPushButton`, `QLineEdit`, `QCheckBox`, `QRadioButton`, `QComboBox`, `QListWidget`, `QTableWidget`, `QSpinBox`, `QTextEdit`
- Déplacement et redimensionnement au doigt, avec guides d'alignement
- Modification du nom (`objectName`), du texte, de la police, des couleurs et de la taille
- Annuler, rétablir et aperçu
- Enregistrement et ouverture de fichiers `.ui`
- Fonctionne sans connexion et ne demande aucune autorisation

L'application est en anglais. Les noms des boutons sont donc indiqués ici tels qu'ils apparaissent à l'écran.

## Installer l'application

Il faut Android 7 ou une version plus récente.

1. Ouvrez la page [Releases](../../releases/latest) sur votre téléphone et téléchargez le fichier `Phone-Designer.apk`.
2. Ouvrez le fichier téléchargé.
3. Si Android le demande, autorisez l'installation depuis votre navigateur.
4. Si Play Protect signale un développeur inconnu, c'est parce que l'application ne vient pas du Play Store. Choisissez d'installer quand même si vous faites confiance à cette source.

## Préparer Pydroid 3 (une seule fois)

Pydroid 3 ne propose plus PyQt5 : il utilise PySide6. Cette étape ajoute un petit adaptateur pour que le code PyQt5 habituel fonctionne sur le téléphone.

1. Installez **Pydroid 3** depuis le Play Store.
2. Dans Pydroid 3, ouvrez **Pip**, puis **Quick Install**, et installez **PySide6**. Pydroid peut demander d'installer aussi son extension *Pydroid repository plugin* : acceptez.
3. Dans Phone Designer, ouvrez **Files**, puis **Phone setup**, et touchez **Copy code**.
4. Dans Pydroid 3, créez un nouveau fichier, collez le code et lancez-le.
5. Le message « Setup is done » s'affiche : tout est prêt.

<img src="docs/images/3-phone-setup.png" width="240" alt="L'onglet Files avec Phone setup sélectionné">

## Tutoriel : votre premier programme

Nous allons créer une fenêtre qui demande un nom, puis affiche « Bonjour ».

### 1. Dessiner la fenêtre

Dans **Files**, touchez **New window**. Ouvrez ensuite **Widgets** et ajoutez les éléments ci-dessous en les touchant ou en les faisant glisser.

Touchez chaque élément dans la fenêtre pour ouvrir **Properties**, puis remplissez :

| Widget | `objectName` | Text |
| --- | --- | --- |
| Label | `lblNom` | Nom : |
| Line edit | `txtNom` | *(vide)* |
| Button | `btnBonjour` | Dire bonjour |
| Label | `lblMessage` | *(vide)* |

Respectez bien les `objectName` : ce sont les noms utilisés dans le code Python. Élargissez `lblMessage` pour que le message tienne en entier.

<img src="docs/images/2-proprietes.png" width="240" alt="Le bouton btnBonjour et ses propriétés">

### 2. Copier le programme de départ

1. Dans **Files**, choisissez **main.py** et touchez **Copy code**.
2. Dans Pydroid 3, collez le code dans un nouveau fichier.
3. Enregistrez-le sous le nom `main.py` dans un dossier réservé à ce projet.

<img src="docs/images/4-main.png" width="240" alt="Le fichier main.py dans l'onglet Files">

### 3. Écrire le code

Le programme de départ ouvre seulement la fenêtre. Ajoutez la fonction et reliez-la au bouton :

```python
#Pydroid run qt
from PyQt5.QtWidgets import QApplication
from PyQt5.uic import loadUi


def dire_bonjour():
    nom = w.txtNom.text()
    w.lblMessage.setText("Bonjour " + nom + " !")


app = QApplication([])
w = loadUi("window.ui")

w.btnBonjour.clicked.connect(dire_bonjour)

w.show()
app.exec_()
```

- `w.txtNom.text()` lit le texte saisi.
- `w.lblMessage.setText(...)` affiche un texte.
- `clicked.connect(...)` indique la fonction à lancer quand on touche le bouton.

### 4. Importer la fenêtre

1. Dans **Files**, choisissez **window.ui** et touchez **Copy code**.
2. Dans Pydroid 3, lancez `main.py`.
3. Touchez **Import window.ui** : le fichier est enregistré à côté de votre programme.

<p>
  <img src="docs/images/5-window-ui.png" width="240" alt="Le fichier window.ui dans l'onglet Files">
  <img src="docs/images/6-import.png" width="240" alt="L'écran d'importation de window.ui">
</p>

### 5. Tester

Écrivez un nom et touchez **Dire bonjour**.

<img src="docs/images/7-resultat.png" width="240" alt="Le résultat : Bonjour Amira !">

**Pour modifier la fenêtre plus tard :** copiez à nouveau `window.ui`, touchez **Import .ui** en haut de votre programme, puis relancez-le.

L'exemple complet se trouve dans [`exemples/bonjour`](exemples/bonjour). Sa fenêtre contient aussi un titre et des couleurs.

## Utilisation sur ordinateur

1. Installez PyQt5 : `pip install PyQt5`
2. Dans Phone Designer, utilisez **Save** pour enregistrer `main.py` et `window.ui`, puis transférez-les sur l'ordinateur.
3. Placez les deux fichiers dans le même dossier et, depuis ce dossier, lancez `python main.py`.

L'étape « Phone setup » n'est pas nécessaire sur ordinateur.

## En cas de problème

| Problème | Solution |
| --- | --- |
| `No module named 'PyQt5'` sur le téléphone | Refaites l'étape [Préparer Pydroid 3](#préparer-pydroid-3-une-seule-fois). |
| L'installation de `pyqt5` avec Pip échoue | C'est normal : Pydroid 3 ne le propose plus. Installez PySide6. |
| « The clipboard does not hold a .ui design » | Copiez d'abord `window.ui` depuis **Files**, puis touchez **Import**. |
| Le bouton ne fait rien | Vérifiez la ligne `clicked.connect(...)` et l'`objectName` du bouton. |
| `object has no attribute ...` | Le nom dans le code est différent de l'`objectName` dans la fenêtre. |
| La police est différente | Au premier lancement dans Pydroid 3, la police est téléchargée : il faut Internet une fois. |

**Limites actuelles :** pas de *layouts*, de menus ni de zones de groupe. Tous les boutons radio d'une fenêtre forment un seul groupe. L'adaptateur couvre les widgets courants et `loadUi`, mais pas toutes les fonctions de PyQt5.

## Compiler l'application

Sur Ubuntu 24.04 :

```bash
sudo apt install openjdk-21-jdk aapt apksigner zipalign libandroid-23-java dalvik-exchange
bash build.sh
```

Le premier lancement crée votre propre clé de signature (`signing.p12` et `signing-password.txt`). Gardez ces deux fichiers privés et sauvegardez-les : ils sont nécessaires pour publier une mise à jour.

L'interface se trouve dans `assets/index.html` et la partie Android dans `src/`.

## Crédits

Créé par Mohamed Anouer Inoubli, enseignant en algorithmique et programmation, avec l'aide de Claude.

Les polices incluses gardent leurs propres licences, disponibles dans `assets/fonts`.

Ce projet est indépendant. Il n'est ni affilié à Qt Company, Riverbank Computing ou Pydroid 3, ni approuvé par eux. Qt, PyQt et Pydroid sont cités uniquement pour indiquer la compatibilité.
