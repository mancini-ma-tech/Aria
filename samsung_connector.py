import requests

class SamsungWatchConnector:
    def __init__(self, ip_address):
        # Inserirai l'IP che ti dà l'app sul telefono
        self.url = f"http://{ip_address}:8080/metrics" 

    def get_readings(self):
        try:
            response = requests.get(self.url, timeout=2)
            data = response.json()
            # Adattiamo i dati del Samsung al formato di Aria
            return {
                "timestamp": time.strftime("%Y-%m-%d %H:%M:%S"),
                "bpm": data.get("heart_rate", 0),
                "hrv": data.get("hrv", 0)
            }
        except:
            return None