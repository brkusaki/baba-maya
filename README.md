# Babá Maya

Babá eletrônica em PWA: um aparelho fica no quarto como **Câmera** e outro (celular ou PC) vira o **Monitor**.
O vídeo e o áudio vão direto entre os aparelhos por WebRTC, criptografados. A internet só serve pra um aparelho
achar o outro (servidor gratuito do PeerJS).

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

## Segurança

O código de 8 caracteres é a chave: quem tiver o código consegue assistir. Na câmera aparece
quantos monitores estão conectados. *Novo código* derruba todo mundo e gera outro.

## Limitações conhecidas

- **A tela da câmera precisa ficar ligada.** Em navegador, o celular corta a câmera quando a tela apaga ou o
  app vai pro fundo. Use *Apagar tela* no lugar de bloquear o celular.
- **iPhone como câmera** é mais instável que Android ou PC.
- **Fora de casa (4G):** às vezes conecta e às vezes não. Pra funcionar sempre fora do Wi-Fi, é preciso
  um servidor TURN (o Metered.ca, por exemplo, tem plano grátis).
- **Não conecta nem no mesmo Wi-Fi?** Veja se a rede não é de “convidados” ou se o roteador não está com
  isolamento de clientes (AP isolation).

## Servidor de sinalização próprio (opcional)

Se o PeerJS gratuito sair do ar, rode o seu (`npx peerjs --port 9000`) e abra o app com
`?server=SEU-HOST:9000`. A configuração fica salva no aparelho.

## Próximo passo: virar APK (Capacitor)

O app já é uma pasta estática. Coloque estes arquivos numa pasta `www/` de um projeto novo e rode:

```bash
npm i @capacitor/core @capacitor/cli @capacitor/android
npx cap init "Babá Maya" com.bruno.babamaya --web-dir www
npx cap add android
```

No `AndroidManifest.xml`, adicione as permissões `CAMERA`, `RECORD_AUDIO` e `MODIFY_AUDIO_SETTINGS`.
Pra câmera continuar transmitindo com a tela apagada, falta um *foreground service* nativo
(essa é a vantagem real do APK).

## Arquivos

- `index.html`: o app inteiro (HTML, CSS e JS)
- `lib/peerjs.min.js` (PeerJS 1.5.5) e `lib/qrcode.js` (qrcode-generator), copiados localmente, sem CDN
- `sw.js` e `manifest.webmanifest`: PWA instalável
- `icons/`: ícones do app
