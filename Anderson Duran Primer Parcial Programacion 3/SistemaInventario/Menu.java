import java.util.*;
public class Menu {
    
    public  void main(){
        Productos productos = new Productos("", "", 0);
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        do{
        System.out.println("Menu Interactivo");
        System.out.println("1.Registrar Producto");
        System.out.println("2.Consultar el listado de productos registrados");
        System.out.println("3.Buscar un producto por su código");
        System.out.println("4.Registrar ventas de productos");
        System.out.println("5.Mostrar el historial de ventas de un producto");
        System.out.println("6.Calcular y mostrar el total acumulado vendido por producto");
        System.out.println("7.Actualizar automáticamente el stock después de cada venta");
        System.out.println("8.Guardar la información en un archivo");
        System.out.println("9.Cargar la información desde un archivo");
        System.out.println("0.Salir del Sistema");
        System.out.print("Seleccione una Opcion: ");

        
        opcion = sc.nextInt();
        

        
            switch(opcion){
                case 1:
                productos.RegistrarProducto();
                    break;
                case 2:
                Productos.ListadoProductos();
                    break;
                case 3:
                System.out.print("Digite el codigo del producto a buscar: ");
                String buscar = sc.nextLine();
                productos.BuscarProductos(buscar);
                    break;
                case 4:
                productos.RegistrarVentas();
                    break;
                case 5:
                     
                    break;
                case 6:

                     break;
                case 7:
                
                     break;
                case 8:
                String producto = sc.nextLine();
                String codigo = sc.nextLine();
                  productos.GuardarInformacionTxt(producto, codigo);
                     break;
                case 9:
                productos.MostrarInformacionTxt();
                    break;

                default:
                System.out.println("Opcion Incorrecta");
                
            }
        }while(opcion != 0);
        
              
        }


    
    }

