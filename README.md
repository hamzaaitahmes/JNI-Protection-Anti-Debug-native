<img width="490" height="885" alt="image" src="https://github.com/user-attachments/assets/7ad68dc3-e1d6-46e1-af00-c4a63cd55e45" />


L'application affiche un message d'alerte rouge lorsque l'environnement d'exécution est suspecté :

État sécurité : environnement suspect détecté

Fonction native sensible désactivée

Calcul natif bloqué

Ce comportement est déclenché par la détection JNI via ptrace() et l'inspection de /proc/self/maps. La réaction défensive (blocage des fonctions natives) permet de protéger l'application contre une analyse dynamique.

