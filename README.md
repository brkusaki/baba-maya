# Babá Maya

Babá eletrônica em PWA: um aparelho fica no quarto como **Câmera** e outro (celular ou PC) vira o **Monitor**.
O vídeo e o áudio vão direto entre os aparelhos por WebRTC, criptografados. A internet só serve pra um aparelho
achar o outro (servidor gratuito do PeerJS).

## App Android (APK)

A cada atualização na branch `main`, o GitHub Actions gera o APK e publica em **Releases**.
Link direto pro mais recente: https://github.com/brkusaki/baba-maya/releases/latest/download/baba-maya.apk

O que o APK faz a mais que o site:
- a câmera continua transmitindo com a tela apagada (serviço em primeiro plano, com aviso fixo na barra);
- o “Apagar tela” zera o brilho de verdade;
- o monitor manda notificação de alerta mesmo com o celular bloqueado;
- abre direto na última câmera, sem precisar digitar o código.

No celular, permita “instalar apps desconhecidos” pro navegador na primeira vez.

**Assinatura:** o APK é assinado com uma chave guardada no cache do GitHub Actions. Se ficar mais de 7 dias
sem build, o cache expira e o Android vai recusar a atualização: aí é só desinstalar e instalar de novo.
Pra ter uma chave permanente, gere um keystore (`keytool -genkeypair -keystore baba.jks -alias babamaya ...`) e
cadastre em *Settings → Secrets and variables → Actions*: `BABA_KEYSTORE_BASE64` (o arquivo em base64) e
`BABA_KEYSTORE_PASSWORD`.

## Publicar (GitHub Pages)

1. Crie um repositório novo, por exemplo `baba-maya`.
2. Suba **o conteúdo desta pasta** com o `index.html` na raiz.
3. Vá em *Settings → Pages*, escolha a branch `main` e a pasta `/ (root)`.
4. Abra `https://SEU-USUARIO.github.io/baba-maya/` nos dois aparelhos.

A câmera só funciona em `https://` (ou em `localhost`), por isso a hospedagem.
No celular, use “Adicionar à tela inicial” pra abrir como app.

## Como usar

- **No aparelho do quarto:** toque em *Câmera*, permita a câmera e o microfone e deixe-o na tomada.
  - *Apagar tela* deixa a tela preta (toque 2x pra voltar), mas a transmissão continua.
  - Se a página recarregar, ela volta sozinha pro modo câmera com o mesmo código.
- **No monitor:** toque em *Monitor* e digite o código de 8 caracteres. No celular, também dá pra
  ler o QR code com a câmera do aparelho.
  - A barra embaixo mostra o nível de som do quarto. Quando o som passa da linha branca por mais de
    1 segundo, o monitor apita, vibra e mostra um alerta. A sensibilidade fica em ⚙️.
  - **Segure pra falar:** sua voz sai no aparelho do quarto, e o som do quarto fica mudo enquanto você fala,
    pra não dar microfonia.
  - Se a conexão cair, o monitor avisa com um bipe grave e fica tentando reconectar sozinho.
  - ⚙️ também tem *Clarear imagem*, pra ver melhor no escuro.
  - **Movimento:** a câmera compara os quadros e avisa quando ela se mexe. Em ⚙️ → *Marcar a área do berço*
    você desenha um retângulo sobre o berço; só o que acontece dentro dele conta.
    Mudança geral de luz (lâmpada acendendo) é ignorada.
  - 📋 mostra o histórico das últimas 24 h (choro, movimento, quedas de conexão).
  - ↻ gira a imagem, caso o celular esteja de lado.

## Segurança

O código de 8 caracteres é a chave: quem tiver o código consegue assistir. Na câmera aparece
quantos monitores estão conectados. *Novo código* derruba todo mundo e gera outro.

## Limitações conhecidas

- **No navegador, a tela da câmera precisa ficar ligada.** O celular corta a câmera quando a tela apaga ou o
  app vai pro fundo. Use *Apagar tela* no lugar de bloquear o celular, ou use o APK.
- **iPhone como câmera** é mais instável que Android ou PC.
- **Fora de casa (4G):** às vezes conecta e às vezes não. Pra funcionar sempre fora do Wi-Fi, é preciso
  um servidor TURN (o Metered.ca, por exemplo, tem plano grátis).
- **Não conecta nem no mesmo Wi-Fi?** Veja se a rede não é de “convidados” ou se o roteador não está com
  isolamento de clientes (AP isolation).

## Servidor de sinalização próprio (opcional)

Se o PeerJS gratuito sair do ar, rode o seu (`npx peerjs --port 9000`) e abra o app com
`?server=SEU-HOST:9000`. A configuração fica salva no aparelho.

## Compilar o APK localmente (opcional)

Precisa de Node 24, JDK 21 e Android SDK:

```bash
npm ci
npm run sync          # copia o app pra www/ e pro projeto android/
cd android && ./gradlew assembleRelease
```

O código nativo fica em `android/app/src/main/java/com/brkusaki/babamaya/`:
`BabaNativePlugin` (tela, brilho, alertas, vibração) e `BabaService` (serviço em primeiro plano).

## Arquivos

- `index.html`: o app inteiro (HTML, CSS e JS)
- `android/`, `capacitor.config.json`, `package.json`: projeto do APK
- `.github/workflows/android.yml`: gera o APK a cada push
- `lib/peerjs.min.js` (PeerJS 1.5.5) e `lib/qrcode.js` (qrcode-generator), copiados localmente, sem CDN
- `sw.js` e `manifest.webmanifest`: PWA instalável
- `icons/`: ícones do app
