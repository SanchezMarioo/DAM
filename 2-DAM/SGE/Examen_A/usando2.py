def guardar(lista: list, /, *, dicc: dict = {"Juan" : 180}):
    assert len(lista) > 0
    for i in range(0,len(lista) - 1, 2):
        dicc[lista[i+1]] = lista[i]
    return dicc
diccPr = {"Antonio" : 190}
print(guardar(["Alfonso",190, "Mario",80], dicc=diccPr))
