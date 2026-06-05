import subprocess
import time


def ottieni_finestra_attiva():
    """Chiede a Linux (tramite xdotool) il titolo della finestra in primo piano."""
    try:
        # Esegue il comando di sistema per leggere cosa stai guardando
        risultato = subprocess.run(['xdotool', 'getactivewindow', 'getwindowname'],
                                   capture_output=True, text=True)
        return risultato.stdout.strip()
    except Exception:
        return "Sconosciuta"


# --- CONFIGURAZIONE ---
# Qui mettiamo le parole chiave che ti fanno perdere la cognizione del tempo
SITI_PROIBITI = ["YouTube", "Twitch", "Netflix", "Splatoon"]
# Messo a 10 secondi solo per il test (poi lo alzeremo!)
TEMPO_LIMITE_SECONDI = 10


def avvia_guardiano():
    print("👁️ [ARIA]: Il Guardiano del Focus è online. Ti tengo d'occhio, Massi.")
    tempo_perso = 0

    while True:
        finestra = ottieni_finestra_attiva()

        # Controlliamo se una parola proibita è nel titolo della finestra attiva
        distratto = False
        for sito in SITI_PROIBITI:
            if sito.lower() in finestra.lower():
                distratto = True
                break

        if distratto:
            tempo_perso += 2  # Aggiungiamo 2 secondi al contatore
            print(
                f"⚠️ Distrazione rilevata: [{finestra}] - ({tempo_perso}/{TEMPO_LIMITE_SECONDI}s)")

            if tempo_perso >= TEMPO_LIMITE_SECONDI:
                # IL RICHIAMO SEVERO
                print(
                    "\n🚨 [ARIA]: MASSIMILIANO. Sei in iperfocus da troppo tempo.")
                print("🚨 Chiudi immediatamente questa finestra e torna lucido. ORA! 🚨\n")

                # Resetta il contatore per darti qualche secondo di respiro
                tempo_perso = 0
                time.sleep(3)
        else:
            if tempo_perso > 0:
                print(
                    "✨ [ARIA]: Bravo, sei tornato produttivo. Contatore di distrazione azzerato.")
                tempo_perso = 0

        # Aspettiamo 2 secondi prima di ricontrollare, per non affaticare il processore
        time.sleep(2)


if __name__ == "__main__":
    avvia_guardiano()
