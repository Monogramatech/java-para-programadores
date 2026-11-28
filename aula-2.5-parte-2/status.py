from enum import Enum

class StatusPedido(Enum):
    PENDENTE = 1
    PAGO = 2

print("o arquivo carregou")
status = StatusPedido.PGAO
