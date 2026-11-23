class Conta:
    def __init__(self, titular):
        self.titular = titular

class Poupanca(Conta):
    def render_juros(self):
        print(self.titular, "rendeu juros")

for c in [Poupanca("Bia"), Conta("Ana")]:
    c.render_juros()
