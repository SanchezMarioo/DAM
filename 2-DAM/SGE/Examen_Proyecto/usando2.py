def guardar(lista, /, *, diccionario=None):
    if diccionario is None:
        diccionario = {"Juan": 180}
    try:
        assert len(lista) > 0
        for i in range(0, len(lista) - 1, 2):
            diccionario[lista[i]] = lista[i + 1]
    except AssertionError:
        print("La lista no contiene ningún elemento.")
    else:
        print("La ejecuccion ha sido correcta")
        return diccionario


alturas = {}
diccionario = (guardar(["Ana", 175, "Luis", 182]))
print(diccionario.keys())
