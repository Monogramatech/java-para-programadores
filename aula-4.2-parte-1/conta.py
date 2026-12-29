class SaldoInsuficiente(Exception):
    pass

def sacar(saldo, valor):
    if valor > saldo:
        raise SaldoInsuficiente("saldo insuficiente")
    return saldo - valor

sacar(100, 500)
