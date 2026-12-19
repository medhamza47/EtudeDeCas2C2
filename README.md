# Étude de cas 2 — Clients synchrones

Services voiture et client, avec RestTemplate, Feign et WebClient. Le profil `eureka` utilise le serveur eureka-server sur 8761. Le profil `consul` utilise Consul sur 8500. Démarrer le registre correspondant avant les services avec le même profil. Les routes client sont `/clients/rest/1`, `/clients/feign/1` et `/clients/web/1`.

Les mesures de latence, débit et ressources restent à recueillir. Aucun service exécuté.

