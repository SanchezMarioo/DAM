from libreria.libFunA import producto,doble
from libreria import libFunB as libB

def llamaFuncion(primero, /,*,segundo = 2):
    try:
        assert segundo != 0
        match primero:
            case [str(x),str(y)]:
                return doble(x,y)
            case [int(x), int(y), int(z)]:
                return producto(x,y,z)
            case [str(x)]:
                return libB.noCeros(x)
            case _:
                return "[Error] Los datos no tienen un formato valido."
    except TypeError:
        print("Tipos de datos no validos")
    except AssertionError:
        print("El segundo parametro debe de ser distinto a 0")
    except Exception:
        print("Se ha producido un error.")
    else:
        print("No se ha producido ningun error")
print(llamaFuncion([10,20,30],segundo=0))
print(llamaFuncion(["003403403"],segundo=1))
print(llamaFuncion([6,3,5],segundo=8))
print(llamaFuncion([12,'cinco'],segundo=3))
print(llamaFuncion(["Arriba", "Abajo"]))






