
import modExamen1.funciones1B  as F1B
class noPepe(Exception):
    def __init__(self):
        pass


def insertar(tupla: tuple, /, *, diccionario: dict = {("Ana", 30)}):
    try:
        if tupla[0] == "Pepe":
            raise noPepe

        diccionario[tupla[0]] = tupla[1]
        return diccionario
    except noPepe:
        print("No puede ser pepe la clave")
    else:
        print("Se ejecuto correctamente")


edades = {}
while True:
    nombre = input("Dime el nombre: ").strip()
    if len(nombre) == 0:
        break
    edad = input("Dime la edad: ").strip()

    edades = insertar((nombre, edad), diccionario=edades)
print(edades)
print(F1B.resto(46,3))