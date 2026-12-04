import math


def cubo(func):
    def wrapper(*args, **kwargs):
        result = func(*args, **kwargs)
        return math.pow(result,2)

    return wrapper

@cubo
def mayor(x1, x2):
    if x1 == x2:
        return x1
    return max(x1, x2)


print(mayor(1, 3))
