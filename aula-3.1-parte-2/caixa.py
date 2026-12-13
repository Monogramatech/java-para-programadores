from typing import Generic, TypeVar

T = TypeVar("T")

class Caixa(Generic[T]):
    def guardar(self, item: T):
        self.conteudo = item

    def pegar(self) -> T:
        return self.conteudo

idade: Caixa[int] = Caixa()
idade.guardar("trinta")
print(idade.pegar())
