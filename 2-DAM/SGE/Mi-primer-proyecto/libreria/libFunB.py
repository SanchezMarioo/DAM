def Cuantos(funcion):
    def wrapper(*args,**kwargs):
        contador = 0
        cadena1 = funcion(*args,**kwargs)
        for caracter in cadena1:
            if caracter != '0':
                contador+=1
        return contador
    return wrapper
@Cuantos
def noCeros(cadena):
    return cadena.lstrip("0")
