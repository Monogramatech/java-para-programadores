class Conta:
    def __init__(self, titular):
        self.titular = titular

    def __eq__(self, outra):
        return self.titular == outra.titular

contas = {Conta("Bia"), Conta("Bia")}
