
from modExamen1.funciones1A import flexible
class transporte:
    bultos = 0
    def __init__(self, emisor,receptor,material,peso):
        self.emisor = emisor
        self.receptor = receptor
        self. material = material
        self.peso = peso
        self.bultos+=1
    def resumen(self):
        print(f"{self.emisor=}, {self.receptor=}, {self.material=}, {self.peso=}")
    def unir(self):
        return flexible(self.emisor, self.receptor)
class carta(transporte):
    def __init__(self,emisor,receptor,material,peso,precioSellos):
        super.__init__(emisor,receptor,material,peso)
        self.precio_sellos = precioSellos
    def resumen(self):
        super().resumen()
        print(f"{self.precio_sellos}")
    def __eq__(self, other):
        return self.emisor == other.emisor

