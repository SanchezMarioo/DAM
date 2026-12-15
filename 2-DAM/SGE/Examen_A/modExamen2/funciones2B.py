

def cubo(fun):
    def wrapper(*args,**kwargs):
        resultado = fun(*args,**kwargs)
        return resultado ** 2
    return wrapper







@cubo
def mayor(a: int,b:int):
    if a > b:
        return a
    else:
        return b

print(mayor(2,3))