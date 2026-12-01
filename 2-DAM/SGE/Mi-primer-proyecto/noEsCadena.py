class noEsCadena(Exception):
    variable = ""
    def __init__(self, variable):
        self.variable = variable
    def __str__(self):
        return f"El dato {self.variable} no es de tipo cadena"