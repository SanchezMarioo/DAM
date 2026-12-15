def Cuantos(fun):
    def wrapper(*args, **kwargs):
        contador = 0
        cadena = args[0]
        for letra in cadena:
            if letra != '0':
                contador += 1
        return contador

    return wrapper


@Cuantos
def NoCeros(cadena):
    return cadena.lstrip("0")


print(NoCeros("00000000000m0rio000"))
