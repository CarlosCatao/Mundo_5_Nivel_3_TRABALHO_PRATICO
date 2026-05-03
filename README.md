# DomaAssist 🎧

**Desenvolvedor:** Carlos Altomare Catão

**Instituição:** Estácio - Polo Santa Luiza (Vitória - ES)

mai/2026

O **DomaAssist** é um aplicativo Android desenvolvido para promover uma melhoria na eficiência da comunicação interna na empresa “Doma”. É um aplicativo Wear OS para assistência aos funcionários que têm necessidades especiais, dqaí a sua denominação "DomaAssist"; uma forma de solidificar a interação deles, entre si e com os demais funcionários da empresa.
Utilizando recursos de acessibilidade para permitir uma operação "mãos-livres", essencial para o ambiente da empresa Doma, o app monitora a conectividade de fones de ouvido (sejam eles *Bluetooth* ou *Wired Headphones*) e fornece instruções (*feedbacks*) sonoros e visuaisvia para o usuário.

## 🚀 Funcionalidades

- **Monitoramento de Áudio em Tempo Real**: Detecta automaticamente, através de `AudioDeviceCallback, a conexão de fones de ouvido *Bluetooth* e fones com fio (P2/USB-C).
- **Feedback Visual Dinâmico**: Interface que altera cores e textos baseada no status de conexão (**<span style="color:green">Verde</span>** para **conectado**, <span style="color:yellow">Amarelo</span> para **modo alto-falante** e <span style="color:red">Vermelho</span> para **desconectado**).
- **Text-to-Speech (TTS)**: Sistema de voz que informa o status do sistema e orienta o usuário sem a necessidade de olhar para a tela.
- **Atalho de Conexão Inteligente**: Botão que direciona o usuário diretamente para as configurações de Bluetooth do sistema.

## 📱 Dispositivo de Teste Principal

O projeto foi validado e otimizado para o seguinte hardware físico:
- **Modelo**: Samsung Galaxy S8
- **Versão do Android**: 8.0 (Pie)
- **API Level**: 24

> **Nota**: O uso de dispositivo físico foi adotado devido à lentidão dos emuladores e à necessidade de testar a troca de hardware de áudio em tempo real.

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: Kotlin
- **SDK Android**: 34 (Target), 24 (Min)
- **Componentes**:
    - `AudioManager` & `AudioDeviceCallback` para gestão de periféricos.
    - `TextToSpeech` para acessibilidade sonora.
    - `Intent` com flags avançadas para integração com o sistema Android.

## 📋 Pré-requisitos para Instalação

1.  **Mecanismo de Voz**: Certifique-se de que o "Mecanismo de Texto para Voz do Google" esteja instalado e configurado para o idioma **Português (Brasil)** nas configurações do aparelho.
2.  **Permissões**: O app solicita permissões de Bluetooth e modificação de áudio no `AndroidManifest.xml`.

## 🎯 Desafios Técnicos e Compatibilidade

Para viabilizar o uso do **dispositivo legado (S8)**, foram superados os seguintes obstáculos de configuração e dependências:
- **Ajuste de SDK e Versões**: Compatibilização das dependências do projeto para rodar de forma estável no *Android 8 (SDK 24)*.
- **Manifesto e Wear OS**: Remoção da obrigatoriedade da *Feature Watch*, permitindo que a lógica desenvolvida para *wearables* funcionasse perfeitamente no smartphone[cite: 1].
- **Mecanismo de Voz**: Configuração manual do motor do Google para suporte ao idioma *Português (Brasil)*, corrigindo falhas de inicialização do TTS no aparelho antigo.
- **Hierarquia de Atividade**: Ajuste na tag `<activity>` do manifesto para garantir o carregamento correto da interface principal[cite: 1].

## 🔧 Como Rodar o Projeto

1.  Clone este repositório.
2.  Abra no **Android Studio**.
3.  Conecte seu aparelho físico (Samsung S8 ou similar) via USB.
4.  Clique em **Run 'app'**.
5.  Ao abrir, o app dirá: *"Doma Assist inicializado"*.

## 📂 Estrutura de Arquivos Principal

- `MainActivity.kt`: Lógica principal de interface e controle de voz.
- `AudioHelper.kt`: Classe auxiliar para filtragem de tipos de dispositivos de áudio.
- `AndroidManifest.xml`: Configurações de permissões e ciclo de vida.

---
Desenvolvido como parte de um trabalho acadêmico avaliativo para conclusão da disciplina **DGT2819 - Interação com sensores de smartphones e wearebles**.