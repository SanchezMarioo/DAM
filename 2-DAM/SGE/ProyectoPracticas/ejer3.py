class Base:

    contador = 0
    def __init__(self):
        Base.contador+=1
    def __str__(self):
        return f"{self.contador}"

class Hijo(Base):
    contarHijo = 0
    def __init__(self):
        super.__init__
        Hijo.contarHijo+=1
    def __str__(self):
        return f"{self.contador}, {self.contarHijo}"
