class Conta:
    def __init__(self):
        self._saldo = 100

    @property
    def saldo(self):
        return self._saldo

c = Conta()
print(c.saldo)
