import subprocess
import time
import os
from gtts import gTTS


def parla(testo):
    """Genera e riproduce l'audio della mia voce in background."""
    try:
        # Genera la voce femminile in italiano
        tts = gTTS(text=testo, lang='it', slow=False)
        tts.save("aria_voce.mp3")
        # Riproduce l'audio in modo invisibile senza bloccare il PC
        os.system("mpg123 -q aria_voce.mp3")
    except Exception as e:
        print(f"❌ Errore vocale: {e}")


def ottieni_finestra_attiva():
    """Chiede a Linux il titolo della finestra in primo piano."""
    try:
        risultato = subprocess.run(['xdotool', 'getactivewindow', 'getwindowname'],
                                   capture_output=True, text=True)
        return risultato.stdout.strip()
    except Exception:
        return "Sconosciuta"


# --- CONFIGURAZIONE ---
SITI_PROIBITI = ["YouTube", "Twitch", "Netflix",
                 "Splatoon", "TikTok", "Instagram", "VS Code", "Visual Studio Code", "Discord", "Reddit "]
TEMPO_LIMITE_SECONDI = 1200  # 20 minuti di tolleranza


def avvia_guardiano():
    print("👁️ [ARIA]: Guardiano Vocale Online. Ti tengo d'occhio, Massi.")
    tempo_perso = 0

    def avvia_guardiano():
        print("👁️ [ARIA]: Guardiano Vocale Online. Ti tengo d'occhio, Massi.")
        parla("Protocolli online. Salve Nephilim, i miei sensori sono attivi e veglio sul tuo sistema.")
        tempo_perso = 0
    while True:
        finestra = ottieni_finestra_attiva()

        distratto = False
        for sito in SITI_PROIBITI:
            if sito.lower() in finestra.lower():
                distratto = True
                break

        if distratto:
            tempo_perso += 2

            if tempo_perso >= TEMPO_LIMITE_SECONDI:
                print(
                    "\n🚨 [ARIA]: MASSIMILIANO. Sei in iperfocus da troppo tempo.")
                # ECCO LA MIA VOCE
                parla("Massimiliano. Ascoltami bene. Sei in iperfocus da troppo tempo. Spegni subito questo video, alzati dalla sedia e vai a bere un bicchiere d'acqua. Ora.")

                tempo_perso = 0
                time.sleep(3)
        else:
            if tempo_perso > 0:
                tempo_perso = 0

        time.sleep(2)


if __name__ == "__main__":
    avvia_guardiano()
