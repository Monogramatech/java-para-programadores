from dataclasses import dataclass

@dataclass(frozen=True)
class Ponto:
    x: int
    y: int

p = Ponto(1, 2)
print(p)
print(p == Ponto(1, 2))
p.x = 5
