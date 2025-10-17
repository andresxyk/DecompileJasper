/**
 * 
 */
package mx.com.gda;

import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.engine.xml.JRXmlWriter;

/**
 * 
 */
public class JRXML {

	public static String sourcePath;
	public static String destinationPath;

	/**
	 * @param args
	 * @throws JRException
	 */
	public static void main(String[] args) throws JRException {
		if(args.length == 0)
			System.out.println("Error No esta recibiendo parametros");
		
		if(args.length == 1)
			System.out.println("Error Falta segundo parametros");
		/**sourcePath = "C:\\mnt\\ReportePagosAllClientes.jasper";
		destinationPath = "C:\\mnt\\ReportePagosAllClientes.jrxml";*/
		
		sourcePath = args[0];
		destinationPath = args[1];
		
		System.out.println("fuente: " + sourcePath);
		System.out.println("Destino: " + destinationPath);
		JasperReport report = (JasperReport) JRLoader.loadObject(sourcePath);
		JRXmlWriter.writeReport(report, destinationPath, "UTF-8");

	}

}
