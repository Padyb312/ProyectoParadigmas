package co.edu.poli.entrega2.servicios;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import co.edu.poli.entrega2.modelo.*;


public class ImplementacionOperacionCRUD implements  OperacionArchivo ,OperacionesCRUD {

	
	private Producto[] trajes = new Producto[2];

	
	private int contador = 0;

	
	@Override
	public String crear(Producto objeto) {

		for (int i = 0; i < trajes.length; i++) {
			if (trajes[i] == null) {
				trajes[i] = objeto;
				contador++;
				return "Save!";
			}
		}
		// Redimensionamiento dinámico si el arreglo está lleno
		Producto[] Productosaux = new Producto[trajes.length * 2];
		System.arraycopy(trajes, 0, Productosaux, 0, trajes.length);
		Productosaux[trajes.length] = objeto;
		trajes = Productosaux;
		contador++;
		return "Save!!";
	}

	
	@Override
	public Producto leerUno(String numero_traje) {

		for (int i = 0; i < trajes.length; i++) {
			if (trajes[i] != null && trajes[i].getId().equals(numero_traje)) {
				return trajes[i];
			}
		}
		return null;
	}

	
	@Override
	public Producto[] leerTodos() {
		return trajes;
	}

	
	@Override
	public String modificar(String numero_traje, Producto objeto) {
		if (leerUno(numero_traje) != null) {
			eliminar(numero_traje);
			crear(objeto);
			return "Producto modificado";
		}
		return "Producto no encontrado";
	}

	
	@Override
	public Producto eliminar(String numero_traje) {
		if (leerUno(numero_traje) != null) {
			for (int i = 0; i < trajes.length; i++) {
				if (trajes[i] != null && trajes[i].getId().equals(numero_traje)) {
					Producto eliminado = trajes[i];
					trajes[i] = null;
					--contador;
					return eliminado;
				}
			}
		}
		return null;
	}


	@Override
	public String serializar(Producto[] Trajes, String path, String name) {
		try {
			FileOutputStream fos = new FileOutputStream(path + name);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			oos.writeObject(Trajes);
			oos.close();
			fos.close();
			return "File create!!";
		} catch (IOException ioe) {
			return "Error file " + ioe.getMessage();
		}
	}

	
	
	
	@Override
	public Producto[] deserializar(String path, String name) {
		Producto[] a = null;
		try {
			FileInputStream fis = new FileInputStream(path + name);
			ObjectInputStream ois = new ObjectInputStream(fis);
			a = (Producto[]) ois.readObject();
			ois.close();
			fis.close();
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		} catch (ClassNotFoundException c) {
			System.err.println(c.getMessage());
		}
		return a;
	}
}