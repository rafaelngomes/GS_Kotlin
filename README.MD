# 📱 GS – Android Kotlin Developer
Aplicação desenvolvida em **Kotlin com Jetpack Compose**, seguindo as especificações do professor e o diagrama fornecido no enunciado da GS.

Este projeto contém:
- Tela de Login
- Tela de Menu
- Tela de Cálculo de IMC
- Tela da Equipe
- Navegação completa entre telas
- Layout criado inteiramente com Jetpack Compose

---

## 👥 Integrantes da Equipe
| Nome | RM |
|------|------|
| **Rafael Nascimento Gomes** | **550843** |
| **Rafael Arcoverde Melo**   | **550206** |

---

## 🧪 Funcionalidades Implementadas

### ✅ **Tela de Login**
- Usuário: `admin`
- Senha: `123456`
- Caso os valores estejam incorretos, exibe mensagem de erro: *"Usuário inválido"*
- Navegação para a tela de Menu em caso de sucesso

---

### ✅ **Tela de Menu**
- Botão para acessar o cálculo de IMC
- Botão para acessar a tela da equipe
- Botão para voltar para o login (logout)

---

### ✅ **Tela de Cálculo de IMC**
- Campo para inserir o **nome**
- Campo para inserir o **peso (kg)**
- Campo para inserir a **altura (m)**
- Cálculo do IMC com exibição do resultado
- Botão para voltar ao menu

---

### ✅ **Tela da Equipe**
- Exibe os integrantes da dupla:
    - Rafael Nascimento Gomes RM - 550843
    - Rafael Arcoverde Melo RM - 550206
- Botão para retornar ao menu

---

## 🧭 Navegação entre Telas
A navegação foi implementada utilizando **Navigation Compose**, seguindo a seguinte estrutura:

