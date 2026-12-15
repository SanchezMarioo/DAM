def mezclar(*args):
    resultado = ""
    match args:
        case int(), str():
            resultado = args[1] * args[0]
        case str(), int():
            resultado = args[0] + args[1]
        case _:
            resultado = "No se ha hecho correctamente"


invertir = lambda a: a[::-1]
ordenar = lambda tupla : sorted(tupla)
print(ordenar((4,2,3)))