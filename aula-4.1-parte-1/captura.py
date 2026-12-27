try:
    resultado = 10 // 0
    print("Resultado:", resultado)
except ZeroDivisionError as e:
    print("Erro:", e)
print("Fim.")
