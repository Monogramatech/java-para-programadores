from abc import ABC, abstractmethod

class Pagavel(ABC):
    @abstractmethod
    def calcular_total(self):
        pass

class Frete(Pagavel):
    pass

print("o arquivo carregou")
f = Frete()
