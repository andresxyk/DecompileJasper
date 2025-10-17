/**
 * 
 */
package mx.com.gda;

import net.sf.jasperreports.engine.JasperCompileManager;

/**
 * 
 */
public class compilarJRXMLtoJasper {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		 try {
			 
			 if(args.length == 0)
					System.out.println("Error No esta recibiendo parametros");
				
				if(args.length == 1)
					System.out.println("Error Falta segundo parametros");
				/**sourcePath = "C:\\mnt\\ReportePagosAllClientes.jasper";
				destinationPath = "C:\\mnt\\ReportePagosAllClientes.jrxml";*/
				
				
	            // Ruta del archivo fuente (.jrxml)
	            String sourcePath = "C:\\mnt\\ReportePagos.jrxml";

	            // Ruta de salida del archivo compilado (.jasper)
	            String destinationPath = "C:\\mnt\\ReportePagos_new.jasper";
	            
	            sourcePath = args[0];
				destinationPath = args[1];
				
				System.out.println("fuente: " + sourcePath);
				System.out.println("Destino: " + destinationPath);

	         /*   System.out.println("Compilando reporte...");
	            JasperReport jasperReport = JasperCompileManager.compileReport(sourcePath);*/

	            // Guarda el .jasper en disco
	            JasperCompileManager.compileReportToFile(sourcePath, destinationPath);

	            System.out.println("Reporte compilado exitosamente: " + destinationPath);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	}

}
