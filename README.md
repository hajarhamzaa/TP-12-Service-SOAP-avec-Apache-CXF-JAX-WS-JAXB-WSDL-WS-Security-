# TP 12 : Service SOAP avec Apache CXF (JAX-WS, JAXB, WSDL, WS-Security)

## Description
Ce projet implémente un service SOAP complet avec Apache CXF, incluant :
- Service SOAP avec JAX-WS
- Sérialisation JAXB pour les objets complexes
- Génération automatique du WSDL
- Sécurité WS-Security avec UsernameToken
- Clients Java pour tester les endpoints

## Structure du projet

```
src/main/java/com/acme/cxf/
├── api/
│   └── HelloService.java          # Interface JAX-WS
├── impl/
│   └── HelloServiceImpl.java      # Implémentation du service
├── model/
│   └── Person.java                # POJO JAXB sérialisable
├── security/
│   ├── UTPasswordCallback.java    # Callback serveur pour WS-Security
│   └── ClientPasswordCallback.java # Callback client pour WS-Security
├── client/
│   ├── ClientDemo.java            # Client simple
│   ├── SecureClientDemo.java      # Client sécurisé
│   └── UnauthenticatedClientDemo.java # Client sans auth (démo erreur)
├── Server.java                    # Serveur non sécurisé (port 8081)
└── SecureServer.java              # Serveur sécurisé (port 8082)
```

## Prérequis
- Java 17+
- Maven 3.8+
- Ports 8081 et 8082 libres

## Compilation
```bash
mvn clean compile
```

## Démarrage des serveurs

### Serveur standard (port 8081)
```bash
java -cp "target/classes;target/dependency/*" com.acme.cxf.Server
```
- WSDL disponible : http://localhost:8081/services/hello?wsdl

### Serveur sécurisé (port 8082)
```bash
java -cp "target/classes;target/dependency/*" com.acme.cxf.SecureServer
```
- WSDL disponible : http://localhost:8082/services/hello-secure?wsdl
- Authentification requise : student/secret123

## Tests des clients

### Client simple (serveur non sécurisé)
```bash
java -cp "target/classes;target/dependency/*" com.acme.cxf.client.ClientDemo
```
Résultat attendu :
```
Bonjour, ClientJava
Ada Lovelace
```

### Client sécurisé
```bash
java -cp "target/classes;target/dependency/*" com.acme.cxf.client.SecureClientDemo
```
Résultat attendu :
```
Appel sécurisé:
Bonjour, ClientSécurisé
Ada Lovelace
```

### Client non authentifié (doit échouer)
```bash
java -cp "target/classes;target/dependency/*" com.acme.cxf.client.UnauthenticatedClientDemo
```
Résultat attendu :
```
Appel non authentifié (doit échouer):
ERREUR ATTENDUE: A security error was encountered when verifying the message
```

## Test avec SoapUI

1. Importer le WSDL : http://localhost:8081/services/hello?wsdl
2. Tester les opérations :
   - `SayHello` avec paramètre `name`
   - `FindPerson` avec paramètre `id`

3. Pour l'endpoint sécurisé :
   - Importer : http://localhost:8082/services/hello-secure?wsdl
   - Configurer WS-Security → UsernameToken :
     - Username: `student`
     - Password: `secret123`
     - Type: `Text`

## Fonctionnalités implémentées

✅ **Étape 1-5** : Projet Maven, modèle JAXB, interface JAX-WS, implémentation, serveur CXF  
✅ **Étape 6-7** : WSDL accessible, client Java fonctionnel  
✅ **Étape 8-10** : WS-Security UsernameToken, endpoint sécurisé, tests d'authentification  
✅ **Validation** : Refus des appels non authentifiés, succès avec credentials valides  

## Architecture technique

- **Apache CXF 4.0.3** : Framework SOAP/REST
- **JAX-WS** : Annotations pour exposer les services
- **JAXB** : Sérialisation XML ↔ Java
- **WS-Security** : Authentification UsernameToken
- **Jetty** : Serveur HTTP embarqué

## Bonnes pratiques appliquées

- Séparation des préoccupations (api, impl, model, security)
- Configuration de sécurité via intercepteurs CXF
- Tests unitaires avec clients authentifiés/non authentifiés
- Documentation complète des endpoints

Le TP est **complètement terminé** et fonctionnel !
