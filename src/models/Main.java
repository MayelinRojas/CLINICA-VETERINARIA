public class Main {
    public static void main(String[] args) throws Exception {
        String appData = System.getenv("APPDATA");

java.nio.file.Path carpetaDatos =
    java.nio.file.Paths.get(appData, "CESAVET");

java.nio.file.Files.createDirectories(carpetaDatos);
        Recepcionista recepcionista = new Recepcionista("Recepcionista", "0000");
        Persistencia persistencia = new Persistencia(
    carpetaDatos.resolve("datos_clinica.txt").toString()
);

        persistencia.cargar(recepcionista);

 

        final Recepcionista datos = recepcionista;
        final Persistencia archivo = persistencia;
        Runtime.getRuntime().addShutdownHook(new Thread(() -> archivo.guardar(datos)));

        java.nio.file.Path carpetaWeb =
    java.nio.file.Paths.get("web");

if (!java.nio.file.Files.isDirectory(carpetaWeb)) {
    carpetaWeb = java.nio.file.Paths.get("app", "web");
}

ServidorWeb servidor = new ServidorWeb(
    recepcionista,
    persistencia,
    carpetaWeb.toAbsolutePath().toString()
);
        servidor.iniciar(Integer.getInteger("cesavet.puerto", 8080));
    }
}
