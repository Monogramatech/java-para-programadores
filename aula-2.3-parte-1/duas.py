class Conta: pass
class Investimento: pass

class Poupanca(Conta, Investimento): pass

print([c.__name__ for c in Poupanca.__bases__])
