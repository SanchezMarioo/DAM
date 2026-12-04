class Transporte:
    contador = 0

    def __init__(self, vehiculo: str, ciudad: str, material: str, peso: float):
        self.material = material
        self.vehiculo = vehiculo
        self.ciudad = ciudad
        self.peso = peso
        self.contador += 1

    def resumen(self):
        print(f'{self.vehiculo=}')
        print(f'{self.ciudad=}')
        print(f'{self.material=}')
        print(f'{self.peso=}')

    def juntar(self):
        pass


class Paquete(Transporte):
    def __init__(self, vehiculo: str, ciudad: str, material: str, peso: float, precio_Portes: float):
        super().__init__(vehiculo, ciudad, material, peso)
        self.precio_Portes = precio_Portes

    def resumen(self):
        super().resumen()
        print(f'{self.precio_Portes=}')

    def __gt__(self, other):
        return self.peso > other.peso
transporte = Paquete("Camion", "Salamanca", "Acero", 1200.00,12)
transporte.resumen()
transporte2 = Paquete("Camion", "Salamanca", "Acero", 1500.00,12)
print(transporte > transporte2)
