## 🧑‍💻 Autor

José Luis Béjar Medina  
Senior Backend Engineer - Java & Microservices

Especializado en:
- Arquitectura Hexagonal y Clean Architecture
- Microservicios con Java y Spring Boot
- Integración de sistemas empresariales
- Diseño de librerías y frameworks internos


Libreria Notificacion  (Java 21)

Librería extensible de notificaciones multi-canal (Email, SMS, Push)
basada en Arquitectura Hexagonal y principios de Clean Architecture.

Descripción:

Libreria Notificaciones es una librería Java diseñada para enviar notificaciones a 
través de múltiples canales (Email, SMS, Push), siguiendo principios de:

Arquitectura Hexagonal (Ports & Adapters)
Clean Architecture
Extensibilidad por diseño
Validación desacoplada
Test unitarios con JUnit 5
Java 21 y Maven

El objetivo es proporcionar una solución modular, mantenible y escalable para 
sistemas empresariales.

Arquitectura:

notification-lib
│
├── domain            # Modelo de dominio (core)
│   ├── Notification
│   ├── ChannelType
│   ├── payload
│   └── DeliveryResult
│
├── ports             # Interfaces (puertos)
│   └── ChannelSender
│
├── application       # Lógica de aplicación
│   ├── service
│   └── validation
│
├── adapters          # Implementaciones concretas
│   ├── channel
│   └── provider
│
├── exception         # Excepciones de dominio
│
└── test              # Pruebas unitarias


Tecnologías usadas:

Java 21
Maven 3.9+
JUnit 5
Arquitectura Hexagonal
Generics en Java
Records (Java)

Instalación desde Git

git clone https://github.com/josebejar/notification-lib.git

cd notification-lib

mvn clean install

Verificar instalación :

~/.m2/repository/pe/com/novacomp/josebejar/notification-lib

Usar la librería en otro proyecto Maven:

<dependency>
    <groupId>pe.com.novacomp.josebejar</groupId>
    <artifactId>notification-lib</artifactId>
    <version>1.0.0-SNAPSHOT</version>
</dependency>
