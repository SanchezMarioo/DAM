class vegetal:
    totalV = 0

    def __init__(self, nombre, tipo, terrestre, reproduccion):
        self.nombre = nombre
        self.tipo = tipo
        self.terrestre = terrestre
        self.reproduccion = reproduccion
        self.totalV += 1

    def setVegetal(self):
        with open("vegetales.txt", "a") as f:
            f.write(self.nombre + "-" + self.tipo + "-" + str(self.terrestre) + "-" + self.reproduccion + "\n")

    def getVegetal(self):
        with open("vegetales.txt") as f:
            for linea in f.readlines():
                campos = linea.strip().split("-")
                nombre = campos[0]
                tipo = campos[1]
                terrestre = campos[2]
                reproduccion = campos[3]
                print(f"{nombre=} {tipo=} {nombre=} {terrestre=} {reproduccion=}")


v1 = vegetal("Manzano", "Arbol", True, "Gay")
v1.setVegetal()
v1.getVegetal()


class arbol(vegetal):
    def __init__(self, nombre, tipo, terrestre, reproduccion, caduca):
        super().__init__(nombre, tipo, terrestre, reproduccion)
        self.caduca = bool(caduca)

    def setVegetal(self):
        super().setVegetal()
        with open("vegetales.txt", "a") as f:
            f.write("-" + str(self.caduca))

    def __eq__(self, other):
        return self.caduca == other.caduca
