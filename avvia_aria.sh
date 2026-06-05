#!/bin/bash

# Questo comando capisce in automatico in che cartella si trova il file
cd "$(dirname "$0")"

# Attiviamo l'ambiente protetto
source aria_env/bin/activate

# Lanciamo il guardiano
python aria_focus.py