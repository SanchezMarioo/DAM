class Vehiculo:
    total: float = 0.0
    nombreOculto: str
    tieneMotor: bool
    estado: str
    longitud: int
    __precio: float

    def __init__(self, nombreOculto, tieneMotor, estado, longitud, precio):
        self.nombreOculto = nombreOculto
        self.tieneMotor = tieneMotor
        self.estado = estado
        self.longitud = longitud
        self.__precio = float(precio)
        Vehiculo.total += self.__precio

    @property
    def nombre(self):
        return self.nombreOculto

    @nombre.setter
    def nombre(self, nombre):
        self.nombreOculto = nombre

    def mover(self):
        self.estado = "Moviendose"

    def parar(self):
        self.estado = "parado"

    @property
    def peso(self):
        return self.longitud * 3

    @classmethod
    def gasto(cls):
        print(f"Gasto acumulado: {cls.total}")
        return cls.total

    @staticmethod
    def informar():
        print("La clase ‘vehiculo’ sirve para crear todo tipo de vehículos")

    def __gt__(self, otro):
        return self.longitud > otro.longitud


class vTerrestre(Vehiculo):
    def enganchar(self, metros: int):
        self.longitud += metros

    def mover(self):
        estado = "rodando"


class vAereo(Vehiculo):
    altura: int

    def __init__(self, nombreOculto, tieneMotor, estado, longitud, precio, altura):
        super().__init__(nombreOculto, tieneMotor, estado, longitud, precio)
        self.altura = altura

    def mover(self):
        self.estado = "Volando"
        self.altura = 1000

class vAcuatico(Vehiculo):
    def mover(self):
        self.estado = "navegando"


terrestre1 = vTerrestre("camion", True, "parado", 10.50, 75000)
aereo1 = vAereo("Boeing 747", True, "Parado", 65.70, 100000000, 0)
acuatico1 = vAcuatico("Barca", False, "Parado", 3.90, 400)
aereo1.mover()
print(aereo1.altura)
print(aereo1.estado)
