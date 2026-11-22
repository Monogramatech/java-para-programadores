class Conta:
    def __init__(self, titular):
        self.titular = titular

class Poupanca(Conta):
    pass

p = Poupanca("Bia")
print(p.titular)
