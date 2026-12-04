def decoradora(fun):
    def wrapper(*args, **kwargs):
        args = (args[0].strip(),)
        return fun(*args, **kwargs)

    return wrapper


@decoradora
def decorada(cadena):
    contador = 0
    print(cadena)
    for letra in cadena:
        if letra == "A" or letra == 'a':
            contador += 1
    return contador


print(decorada("            hola             "))


def binaria(fun):
    def wrapper(*args, **kwargs):
        resultado = bin(args[0])

        return fun(resultado, kwargs)

    return wrapper


@binaria
def suma(n1, n2):
    return n1 % n2


print(suma(5, 2))
