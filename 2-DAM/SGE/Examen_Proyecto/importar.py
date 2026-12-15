from libreria.libFunA import producto, doble
import libreria.libFunB as libB


def llamaFuncion(p1, /, *, p2=2):
    try:
        assert p2 != 0
        match p1:
            case [str(x), str(y)]:
                return doble(x, y)
            case [int(x), int(y), int(z)]:
                return producto(x,y,z)
            case[str(x)]:
                return libB.NoCeros(x)
            case _:
                print("ERROR: Introduzca un valor correcto.")
    except TypeError:
        print("ERROR: Se ha introducido un error de tipo")
        return 0
    except AssertionError:
        print("ERROR: El parametro 2 NO tiene que ser 0")
        return 0
    except Exception:
        print("ERROR: Se produjo una excepcion de tipo generico")
        return 0
print(llamaFuncion(["Arriba", "Abajo"]))