idades = {"Ana": 30, "Bruno": 25}
print(idades.get("Carla", 0))
for nome, idade in idades.items():
    print(nome, idade)
print(idades["Carla"])
