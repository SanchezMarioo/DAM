def volcar_list(lista : list, /, *, dicc : dict = {"Defecto" : 100}):
    assert len(lista) > 0
    for item in range(0, len(lista) - 1, 2):
        clave = lista[item]
        valor = lista[item + 1]
        dicc[clave] = valor
    return dicc
print(volcar_list([1, 2, 3, 4]))