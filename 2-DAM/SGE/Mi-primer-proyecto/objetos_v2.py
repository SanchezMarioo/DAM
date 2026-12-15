class Vehiculo:
    flota = 0

    def __init__(self, matricula, marca, combustible, carga_max):
        self.matricula = matricula
        self.marca = marca
        self.combustible = combustible
        self.carga_max = carga_max

    def ficha(self):
        print(f"{self.matricula=} {self.marca=} {self.carga_max=}")

    def combinar_datos(self):
        pass


class Furgoneta(Vehiculo):
    def __init__(self, matricula, marca, combustible, carga_max, volumen):
        super().__init__(matricula, marca, combustible, carga_max)
        self.volumen = volumen

    def ficha(self):
        super().ficha()
        print(f"{self.volumen=}")

    def __lt__(self, other):
        return self.carga_max < other.carga_max
