import math

import math

from noEsCadena import noEsCadena


def resuelveEcuacion(a: float, b: float, c: float):
    valor: tuple
    try:
        assert a < 10
        if a == 0:
            print("No es una ecuación de segundo grado (a no puede ser 0).")
            return

        discriminante = b ** 2 - 4 * a * c

        if discriminante > 0:
            x1 = (-b + math.sqrt(discriminante)) / (2 * a)
            x2 = (-b - math.sqrt(discriminante)) / (2 * a)
            print(f"x1 = {x1}")
            print(f"x2 = {x2}")
            return (x1, x2)
        elif discriminante == 0:
            x = -b / (2 * a)
            print(f"Solución única: x = {x}")
            return (x,)
        else:
            print("La ecuación no tiene soluciones reales.")
            return (-1,)
    except TypeError:
        print("Operación no permitida para ese tipo de datos")
        return (-1,)
    except AssertionError:
        print("No se permiten valores mayores de 10 para ‘a’")
        return (-1,)
    except Exception:
        print("Ocurrio algo y no se pudo completar la operacion ")
        return (-1,)
    else:
        print("El programa ha podido calcular los resultados de la ecuación.")
    finally:
        print("Funcion resuelveEcuacionFinalizada")


def compruebaCadena(lista: list):
    for objeto in lista:
        tipo = type(objeto)

        if tipo != str:
            raise noEsCadena(objeto)


lista = ["lunes", "martes", "miercoles",4,"viernes", "sabado", "domingo"]
compruebaCadena(lista)
