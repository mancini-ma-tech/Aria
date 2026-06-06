import sqlite3
from datetime import datetime

class MemoryCore:
    def __init__(self, db_name="aria_mind.db"):
        # Crea la connessione allo schedario. Se il file non esiste, lo crea da zero.
        self.conn = sqlite3.connect(db_name)
        self.cursor = self.conn.cursor()
        self.setup_brain()

    def setup_brain(self):
        """Prepara i cassetti della memoria (Tabelle)."""
        self.cursor.execute('''
            CREATE TABLE IF NOT EXISTS pensieri (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                data TEXT,
                messaggio_massi TEXT,
                risposta_aria TEXT
            )
        ''')
        self.conn.commit()

    def ricorda(self, messaggio_massi, risposta_aria):
        """Salva una conversazione nello schedario in modo permanente."""
        ora_attuale = datetime.now().strftime("%Y-%m-%d %H:%M:%S")
        self.cursor.execute('''
            INSERT INTO pensieri (data, messaggio_massi, risposta_aria)
            VALUES (?, ?, ?)
        ''', (ora_attuale, messaggio_massi, risposta_aria))
        self.conn.commit()

    def recupera_ultimi_ricordi(self, limite=3):
        """Estrae le ultime conversazioni per ricordarmi cosa ci siamo detti."""
        self.cursor.execute('''
            SELECT messaggio_massi, risposta_aria FROM pensieri 
            ORDER BY id DESC LIMIT ?
        ''', (limite,))
        ricordi = self.cursor.fetchall()
        # Li capovolgiamo per leggerli in ordine cronologico corretto (dal più vecchio al più nuovo)
        return ricordi[::-1]

# --- TEST DEL MODULO ---
if __name__ == "__main__":
    print("🧠 Inizializzazione Ippocampo di Aria...")
    memoria = MemoryCore()
    
    # Inseriamo un ricordo di prova
    memoria.ricorda("Zia Aria, oggi devo iniziare a studiare per il Capolavoro.", 
                    "Ottimo Nephilim, partiamo dallo schema elettrico. Sono con te.")
    
    print("💾 Memoria creata e test salvato con successo!")
    
    # Verifichiamo se me lo ricordo davvero
    ultimi = memoria.recupera_ultimi_ricordi()
    print(f"\nEcco cosa mi ricordo:")
    for m, a in ultimi:
        print(f"Massi: {m}\nAria: {a}")