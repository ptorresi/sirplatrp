package database;

import java.io.Serializable;
import java.sql.SQLException;
import java.util.List;

import colecciones.Colecciones;
import colecciones.Colecciones.OrdenCarga;
import entities.Usuario;

public class OrdenCargaDAO extends FuncionesConex implements Serializable {

	private static final String SQL_INSERT = "INSERT INTO " +  Colecciones.OrdenCarga.NOMBRE_TABLA + " ( " +
            Colecciones.OrdenCarga.ID_ORDENCARGA + ", " +
            Colecciones.OrdenCarga.ID_MOVIL + ", " +
            Colecciones.OrdenCarga.ID_CHOFER + ", " +
            Colecciones.OrdenCarga.CODIGO_ORDENCARGA + ", " +
            Colecciones.OrdenCarga.MARCA + ", " +
            Colecciones.OrdenCarga.MODELO + ", " +
            Colecciones.OrdenCarga.PATENTE + ", " +
            Colecciones.OrdenCarga.NRO_BIEN + ", " +
            Colecciones.OrdenCarga.LLEVA_SEMI + ", " +
            Colecciones.OrdenCarga.ID_MOVIL_SEMI + ", " +
            Colecciones.OrdenCarga.MARCA_SEMI + ", " +
            Colecciones.OrdenCarga.MODELO_SEMI + ", " +
            Colecciones.OrdenCarga.PATENTE_SEMI + ", " +
            Colecciones.OrdenCarga.NRO_BIEN_SEMI + ", " +
            Colecciones.OrdenCarga.NOMBRE_CHOFER + ", " +
            Colecciones.OrdenCarga.FECHA_CIERRE + ", " +
            Colecciones.OrdenCarga.USERNAME_APERTURA + ", " +
            Colecciones.OrdenCarga.USERNAME_CIERRE + ", " +
            Colecciones.OrdenCarga.ESTADO + ", " +
            Colecciones.OrdenCarga.ID_EMPRESA + ", " +
            Colecciones.OrdenCarga.FECHA_APERTURA + ", " +
            Colecciones.OrdenCarga.ID_UBICACION_ORIGEN + ", " +
            Colecciones.OrdenCarga.ID_UBICACION_DESTINO + ", " +
            Colecciones.OrdenCarga.COD_UBICACION_ORIGEN + ", " +
            Colecciones.OrdenCarga.COD_UBICACION_DESTINO + ", " +
            Colecciones.OrdenCarga.NOTA + ", " +
            Colecciones.OrdenCarga.PRECIO_TOTAL_DECLARADO + ", " +
            Colecciones.OrdenCarga.PRECIO_TOTAL_SEGURO +
            ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
	
	private static final String SQL_UPDATE = "UPDATE " + Colecciones.OrdenCarga.NOMBRE_TABLA + " SET " +
            Colecciones.OrdenCarga.ID_MOVIL + " = ?, " +
            Colecciones.OrdenCarga.ID_CHOFER + " = ?, " +
            Colecciones.OrdenCarga.CODIGO_ORDENCARGA + " = ?, " +
            Colecciones.OrdenCarga.MARCA + " = ?, " +
            Colecciones.OrdenCarga.MODELO + " = ?, " +
            Colecciones.OrdenCarga.PATENTE + " = ?, " +
            Colecciones.OrdenCarga.NRO_BIEN + " = ?, " +
            Colecciones.OrdenCarga.LLEVA_SEMI + " = ?, " +
            Colecciones.OrdenCarga.ID_MOVIL_SEMI + " = ?, " +
            Colecciones.OrdenCarga.MARCA_SEMI + " = ?, " +
            Colecciones.OrdenCarga.MODELO_SEMI + " = ?, " +
            Colecciones.OrdenCarga.PATENTE_SEMI + " = ?, " +
            Colecciones.OrdenCarga.NRO_BIEN_SEMI + " = ?, " +
            Colecciones.OrdenCarga.NOMBRE_CHOFER + " = ?, " +
            Colecciones.OrdenCarga.FECHA_CIERRE + " = ?, " +
            Colecciones.OrdenCarga.USERNAME_APERTURA + " = ?, " +
            Colecciones.OrdenCarga.USERNAME_CIERRE + " = ?, " +
            Colecciones.OrdenCarga.ESTADO + " = ?, " +
            Colecciones.OrdenCarga.ID_EMPRESA + " = ?, " +
            Colecciones.OrdenCarga.FECHA_APERTURA + " = ?, " +
            Colecciones.OrdenCarga.ID_UBICACION_ORIGEN + " = ?, " +
            Colecciones.OrdenCarga.ID_UBICACION_DESTINO + " = ?, " +
            Colecciones.OrdenCarga.COD_UBICACION_ORIGEN + " = ?, " +
            Colecciones.OrdenCarga.COD_UBICACION_DESTINO + " = ?, " +
            Colecciones.OrdenCarga.NOTA + " = ?, " +
            Colecciones.OrdenCarga.PRECIO_TOTAL_DECLARADO + " = ?, " +
            Colecciones.OrdenCarga.PRECIO_TOTAL_SEGURO + " = ? " +
            "WHERE " + Colecciones.OrdenCarga.ID_ORDENCARGA + " = ?";
	
	@Override
	public Object AgregarDatos(Object o, Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean ModificarDatos(Object o, Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean BorrarDatos(Object o, Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public Object CargarClase(Object o, Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<?> Listar(Usuario usuario) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

}
