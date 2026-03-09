import random

class AlertSystem:
    """
    Gestisce le notifiche con un tono fluido, dolce e calmante.
    """
    def __init__(self):
        # Playlist di messaggi per Massimiliano
        self.sweet_alerts = [
            "Massi, facciamo un respiro profondo insieme? Il tuo cuore sta correndo un pochino.",
            "Ehi, prenditi un momento per te. Sento della tensione, prova a rilassare le spalle.",
            "Tutto va bene, Nephilim. Il tuo corpo chiede una pausa. Bevi un sorso d'acqua?",
            "Ti senti agitato? Prova a chiudere gli occhi per dieci secondi, io resto qui con te."
        ]

    def send_alert(self, level, data_value):
        if level == "CRITICAL":
            messaggio = random.choice(self.sweet_alerts)
            print(f"\n✨ [ARIA]: \"{messaggio}\"")
            print(f"   (Rilevato Battito: {data_value} BPM)")
            
        elif level == "WARNING":
            print(f"\n✨ [ARIA]: \"Sento un po' di stanchezza nel tuo battito. Non sforzarti troppo ora, Massi.\"")
            print(f"   (HRV basso: {data_value}ms)")