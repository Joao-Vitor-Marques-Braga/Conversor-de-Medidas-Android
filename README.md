# 📏 Conversor de Medidas - Semana 01

Projeto desenvolvido para consolidar os fundamentos da linguagem Kotlin e Arquitetura MVVM no Android. 
Este app faz parte do meu cronograma de estudos focado em Engenharia de Software.

## 🚀 Tecnologias e Conceitos Aplicados

Nesta primeira etapa, implementei os seguintes pilares:
- **Variáveis e Tipagem Estática**: Uso rigoroso de tipos para garantir segurança de dados.
- **Null Safety**: Tratamento de entradas nulas com operadores Elvis (`?:`) e `toDoubleOrNull()`.
- **Data Classes**: Encapsulamento de resultados (valor + unidade) em modelos de dados.
- **Enums**: Centralização dos tipos de conversão para evitar erros de digitação e garantir tipagem forte.
- **Control Flow**: Uso de `when` exaustivo e expressões `if`.
- **Arquitetura MVVM**: Separação clara entre Lógica de Negócio, ViewModel (Estado) e UI (Jetpack Compose).
- **Resiliência**: Uso de `Try-Catch` e do tipo `Result` para tratamento de exceções.

## 🛠️ Estrutura do Projeto

A organização segue os padrões de engenharia para escalabilidade:
- `logic/`: Funções puras de cálculo e tratamento de erros.
- `ui/viewModel/`: Gerenciamento de estado da tela.
- `ui/screens/`: Interface construída com Jetpack Compose.
- `ui/theme/`: Definições globais de estilo (Material 3).

## 📊 Fluxo da Lógica


1. Entrada de String ->
2. Validação Null Safety ->
3. Mapeamento via Enum ->
4. Cálculo Seguro ->
5. Atualização da UI via Data Class.

---
Desenvolvido por **João Vitor Marques Braga** | *Software Engineering Student at UniRV*
