module Agendacontactos_BD_DelgadoLady {
	//Requerimientos para JavaFX
	requires javafx.controls; // Para componentes GUI
	requires javafx.fxml; //Para cargar archivos FXML
	
	//Requerimiento para trabajar con base de datos
	requires java.sql;
	
	//Abrir el paquete 'application' para JavaFX
	opens application to javafx.graphics, javafx.fxml;
	
	//Exportar el paquete si es necesario para otro módulos (opcional)
	exports application;
}
