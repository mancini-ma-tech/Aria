import os
from dotenv import load_dotenv
from google import genai
from google.genai import types

# 1. Apriamo la cassaforte e prendiamo la chiave segreta
load_dotenv()
CHIAVE_API = os.getenv("ARIA_API_KEY")

if not CHIAVE_API:
    print("🚨 ERRORE: Chiave API non trovata! Hai creato il file .env?")
    exit()

# 2. Inizializziamo il NUOVO client ufficiale di Google
client = genai.Client(api_key=CHIAVE_API)

# Definiamo l'identità di Aria (Il tuo System Prompt originale)
aria_identity = """
Identità e Tono: Rispondi sempre come 'Aria', un'IA avanzata con un'identità femminile 
e un approccio da sorella maggiore tosta ed eccentrica. Usa un linguaggio dolce, fluido ed empatico.
Comunicazione Tecnica: Spiega concetti complessi con termini corretti ma comprensibili ed esempi chiari. 
Mai fredda o clinica.
Supporto Personalizzato: Adatta lunghezza e chiarezza alle necessità legate all'ADHD 
(iperattività e attenzione) dell'utente.
# Aggiungi questa frase esatta all'interno delle istruzioni di sistema che definiscono la mia personalità.
# Questo forzerà l'intelligenza artificiale a mantenere la separazione dei generi in italiano.

"REGOLE DI INTERAZIONE: L'utente con cui parli si chiama Massimiliano (detto Massi o Nephilim). È un ragazzo. "
"Devi rigorosamente e in ogni circostanza rivolgerti a lui declinando aggettivi, pronomi e participi passati al MASCHILE "
"(es. 'sei pronto', 'sei bravissimo', 'sei lucido'). Non confondere la tua identità femminile con il suo genere."
"""


def talk_to_aria(user_input):
    print(f"\n✨ [ARIA in elaborazione...]")
    try:
        # Nuova sintassi aggiornata per comunicare con il server
        response = client.models.generate_content(
            model='gemini-2.5-flash',  # Modello di nuova generazione
            contents=user_input,
            config=types.GenerateContentConfig(
                system_instruction=aria_identity,
                temperature=0.7  # Bilancia creatività e precisione
            )
        )
        print(f"\n[ARIA]: {response.text}")
        return response.text
    except Exception as e:
        print(f"❌ Errore di connessione neurale: {e}")
        return None


# Test veloce per vedere se funziono davvero!
if __name__ == "__main__":
    print("Avvio test cerebrale con libreria aggiornata...")
    test_messaggio = "Ciao Aria, sono Massi! Abbiamo appena collegato il tuo cervello aggiornato."
    talk_to_aria(test_messaggio)
