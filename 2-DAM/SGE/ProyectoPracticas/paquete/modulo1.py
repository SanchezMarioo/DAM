import math


def contar(list: list):
    lista = tuple()
    valoresVerdades = 0
    valoresFalsos = 0
    for valor in list:
        if valor == True:
            valoresVerdades += 1
        elif valor == False:
            valoresFalsos += 1
        else:
            pass
    lista = (valoresVerdades, valoresFalsos)
    return lista


media = lambda x, y, z: (x + y + z) / 3
orden_inv = lambda list: list[::-1]


def flexible(*args):
    match args:
        case (int(), int()):
            resultado = args[0] * args[1]
            return len(args), resultado
        case (int(), int(), int()):
            resultado = args[0] * args[1] * args[2]
            return len(args), resultado
        case (str(), str()):
            resultado = args[0] + args[1]
            return len(args), resultado
        case (str(), str(), str()):
            resultado = args[0] + args[1] + args[2]
            return len(args), resultado
        case _:
            return "ERROR: Mensaje de error"


potencia = lambda x, y: math.pow(x, y)
lista = lambda lista: tuple(lista)

