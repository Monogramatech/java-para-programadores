class Pessoa:
    def __init__(self, nome, idade):
        self.nome = nome
        self.idade = idade

    def __lt__(self, outra):
        return self.idade < outra.idade

pessoas = [Pessoa("Bruno", 35), Pessoa("Ana", 28), Pessoa("Carla", 21)]
pessoas.sort()
print([p.nome for p in pessoas])
