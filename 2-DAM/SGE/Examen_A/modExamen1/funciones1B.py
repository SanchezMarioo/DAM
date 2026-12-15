

def binario(fun):
    def wrapper(*args,**kwargs):
        return bin(fun(*args,**kwargs))
    return wrapper



@binario
def resto (a,b):
    return a % b
print(resto(2,1))
