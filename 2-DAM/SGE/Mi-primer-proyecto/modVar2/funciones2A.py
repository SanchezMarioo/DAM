def procesar(*args):
    resultado = ""
    match args:
        case str(), int():
            resultado = args[0] + ";" + args[1]
        case str(), str():
            resultado = args[0] + "-" + args[1]
        case _:
            resultado = "Formato incorrecto"
    return resultado, len(args)
al_reves = lambda cadena : cadena[::-1]

sin_duplicados = lambda lista : set(lista)

print(sin_duplicados([1,2,3,4,4]))