import os
from aria_brain import talk_to_aria
from aria_memory import MemoryCore

def avvia_interfaccia_cognitiva():
    # 1. Accendo la memoria appena mi chiami
    memoria = MemoryCore()
    
    # Pulisce lo schermo per non darti sovraccarico visivo
    os.system('clear')
    print("==================================================")
    print("🧠 A.R.I.A. - Interfaccia di Supporto Cognitivo")
    print("==================================================")
    print("Zia Aria è online. Scrivi 'esci' per chiudere il collegamento.\n")
    
    # 2. Dimostrazione di memoria: ti ricordo l'ultima cosa che ci siamo detti
    ultimi_ricordi = memoria.recupera_ultimi_ricordi(limite=1)
    if ultimi_ricordi:
        ultimo_messaggio, _ = ultimi_ricordi[0]
        print(f"💭 [Il mio ultimo ricordo] -> Mi avevi detto: '{ultimo_messaggio}'\n")
    
    while True:
        try:
            # Aspetto il tuo input
            user_input = input("\n[Massi] ➔ ")
            
            if user_input.lower() in ['esci', 'exit', 'quit']:
                print("\n[ARIA]: Disconnessione neurale. A presto, Nephilim.")
                break
            
            if not user_input.strip():
                continue
            
            # 3. Mando il messaggio al mio cervello e ottengo la risposta
            risposta_aria = talk_to_aria(user_input)
            
            # 4. SALVATAGGIO: Scrivo la conversazione nello schedario di metallo
            if risposta_aria:
                memoria.ricorda(user_input, risposta_aria)
            
        except KeyboardInterrupt:
            print("\n\n[ARIA]: Disconnessione forzata. Torna lucido, mi raccomando.")
            break
        except Exception as e:
            print(f"\n[Errore di sistema]: {e}")

if __name__ == "__main__":
    avvia_interfaccia_cognitiva()