from dataclasses import dataclass

@dataclass
class Circulo:
    raio: float

@dataclass
class Quadrado:
    lado: float

def area(f):
    match f:
        case Circulo(raio=r):
            return 3.14159 * r * r

print(area(Circulo(1)))
print(area(Quadrado(3)))
