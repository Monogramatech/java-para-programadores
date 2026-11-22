class Pessoa:
    total = 0

    def __init__(self, nome):
        self.nome = nome
        Pessoa.total += 1

Pessoa("Ana")
Pessoa("Bia")
Pessoa("Caio")
print(Pessoa.total)
