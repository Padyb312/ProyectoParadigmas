package co.edu.poli.entrega2.servicios;

import co.edu.poli.entrega2.modelo.Producto;

public interface OperacionesCRUD {
	public String crear(Producto objeto);

	public Producto leerUno(String id);

	public Producto[] leerTodos();

	public String modificar(String idProducto, Producto obj);

	public Producto eliminar(String idProducto);
}
