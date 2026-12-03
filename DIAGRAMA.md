
# Grafico clínica veterinaria CESAVET

```mermaid
flowchart TD
    A["CLINICA-VETERINARIA"]

    A --> B["docs/"]
    A --> C["src/"]
    A --> D["web/"]

    C --> E["models/"]

    E --> E1["ArchivosDato.java"]
    E --> E2["Cita.java"]
    E --> E3["ComprobanteAtencion.java"]
    E --> E4["Consulta.java"]
    E --> E5["Diagnostico.java"]
    E --> E6["Duenio.java"]
    E --> E7["EstadoAlerta.java"]
    E --> E8["EstadoCita.java"]
    E --> E9["Fecha.java"]
    E --> E10["HistorialClinico.java"]
    E --> E11["Main.java"]
    E --> E12["Mascota.java"]
    E --> E13["MenuRecepcionista.java"]
    E --> E14["Persistencia.java"]
    E --> E15["Recepcionista.java"]
    E --> E16["Recordatorio.java"]
    E --> E17["RegistroExpediente.java"]
    E --> E18["ServicioRealizado.java"]
    E --> E19["ServidorWeb.java"]
    E --> E20["Tratamiento.java"]
    E --> E21["Vacuna.java"]
    E --> E22["Veterinario.java"]

    D --> F["html/"]
    D --> G["css/"]
    D --> H["img/"]
    D --> I["js/"]
    D --> J["index.html"]

    F --> F1["atencion.html"]
    F --> F2["citas.html"]
    F --> F3["comprobante.html"]
    F --> F4["comprobantes.html"]
    F --> F5["consulta.html"]
    F --> F6["consultas.html"]
    F --> F7["duenio.html"]
    F --> F8["historial.html"]
    F --> F9["index.html"]
    F --> F10["login.html"]
    F --> F11["mascota.html"]
    F --> F12["menu.html"]
    F --> F13["personal.html"]
    F --> F14["recordatorio.html"]
    F --> F15["servicios.html"]

    G --> G1["cesavet-correccione.css"]
    G --> G2["cesavet-files.css"]
    G --> G3["cesavet-login-ajustes.css"]
    G --> G4["cesavet-login.css"]
    G --> G5["styles.css"]

    H --> H1["inicar.secion.jpg"]
    H --> H2["login.panel.jpg"]
    H --> H3["pantalla-principal.jpg"]
    H --> H4["paw-pattern.svg"]

    I --> I1["buscador-expedientes.js"]
    I --> I2["cesavet-fiel.js"]
    I --> I3["expediente-paginas.js"]
    I --> I4["ui.js"]
    I --> I5["validaciones-interfac.js"]

    classDef principal fill:#2563eb,color:#fff,stroke:#1d4ed8
    classDef carpeta fill:#dbeafe,color:#1e3a8a,stroke:#3b82f6
    classDef java fill:#d1fae5,color:#064e3b,stroke:#10b981
    classDef archivos fill:#fef3c7,color:#78350f,stroke:#d97706

    class A principal
    class B,C,D,E,F,G,H,I carpeta
    class J,F1,F2,F3,F4,F5,F6,F7,F8,F9,F10,F11,F12,F13,F14,F15,G1,G2,G3,G4,G5,H1,H2,H3,H4,I1,I2,I3,I4,I5 archivos
    class E1,E2,E3,E4,E5,E6,E7,E8,E9,E10,E11,E12,E13,E14,E15,E16,E17,E18,E19,E20,E21,E22 java
```

