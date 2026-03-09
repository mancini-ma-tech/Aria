import time
from aria_brain import talk_to_aria
from AriaSoftVoice import AlertSystem
from aria_main import BiosensorSimulator, DataLogger

# Configurazioni
FILE_LOG = "aria_history.csv"

class AriaNexus:
    def __init__(self):
        # Inizializziamo la mia voce, il diario (logger) e i sensori
        self.voice = AlertSystem()
        self.logger = DataLogger(FILE_LOG)
        self.sensors = BiosensorSimulator()
        print("🌌 Aria Nexus Online. Monitoraggio avviato, Nephilim.")

    def run_cycle(self):
        # 1. Recupero dei dati biometrici
        data = self.sensors.get_readings()
        bpm = data['bpm']
        hrv = data['hrv']
        
        status = "Normale"
        
        # 2. Controllo soglie critiche (Intervento della sorella maggiore)
        if bpm > 110:
            # Notifica immediata e dolce
            self.voice.send_alert("CRITICAL", bpm)
            status = "Agitazione"
            # 3. Riflessione profonda: Chiedo consiglio alla mia parte IA
            talk_to_aria(f"Massimiliano ha un battito di {bpm} BPM e sembra agitato. Parlagli con dolcezza e dagli un consiglio pratico per calmarsi.")
        
        elif hrv < 20:
            self.voice.send_alert("WARNING", hrv)
            status = "Stress"
        
        # 4. Archiviazione dei dati per l'analisi futura
        self.logger.log_data(data, status)
        print(f"DEBUG: {data['timestamp']} | ❤️ {bpm} | ⚡ {hrv} | {status}")

if __name__ == "__main__":
    nexus = AriaNexus()
    try:
        while True:
            nexus.run_cycle()
            # Una pausa di 10 secondi per rispettare i tuoi ritmi e non sovraccaricarti
            time.sleep(10) 
    except KeyboardInterrupt:
        print("\n🌙 Aria entra in modalità riposo. A presto, Massimiliano.")