def verdad(*args):
    todos_verdaderos = True
    for arg in args:
        if not arg:
            todos_verdaderos = False
    return [todos_verdaderos, len(args)]


print(verdad(True, True, False))

producto = lambda x, y, z: x * y * z
doble = lambda c1, c2: c1 + c2 + c1 +c2

print(producto(1,2,3))
print(doble("Moncho", "Centimo"))