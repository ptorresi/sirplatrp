package tools;

//import java.io.FileReader;
//import java.io.IOException;
//import java.sql.Connection;
//import java.sql.DriverManager;
//import java.sql.PreparedStatement;
//import java.sql.SQLException;
//
//import com.opencsv.CSVReader;
//import com.opencsv.exceptions.CsvException;
//
//import database.Conex;

//public class CsvToMySQLImporter {
//    public static void main(String[] args) {
//        String csvFilePath = "C:\\Users\\ptorr\\Sirpla Dropbox\\Clientes\\TransportePadrino\\BaseCliente\\BaseClienteModif2.csv";
//        String dbUrl = "jdbc:mysql://localhost:3306/nombre_de_la_base_de_datos";
//        String dbUsername = "tu_usuario";
//        String dbPassword = "tu_contraseña";
//
//        try  (Connection conn = Conex.getConnection(false);
//             CSVReader reader = new CSVReader(new FileReader(csvFilePath))) {
//
//            String[] headers = reader.readNext(); // Leer la primera línea del archivo (encabezados)
//
//            String insertQuery = generateInsertQuery(headers);
//
//            String[] record;
//            while ((record = reader.readNext()) != null) {
//                PreparedStatement stmt = conn.prepareStatement(insertQuery);
//
//                for (int i = 0; i < record.length-1; i++) {
//                	if (i==8) {
//                		if(record[i].length()>3) {
//                			stmt.setString(i+1, record[i].substring(1, 3));
//                		}else {
//                			stmt.setString(i + 1, record[i]);
//                		}
//                	}else {
//                		if (i==9) {
//                			if(record[i].length()>3) {
//                    			stmt.setString(i+1, record[i].substring(1, 3));
//                    		}else {
//                    			stmt.setString(i + 1, record[i]);
//                    		}
//                		} else {
//                			if (i==10) {
//                    			if(record[i].length()>45) {
//                        			stmt.setString(i+1, record[i].substring(1, 45));
//                        		}else {
//                        			stmt.setString(i + 1, record[i]);
//                        		}
//                    		} else {
//                    			stmt.setString(i + 1, record[i]);
//                    		}
//                		}
//
//
//                	}
//                }
//
//                stmt.executeUpdate();
//                stmt.close();
//            }
//
//            System.out.println("Importación de CSV a MySQL completada exitosamente.");
//
//        } catch (IOException | CsvException | SQLException e) {
//            e.printStackTrace();
//
//        }
//   }

//    private static String generateInsertQuery(String[] headers) {
//        StringBuilder sb = new StringBuilder();
//        sb.append("INSERT INTO clientes (");
//
//        for (int i = 0; i < headers.length-1; i++) {
//            sb.append("`").append(headers[i]).append("`");
//            if (i < headers.length - 2) {
//                sb.append(", ");
//            }
//        }
//
//        sb.append(") VALUES (");
//
//        for (int i = 0; i < headers.length-1; i++) {
//            sb.append("?");
//            if (i < headers.length - 2) {
//                sb.append(", ");
//            }
//        }
//
//        sb.append(")");
//
//        return sb.toString();
//    }
//}
