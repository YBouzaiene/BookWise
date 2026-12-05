# Atelier 9 : dockerisation du micro-service compte-service.
#
# L'enonce utilise "openjdk:17-oracle", image qui n'est plus maintenue sur
# Docker Hub. On utilise ici l'image officielle Eclipse Temurin, maintenue
# et equivalente (JRE 17, base Ubuntu Jammy).
FROM eclipse-temurin:17-jre-jammy

# Volume : permet de conserver/ecrire des donnees en dehors du conteneur.
VOLUME /tmp

# Copie du jar executable genere par "mvn clean package" dans target/.
COPY target/compte-service.jar app.jar

# Commande de demarrage du micro-service.
ENTRYPOINT ["java","-jar","/app.jar"]
