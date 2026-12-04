from excepcion import ExcepcionPersonalizada as personalizada


def tipos(par1, /, *, par2):
    try:
        match (par1, par2):
            case (int(), int()):
                if par1 == par2:
                    raise personalizada("Los numeros son iguales")
                return par1 / par2
            case (str(), str()):
                return len(par1 + par2)
            case (int(), str()) | (str(), int()):
                match (par1, par2):
                    case (int(), str()):
                        return par2[:par1]
                    case (str(), int()):
                        return par1[:par2]
            case _:
                raise personalizada("Los tipos no cuadran.")
    except ZeroDivisionError:
        print("La division no se puede hacer entre 0")
    except TypeError:
        print("Tipos de datos incorrecto")
    except personalizada as e:
        print(f"Salto la excepcion personalizada: {e}")
    except Exception:
        print("Excepcion generica")
    else:
        print("¡Vaya! No saltan ninguna excepcion")


print(tipos(2, par2=0))


def cuantos(p1, /, *, p2):
    try:
        assert p2 > len(p1)
        match p1:
            case (int(), int(), int(), int()):
                suma = 0
                for numero in p1:
                    suma += numero
                return suma
            case (int(), int(), int()):
                return (p1[0] * p1[1]) / p1[2]
            case (int(), int()):
                return p1[0] / p1[1]
            case _:
                print("Mensaje de error")
    except ZeroDivisionError:
        print("La division no se puede hacer entre 0")
    except TypeError:
        print("Tipos de datos incorrecto")
    except AssertionError:
        print("Error de asercion")
    except Exception as e:
        print(f"Excepcion generica {e}")
    else:
        print("Todo fue bieeeen.")
print(cuantos((2, 3, 4, 5), p2=10))