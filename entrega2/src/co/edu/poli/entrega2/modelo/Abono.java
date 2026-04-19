package co.edu.poli.entrega2.modelo;

public class Abono extends Producto {

    private String composicion;

    public String getComposicion() {
        return composicion;
    }

    public void setComposicion(String composicion) {
        this.composicion = composicion;
    }

	@Override
	public String toString() {
		return "Abono [composicion=" + composicion + ", " + super.toString() + "]";
	}
    

    
    
}
