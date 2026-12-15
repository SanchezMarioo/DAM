def por_diez(fun):
    def wrapper(*args, **kwargs):
        resultado = fun(*args, **kwargs)
        return resultado * 10
    return wrapper

@por_diez
def restar(a, b):
    return a - b


print(restar(4, 2))
