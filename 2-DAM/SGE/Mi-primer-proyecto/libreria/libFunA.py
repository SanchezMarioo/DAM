def verdad(*args):
    esFalso = False
    for argumento in args:
        if argumento == False:
            esFalso = True
            break
    return [esFalso, len(*args)]
producto = lambda a,b,c: a*b*c
doble = lambda textoPrimero,textoSegundo: textoPrimero + textoSegundo + textoPrimero + textoSegundo
