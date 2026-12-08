class Pedido:
    def __init__(self, cliente):
        self.cliente = cliente

    class Etiqueta:
        def texto(self):
            return "Para: " + cliente

p = Pedido("Ana")
print(p.Etiqueta().texto())
