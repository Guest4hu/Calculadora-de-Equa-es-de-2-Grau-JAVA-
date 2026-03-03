# 📐 Calculadora de Equações do 2º Grau

Uma aplicação Java simples e intuitiva para calcular as raízes de equações quadráticas (equações de segundo grau).

## 📋 Descrição

Este programa resolve equações do tipo **ax² + bx + c = 0** utilizando a fórmula de Bhaskara.

### Funcionalidades:
- ✅ Calcula raízes reais de equações do 2º grau
- ✅ Identifica quando não há raízes reais (Δ < 0)
- ✅ Detecta raiz única (Δ = 0)
- ✅ Tratamento de erros para entradas inválidas
- ✅ Validação do coeficiente 'a' (não pode ser zero)

## 🚀 Como Usar

### Pré-requisitos:
- Java 8 ou superior instalado
- Compilador Java (javac)

### Executar o programa:

1. **Compile o arquivo:**
   ```bash
   javac src/CalculadoraEquacoes2grau.java
   ```

2. **Execute a aplicação:**
   ```bash
   java -cp src CalculadoraEquacoes2grau
   ```

3. **Siga as instruções na tela:**
   - Digite o valor de **a** (coeficiente de x²)
   - Digite o valor de **b** (coeficiente de x)
   - Digite o valor de **c** (termo independente)

### Exemplo de Uso:
```
Por favor me informe os valores de a, b e c para a equação ax² + bx + c = 0:
Digite o valor de a: 1
Digite o valor de b: -5
Digite o valor de c: 6
A equação possui duas raízes reais:
  x1 = 3.0
  x2 = 2.0
```

## 📊 Casos Possíveis

| Caso | Discriminante (Δ) | Resultado |
|------|-------------------|-----------|
| Δ > 0 | Positivo | Duas raízes reais distintas |
| Δ = 0 | Zero | Uma raiz real (dupla) |
| Δ < 0 | Negativo | Nenhuma raiz real |

## 🔧 Detalhes Técnicos

### Fórmula Utilizada:
```
Δ = b² - 4ac
x = (-b ± √Δ) / 2a
```

### Características do Código:
- **Linguagem:** Java
- **Tipo de entrada:** Scanner (console)
- **Precisão:** Double (até 15 dígitos significativos)
- **Validações:** Verificação de 'a' ≠ 0 e entrada numérica válida
- **Tratamento de exceções:** InputMismatchException

## 🛡️ Tratamento de Erros

O programa trata os seguintes erros:
- ❌ `a = 0` → Não é uma equação de 2º grau
- ❌ Entrada não numérica → Mensagem de erro e encerramento seguro

## 📝 Melhorias Implementadas

Comparado à versão original, este código inclui:
- ✨ Uso de `double` ao invés de `int` para maior precisão
- ✨ Método privado `calcularRaizes()` para melhor organização
- ✨ Tratamento de exceções com try-catch-finally
- ✨ Comparação segura de valores em ponto flutuante
- ✨ Nomes de variáveis mais descritivos
- ✨ Mensagens de erro e saída mais claras
- ✨ Eliminação de `System.exit()` desnecessário

## 📂 Estrutura do Projeto

```
CalculadorDeEquacoes2grau/
├── src/
│   └── CalculadoraEquacoes2grau.java
├── CalculadorDeEquacoes2grau.iml
└── README.md
```

## 🎓 Conceitos Matemáticos

A fórmula de Bhaskara é usada para resolver equações quadráticas:
- Desenvolvida pelo matemático indiano Bhaskara II (1114-1185)
- Fundamental para resolver problemas em física, engenharia e outros campos

## 💡 Possíveis Extensões

- [ ] Interface gráfica (Swing ou JavaFX)
- [ ] Salvar histórico de cálculos
- [ ] Suporte a equações polinomiais de grau superior
- [ ] Exportar resultados em PDF
- [ ] Visualizar gráficos das parábolas

## 📄 Licença

Este projeto é de código aberto e disponível para fins educacionais.

---

**Desenvolvido com ❤️ em Java**

