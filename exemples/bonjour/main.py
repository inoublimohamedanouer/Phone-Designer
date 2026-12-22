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
