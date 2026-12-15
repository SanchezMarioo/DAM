import math


def flexible(*args):
    resultado = 0
    match args:
        case int(), int():
            resultado = args[0] * args[1]
        case int(), int(), int():
            resultado = args[0] * args[1] * args[2]
        case str(), str():
            resultado = args[0] + args[1]
        case str(), str(), str():
            resultado = args[0] + args[1] + args[2]
        case _:
            resultado = "Mensaje de error"
    return len(args), resultado


potencia = lambda numero, elevado: numero ** elevado
tupla = lambda lista: tuple(lista)

print(potencia(2, 4))
print(tupla([1, 2, 3]))

print(flexible(2,3,4))
