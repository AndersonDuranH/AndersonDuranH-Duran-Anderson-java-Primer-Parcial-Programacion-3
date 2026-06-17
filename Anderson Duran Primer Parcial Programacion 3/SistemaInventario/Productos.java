import java.util.Scanner;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
class Productos{
    private String nombre;
    private String codigo;
    private double precio;
    private static ArrayList<Productos> productos = new ArrayList<>();

    public  Productos(String nombre, String codigo, double precio){
        this.nombre = nombre;
        this.codigo = codigo;
        this.precio = precio;
    }

    public double getPrecio(){
        return precio;
    }

    public String getNombre(){
        return nombre;
    }

    public String getCodigo(){
        return codigo;
    }

    public void RegistrarProducto(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite Nombre del producto");
        nombre = sc.nextLine();
        

        System.out.println("Digite el codigo del Producto: ");
        codigo = sc.nextLine();
        

        productos.add(new Productos(nombre, codigo, precio));
        
        System.out.println("Producto Registrado Correctamente");
        System.out.println();

        GuardarInformacionTxt(nombre, codigo);

         return;
    }


    public static void ListadoProductos(){
        if(productos.isEmpty()){
            System.out.println("No hay productos Registrados");
        }
            try{

                for(int i = 0; i < productos.size(); i++){
                    System.out.println("Productos Registrados: ");
                    System.out.println("Nombre" + productos.get(i).getNombre());
                    System.out.println("Codigo:" + productos.get(i).getCodigo());
                    System.out.println();

                    
                }
            }catch (IllegalArgumentException e){
                System.out.println("Error: SOLO LETRAS");
            }catch(NullPointerException e){
                System.out.println("El nombre/codigo no puede estar vacio");
            }
        
    }

        public void BuscarProductos(String codigo){
        if(productos.isEmpty()){
            System.out.println("La lista esta vacia...");
        }else{
            for(Productos v : productos){
            if(v.getCodigo() == codigo){
                System.out.println("Producto Encontrado");
                System.out.println("Nombre:" + v.getNombre());
                System.out.println("Codigo:" + v.getCodigo());
            }else{
                System.out.println("No se encontro el producto..");
                }
            }
        }
    }

    public void RegistrarVentas(){
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite el nombre del producto: ");
        nombre = sc.nextLine();

        System.out.println("Digite el Precio: ");
        precio = sc.nextInt();

        productos.add(new Productos(nombre, codigo, precio));
        
        System.out.println("Producto Registrado Correctamente");
        System.out.println();

        GuardarInformacionTxt(nombre, codigo);

    }

        

        public void GuardarInformacionTxt(String nombre, String codigo){
        try{
            FileWriter fw = new FileWriter("Registro.txt", true);
            BufferedWriter bf = new BufferedWriter(fw);
            bf.write(nombre);
            bf.write(codigo);
            bf.close();
        }catch(IOException e){
            System.out.println("Error: " + e.getMessage());
        }
    } 

        public void MostrarInformacionTxt(){
        try{
            String linea;
            FileReader fr = new FileReader("Registro.txt");
            BufferedReader br = new BufferedReader(fr);
        }catch(IOException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
    }
