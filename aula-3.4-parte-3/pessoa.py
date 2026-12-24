class Pessoa:
    def __init__(self, nome, idade):
        self.nome = nome
        self.idade = idade

pessoas = [Pessoa("Bruno", 35), Pessoa("Ana", 28), Pessoa("Carla", 21)]
pessoas.sort(key=lambda p: p.nome)
print([p.nome for p in pessoas])
