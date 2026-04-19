package co.edu.poli.entrega2.servicios;

import co.edu.poli.entrega2.modelo.Producto;

public interface OperacionArchivo {
   public String serializar(Producto[] obj, String path, String name);
   public  Producto[] deserializar(String path, String name);
}
