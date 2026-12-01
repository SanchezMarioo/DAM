def calcular_area(nombreFigura):
    def calcular(b, h):
        match nombreFigura.lower():
            case "triangulo":
                return b*h/2
            case "cuadrado":
                return b*h
            case "rectángulo" | "rectangulo":
                return b * h
            case _:
                return None
    return calcular



fResto = lambda x,y : x % y


def mayusuculas(fun):
    def wrapper(*args, **kwargs):
        resultado = fun(*args, **kwargs)
        return resultado.upper()
    return wrapper

def concatena(cadena1, cadena2):
    return cadena1 + cadena2


def potencia(base,exponente,limite):
    if(base**exponente > limite):
        return exponente - 1
    else:
        return potencia(base,exponente + 1,limite)
def por5(numero):
    global valor
    valor = numero * 5
