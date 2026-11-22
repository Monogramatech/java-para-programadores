class Pessoa:
    pass

a = Pessoa()
a.nome = "Ana"
b = a
b.nome = "Bia"
print(a.nome)
