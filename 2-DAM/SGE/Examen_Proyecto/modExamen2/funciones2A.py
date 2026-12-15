def mezclar(*args):
    match (args):
        case int(), str():
            multiplicacion = args[1] * args[0]
        case str(), int():
            resultado = args[0] + args[1]
        case _:
            print("Error")


invertir = lambda x: x[::-1]
ordenar = lambda tupla: tuple(sorted(tupla))

print(ordenar((4, 1, 5, 2, 3)))

