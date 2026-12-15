class Libro:
    totalL = 0

    def __init__(self,
                 titulo: str,
                 autor: str,
                 paginas: int,
                 prestado: bool
                 ):
        self.titulo = titulo
        self.autor = autor
        self.paginas = paginas
        self.prestado = prestado
        self.totalL += 1

    def setLibro(self):
        with open(f'{self.titulo}.txt', "w") as f:
            f.write(self.titulo + ";" + self.autor + ";"
                    + str(self.paginas) + ";"
                    + str(self.prestado))

    def getLibro(self):
        with open(f'{self.titulo}.txt') as f:
            campos = f.readline().strip().split(";")
            titulo = campos[0]
            autor = campos[1]
            paginas = campos[2]
            prestado = campos[3]
            print(f'{titulo=}{autor=}{paginas=}{prestado=}', )


libro = Libro("Mozart", "Amadeus", 123, True)
libro.setLibro()
libro.getLibro()


class LibroDigital(Libro):
    tamano: float

    def __init__(self,
                 titulo: str,
                 autor: str,
                 paginas: int,
                 prestado: bool,
                 tamano: float
                 ):
        super().__init__(titulo, autor, paginas, prestado)
        self.tamano = tamano

    def setLibro(self):
        super().setLibro()
        with open(self.titulo + ".txt", "a") as f:
            f.write("\nTamaño: " + str(self.tamano))

    def __eq__(self, other):
        return self.tamano == other.tamano
    def __add__(self, other):
        return LibroDigital(titulo=self.titulo + " & " + other.titulo, autor=self.autor,
                            paginas=self.paginas + other.paginas, prestado=False,
                            tamano= self.tamano + other.tamano)

libroDigital2 = LibroDigital("El libro de la K", "Miguel Angel", 40, False, 120)
libroDigital = LibroDigital("El libro de la K", "Miguel Angel", 40, False, 120)
libroSuma = libroDigital + libroDigital2
print(libroSuma.titulo)
libroSuma.setLibro()
libroDigital.setLibro()