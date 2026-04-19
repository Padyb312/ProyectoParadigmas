package co.edu.poli.entrega2.vista;

import co.edu.poli.entrega2.modelo.*;
import co.edu.poli.entrega2.servicios.ImplementacionOperacionCRUD;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		{

			// crear
			ImplementacionOperacionCRUD operaciones = new ImplementacionOperacionCRUD();
			Scanner teclado = new Scanner(System.in);
			int opcion;
			do {
				System.out.println("--------MENU-------");
				System.out.println("1. Crear Producto");
				System.out.println("2. Mostrar Uno");
				System.out.println("3. Mostrar Todos");
				System.out.println("4. Modificar Producto");
				System.out.println("5. Eliminar");
				System.out.println("6. Serializar Guardar");
				System.out.println("7. Deserializar Buscar");
				System.out.println("8. Salir");
				// Toma_la_opcion
				opcion = teclado.nextInt();
				switch (opcion) {
				case 1:
					// crear_producto
					int opcion2;
					do {
						{
							System.out.println("--------Productos-------");
							System.out.println("1. Crear Abono");
							System.out.println("2. Crear Semillas");
							System.out.println("3. Crear Herramienta/Maquinaria");
							System.out.println("4. Crear Productos Fitosanitarios");
							System.out.println("5. Volver");
							opcion2 = teclado.nextInt();
							switch (opcion2) {
							case 1:
								Abono abonoBase = new Abono();
								// Dato_solicitado#1
								System.out.println("Ingrese ID del producto (String)");
								abonoBase.setId(teclado.next());
								// Dato_solicitado#2
								System.out.println("Ingrese nombre del producto (String)");
								abonoBase.setNombre(teclado.next());
								// Dato_solicitado#3
								System.out.println("Ingrese cantidad del producto (double)");
								abonoBase.setCantidad(teclado.nextDouble());
								// Dato_solicitado#4
								System.out.println("Ingrese fecha de registro (String)");
								abonoBase.setFechaDeRegistro(teclado.next());
								// Dato_solicitado#5
								System.out.println("Ingrese composicion del abono (String)");
								abonoBase.setComposicion(teclado.next());
								System.out.println(operaciones.crear(abonoBase));
								break;
							case 2:
								Semillas semillasBase = new Semillas();
								// Dato_solicitado#1
								System.out.println("Ingrese ID del producto (String)");
								semillasBase.setId(teclado.next());
								// Dato_solicitado#2
								System.out.println("Ingrese nombre del producto (String)");
								semillasBase.setNombre(teclado.next());
								// Dato_solicitado#3
								System.out.println("Ingrese cantidad del producto (double)");
								semillasBase.setCantidad(teclado.nextDouble());
								// Dato_solicitado#4
								System.out.println("Ingrese fecha de registro (String)");
								semillasBase.setFechaDeRegistro(teclado.next());
								System.out.println(operaciones.crear(semillasBase));
								break;
							case 3:
								HerramientaMaquinaria herramientaBase = new HerramientaMaquinaria();
								// Dato_solicitado#1
								System.out.println("Ingrese ID del producto (String)");
								herramientaBase.setId(teclado.next());
								// Dato_solicitado#2
								System.out.println("Ingrese nombre del producto (String)");
								herramientaBase.setNombre(teclado.next());
								// Dato_solicitado#3
								System.out.println("Ingrese cantidad del producto (double)");
								herramientaBase.setCantidad(teclado.nextDouble());
								// Dato_solicitado#4
								System.out.println("Ingrese fecha de registro (String)");
								herramientaBase.setFechaDeRegistro(teclado.next());
								// Dato_solicitado#5
								System.out.println("Ingrese tipo de herramienta/maquinaria (String)");
								herramientaBase.setTipo(teclado.next());
								// Dato_solicitado#6
								System.out.println("Ingrese marca de herramienta/maquinaria (String)");
								herramientaBase.setMarca(teclado.next());
								System.out.println(operaciones.crear(herramientaBase));
								break;
							case 4:
								ProductosFitosanitarios fitosanitarioBase = new ProductosFitosanitarios();
								// Dato_solicitado#1
								System.out.println("Ingrese ID del producto (String)");
								fitosanitarioBase.setId(teclado.next());
								// Dato_solicitado#2
								System.out.println("Ingrese nombre del producto (String)");
								fitosanitarioBase.setNombre(teclado.next());
								// Dato_solicitado#3
								System.out.println("Ingrese cantidad del producto (double)");
								fitosanitarioBase.setCantidad(teclado.nextDouble());
								// Dato_solicitado#4
								System.out.println("Ingrese fecha de registro (String)");
								fitosanitarioBase.setFechaDeRegistro(teclado.next());
								// Dato_solicitado#5
								System.out.println("Ingrese plagas que combate (String)");
								fitosanitarioBase.setPlagas(teclado.next());
								// Dato_solicitado#6
								System.out.println("Ingrese dosis del producto (double)");
								fitosanitarioBase.setDosis(teclado.nextDouble());
								System.out.println(operaciones.crear(fitosanitarioBase));
								break;
							case 5:
								System.out.println("Volviendo...");
								break;
							default:
								System.out.println("Opcion invalida");
							}
						}
					} while (opcion2 != 5);
					break;
				case 2:// MostrarUno
					System.out.println("Ingrese ID del producto a mostrar (String)");
					System.out.println(operaciones.leerUno(teclado.next()));
					break;
				case 3:// MostrarTodos
					Producto[] productos2 = operaciones.leerTodos();
					for (int i = 0; i < productos2.length; i++) {
						System.out.println("Indice = " + i + " " + productos2[i]);
					}
					break;
				case 4:// ModificarProducto
					int opcion3;
					do {
						{
							System.out.println("--------Productos-------");
							System.out.println("1. Modificar Abono");
							System.out.println("2. Modificar Semillas");
							System.out.println("3. Modificar Herramienta/Maquinaria");
							System.out.println("4. Modificar Productos Fitosanitarios");
							System.out.println("5. Volver");
							opcion3 = teclado.nextInt();
							switch (opcion3) {
							case 1:
								System.out.println("Ingrese ID del producto (String)");
								String codigo = teclado.next();
								Abono abonoBase = (Abono) operaciones.leerUno(codigo);
								if (abonoBase != null) {
									// Dato_solicitado#1
									System.out.println("Ingrese nombre del producto (String)");
									abonoBase.setNombre(teclado.next());
									// Dato_solicitado#2
									System.out.println("Ingrese cantidad del producto (double)");
									abonoBase.setCantidad(teclado.nextDouble());
									// Dato_solicitado#3
									System.out.println("Ingrese fecha de registro (String)");
									abonoBase.setFechaDeRegistro(teclado.next());
									// Dato_solicitado#4
									System.out.println("Ingrese composicion del abono (String)");
									abonoBase.setComposicion(teclado.next());
									System.out.println(operaciones.modificar(codigo, abonoBase));
									break;
								} else {
									System.out.println(operaciones.modificar(codigo, null));
									break;
								}
							case 2:
								System.out.println("Ingrese ID del producto (String)");
								String codigo2 = teclado.next();
								Semillas semillasBase = (Semillas) operaciones.leerUno(codigo2);
								if (semillasBase != null) {
									// Dato_solicitado#1
									System.out.println("Ingrese nombre del producto (String)");
									semillasBase.setNombre(teclado.next());
									// Dato_solicitado#2
									System.out.println("Ingrese cantidad del producto (double)");
									semillasBase.setCantidad(teclado.nextDouble());
									// Dato_solicitado#3
									System.out.println("Ingrese fecha de registro (String)");
									semillasBase.setFechaDeRegistro(teclado.next());
									System.out.println(operaciones.modificar(codigo2, semillasBase));
									break;
								} else {
									System.out.println(operaciones.modificar(codigo2, null));
									break;
								}
							case 3:
								System.out.println("Ingrese ID del producto (String)");
								String codigo3 = teclado.next();
								HerramientaMaquinaria herramientaBase = (HerramientaMaquinaria) operaciones
										.leerUno(codigo3);
								if (herramientaBase != null) {
									// Dato_solicitado#1
									System.out.println("Ingrese nombre del producto (String)");
									herramientaBase.setNombre(teclado.next());
									// Dato_solicitado#2
									System.out.println("Ingrese cantidad del producto (double)");
									herramientaBase.setCantidad(teclado.nextDouble());
									// Dato_solicitado#3
									System.out.println("Ingrese fecha de registro (String)");
									herramientaBase.setFechaDeRegistro(teclado.next());
									// Dato_solicitado#4
									System.out.println("Ingrese tipo de herramienta/maquinaria (String)");
									herramientaBase.setTipo(teclado.next());
									// Dato_solicitado#5
									System.out.println("Ingrese marca de herramienta/maquinaria (String)");
									herramientaBase.setMarca(teclado.next());
									System.out.println(operaciones.modificar(codigo3, herramientaBase));
									break;
								} else {
									System.out.println(operaciones.modificar(codigo3, null));
									break;
								}
							case 4:
								System.out.println("Ingrese ID del producto (String)");
								String codigo4 = teclado.next();
								ProductosFitosanitarios fitosanitarioBase = (ProductosFitosanitarios) operaciones
										.leerUno(codigo4);
								if (fitosanitarioBase != null) {
									// Dato_solicitado#1
									System.out.println("Ingrese nombre del producto (String)");
									fitosanitarioBase.setNombre(teclado.next());
									// Dato_solicitado#2
									System.out.println("Ingrese cantidad del producto (double)");
									fitosanitarioBase.setCantidad(teclado.nextDouble());
									// Dato_solicitado#3
									System.out.println("Ingrese fecha de registro (String)");
									fitosanitarioBase.setFechaDeRegistro(teclado.next());
									// Dato_solicitado#4
									System.out.println("Ingrese plagas que combate (String)");
									fitosanitarioBase.setPlagas(teclado.next());
									// Dato_solicitado#5
									System.out.println("Ingrese dosis del producto (double)");
									fitosanitarioBase.setDosis(teclado.nextDouble());
									System.out.println(operaciones.modificar(codigo4, fitosanitarioBase));
									break;
								} else {
									System.out.println(operaciones.modificar(codigo4, null));
									break;
								}
							case 5:
								System.out.println("Volviendo...");
								break;
							default:
								System.out.println("Opcion invalida");
							}
						}
					} while (opcion3 != 5);
					break;
				case 5:// EliminarProducto
					System.out.println("Ingrese ID del producto a eliminar (String)");
					System.out.println(operaciones.eliminar(teclado.next()));
					break;
				case 6:// Serializar
					String patch = "";
					String name = "Productos";
					Producto[] productos = operaciones.leerTodos();
					System.out.println(operaciones.serializar(productos, patch, name));
					break;
				case 7:// Deserializar
					String patch2 = "";
					String name2 = "Productos";
					Producto[] productos0 = operaciones.deserializar(patch2, name2);
					for (int i = 0; i < productos0.length; i++) {
						operaciones.crear(productos0[i]);
					}
					System.out.println("Deserializado");
					break;
				case 8:// Salir
					System.out.println("Saliendo");
					break;
				default:
					System.out.println("Opcion invalida");
				}
			} while (opcion != 8);
		}

	}
}