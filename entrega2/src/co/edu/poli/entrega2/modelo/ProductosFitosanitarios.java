package co.edu.poli.entrega2.modelo;

public class ProductosFitosanitarios extends Producto {

    private String plagas;
    private double dosis;

    public String getPlagas() {
        return plagas;
    }

    public void setPlagas(String plagas) {
        this.plagas = plagas;
    }

    public double getDosis() {
        return dosis;
    }

    public void setDosis(double dosis) {
        this.dosis = dosis;
 
    }

	@Override
	public String toString() {
		return "ProductosFitosanitarios [plagas=" + plagas + ", dosis=" + dosis + ", toString()=" + super.toString()
				+ "]";
	}

	
    
}
