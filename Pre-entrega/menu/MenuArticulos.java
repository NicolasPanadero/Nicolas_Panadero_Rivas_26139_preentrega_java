package com.techlab.articulo.menu;

import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.ArticuloAlimenticio;
import com.techlab.articulo.model.ArticuloElectronico;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.repository.Repositorio;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

/**
 * CONSIGNA DE ESTA CLASE
 * ------------------------------------------------------------
 * Esta clase debe heredar de Menu y encargarse del CRUD de artículos.
 *
 * Debe trabajar con:
 * - Repositorio<Articulo>
 * - Repositorio<Categoria>
 *
 * ¿Por qué necesita también categorías?
 * Porque un artículo debe asociarse a una categoría ya existente.
 *
 * FUNCIONALIDADES ESPERADAS
 * ------------------------------------------------------------
 * 1) Ingresar artículo
 * 2) Listar artículos
 * 3) Consultar un artículo por código
 * 4) Modificar un artículo
 * 5) Eliminar un artículo
 * 0) Volver
 *
 * REQUISITOS IMPORTANTES
 * ------------------------------------------------------------
 * - Antes de crear un artículo, debe verificarse que existan categorías.
 * - Debe preguntarse qué tipo de artículo se quiere crear:
 *   - electrónico
 *   - alimenticio
 * - Debe pedirse:
 *   - nombre
 *   - precio
 *   - categoría por código
 * - Si es electrónico:
 *   - garantía en meses
 * - Si es alimenticio:
 *   - días para vencimiento
 *
 * VALIDACIONES
 * ------------------------------------------------------------
 * - nombre no vacío
 * - precio no negativo
 * - categoría existente
 * - garantía no negativa
 * - días para vencimiento no negativos
 *
 * SUGERENCIA DE MÉTODOS
 * ------------------------------------------------------------
 * - ingresarArticulo()
 * - listarArticulos()
 * - consultarArticulo()
 * - modificarArticulo()
 * - eliminarArticulo()
 * - pedirCategoriaExistente()
 * - pedirNombreArticulo()
 * - pedirPrecioArticulo()
 * - pedirGarantia()
 * - pedirDiasParaVencimiento()
 */
public class MenuArticulos extends Menu {

    private Repositorio<Articulo> repoArticulos;
    private Repositorio<Categoria> repoCategorias;

    public MenuArticulos(Scanner scanner, Repositorio<Articulo> repoArticulos, Repositorio<Categoria> repoCategorias) {
        super(scanner);
        this.repoArticulos = repoArticulos;
        this.repoCategorias = repoCategorias;
    }

    @Override
    public void mostrarMenu() {
        System.out.println("\n--- MENÚ ARTÍCULOS ---");
        System.out.println("1 - Ingresar artículo");
        System.out.println("2 - Listar artículos");
        System.out.println("3 - Consultar artículo");
        System.out.println("4 - Modificar artículo");
        System.out.println("5 - Eliminar artículo");
        System.out.println("0 - Volver");
    }

    private double pedirPrecio() {
        double precio = -1;
        while (precio < 0) {
            try {
                System.out.print("Precio: ");
                precio = scanner.nextDouble();
                if (precio < 0) System.out.println("El precio no puede ser negativo.");
            } catch (Exception e) {
                System.out.println("Número inválido.");
                scanner.next();
            }
        }
        return precio;
    }

    @Override
    public void ejecutar() {
        // TODO:
        // Implementar el loop del menú y llamar a los métodos correspondientes.

        int opcion;
        do {
            mostrarMenu();
            opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    ingresarCategoria();
                    break;
                case 2:
                    listarCategorias();
                    break;
                case 3:
                    consultarCategorias();
                    break;
                case 4:
                    modificarCategoria();
                    break;
                case 5:
                    eliminarCategorias();
                    break;
                case 0:
                    System.out.println("\nVolviendo al menú principal\n");
                    break;
                default:
                    System.out.println("\nOpción no válida.\n");
            }
        } while (opcion != 0);


                // TODO:
                // Implementar todos los métodos del CRUD de artículos.
            }




        switch (opcion) {

        case 1:
            if (repoCategorias.estaVacio()) {
                System.out.println("Error: No se pueden crear artículos sin categorías previas.");
                break;
            }

            System.out.println("\nIngrese nuevo Artículo:");
            scanner.nextLine();

            String nombre = "";
            while (nombre.isEmpty()) {
                System.out.print("Nombre del producto: ");
                nombre = scanner.nextLine().trim();
            }

            double precio = pedirPrecio();

            System.out.print("Código de categoría: ");
            int codCat = scanner.nextInt();
            Categoria catEncontrada = repoCategorias.buscarPorCodigo(codCat);

            if (catEncontrada == null) {
                System.out.println("Categoría inexistente. Abortando...");
                break;
            }

            System.out.println("Tipo de artículo: 1- Electrónico, 2- Alimenticio");
            int tipo = scanner.nextInt();

            Articulo nuevoArt = null;
            int codigoAuto = repoArticulos.listar().size() + 1;

            if (tipo == 1) {
                System.out.print("Garantía (meses): ");
                int meses = scanner.nextInt();
                nuevoArt = new ArticuloElectronico(codigoAuto, nombre, precio, catEncontrada, meses);
            } else if (tipo == 2) {
                System.out.print("Días para vencimiento: ");
                int dias = scanner.nextInt();
                nuevoArt = new ArticuloAlimenticio(codigoAuto, nombre, precio, catEncontrada, dias);
            }


            if (nuevoArt != null) {
                repoArticulos.agregar(nuevoArt);
                System.out.println("Producto guardado");
            }
            break;

        case 2:

    }
}