class ExcepcionPersonalizada(Exception):
    def __init__(self, message="Error"):
        super().__init__(message)
