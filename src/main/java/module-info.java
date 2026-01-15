/**
 * Definición del módulo para la aplicación NbaFX.
 * <p>
 * Este archivo configura las dependencias y permisos de acceso necesarios
 * para que la aplicación funcione bajo la arquitectura modular de Java,
 * eliminando la necesidad de una clase Launcher auxiliar.
 */
module com.liceolapaz.mgr.nbafxmgr {
    // Módulos de JavaFX necesarios
    requires javafx.controls;
    requires javafx.fxml;

    // Módulo para acceso a Base de Datos (JDBC)
    requires java.sql;

    // Permitir que JavaFX acceda a los controladores y a la clase principal (reflexión)
    opens com.liceolapaz.mgr.nbafxmgr to javafx.fxml;
    opens com.liceolapaz.mgr.nbafxmgr.controller to javafx.fxml;

    // Exportar el paquete principal para que pueda ser iniciado
    exports com.liceolapaz.mgr.nbafxmgr;
}