package com.techlab.articulo.menu;

import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.ArticuloAlimenticio;
import com.techlab.articulo.model.ArticuloElectronico;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.repository.Repositorio;
import com.techlab.articulo.utils.Validaciones;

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
                    ingresarArtículo();
                    break;
                case 2:
                    listarArtículos();
                    break;
                case 3:
                    consultarArtículo();
                    break;
                case 4:
                    modificarArtículo();
                    break;
                case 5:
                    eliminarArtículo();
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


    private void ingresarArtículo() {
        if (repoCategorias.estaVacio()) {
            System.out.println("Error: No se pueden crear artículos sin categorías previas.");
            return;
        }


        System.out.println("\nINGRESAR ARTÍCULO");
        System.out.println("1 - Artículo alimenticio");
        System.out.println("2 - Artículo electrónico");

        int tipo = -1;
        do {
            try {
            System.out.print("Seleccione el tipo de artículo: ");
            tipo = scanner.nextInt();
            if (tipo != 1 && tipo != 2) {
                System.out.println("Error: debe elegir 1 o 2.");
            }
        } catch (Exception e) {
            System.out.println("Error: Debe ingresar un número válido (1 o 2).");
            scanner.next();
            tipo = -1;
        }
        } while (tipo != 1 && tipo != 2);

        scanner.nextLine();


        String nombre = pedirNombreArticulo();

        for (Articulo a : repoArticulos.listar()) {
            if (a.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Error: Ya existe un artículo con ese nombre.");
                return;
            }
        }

        double precio = pedirPrecio();

        Categoria catEncontrada = pedirCategoriaExistente();

        int codigoAuto = 1;

        if (!repoArticulos.estaVacio()) {
            int maxId = 0;

            for (Articulo a : repoArticulos.listar()) {
                if (a.getCodigo() > maxId) {
                    maxId = a.getCodigo();
                }
            }
            codigoAuto = maxId + 1;
        }


        
        Articulo nuevoArt;
        if (tipo == 1) {
            System.out.print("Ingrese los días para vencimiento: ");
            int diasParaVencimiento = scanner.nextInt();
            nuevoArt = new ArticuloAlimenticio(codigoAuto, nombre, precio, catEncontrada, diasParaVencimiento);
        } else {
            System.out.print("Ingrese la garantía en meses: ");
            int garantiaMeses = scanner.nextInt();
            nuevoArt = new ArticuloElectronico(codigoAuto, nombre, precio, catEncontrada, garantiaMeses);
        }


        repoArticulos.agregar(nuevoArt);
        System.out.println("\nArtículo '" + nombre + "' guardado correctamente.");



    }
    private void listarArtículos() {

        System.out.println("\nListado de articulos:");
        if (repoArticulos.estaVacio()) {
            System.out.println("No hay articulos registrados.");
        } else {
            for (Articulo c : repoArticulos.listar()) {
                System.out.println(c);
                            }
        }

    }

    private void consultarArtículo() {

        if (repoArticulos.estaVacio()) {
            System.out.println("No hay articulos registrados.");
            return;
        }
        System.out.println("\nIngrese código de articulo a consultar:");

        int cod = scanner.nextInt();
        scanner.nextLine();

        Articulo encontrado = repoArticulos.buscarPorCodigo(cod);
        if (encontrado != null) {
            System.out.println("Nombre: " + encontrado.getNombre() + " - Precio: " + encontrado.calcularPrecioFinal());
        } else {
            System.out.println("No se encontró ningun articulo con el código " + cod);
        }


    }

    private void modificarArtículo() {

        if (repoArticulos.estaVacio()) {
            System.out.println("No hay articulos registrados.");
            return;
        }
        System.out.println("\nIngrese código de articulo a modificar:");

        int cod = scanner.nextInt();
        scanner.nextLine();

        Articulo encontrada = repoArticulos.buscarPorCodigo(cod);

        if (encontrada == null) {
            System.out.println("Error: El articulo no existe.");
            return;
        }

        String nombre = pedirNombreArticulo();

        for (Articulo c : repoArticulos.listar()) {
            if (c.getNombre().equalsIgnoreCase(nombre) && c.getCodigo() != cod) {
                System.out.println("Error: Ya existe otro articulo con ese nombre.");
                return;
            }
        }
        double precio = pedirPrecio();
        Categoria nuevaCat = pedirCategoriaExistente();

        encontrada.setNombre(nombre);
        encontrada.setCategoria(nuevaCat);

        if (encontrada instanceof ArticuloElectronico) {
            ArticuloElectronico elect = (ArticuloElectronico) encontrada;
            elect.setGarantiaMeses(pedirGarantia());
        } else if (encontrada instanceof ArticuloAlimenticio) {
            ArticuloAlimenticio alim = (ArticuloAlimenticio) encontrada;
            alim.setDiasParaVencimiento(pedirDiasParaVencimiento());
        }

        System.out.println("¡Artículo modificado con éxito!");


    }

    private void eliminarArtículo() {

        if (repoArticulos.estaVacio()) {
            System.out.println("No hay articulos registrados.");
            return;
        }
        System.out.println("\nIngrese código de articulo a eliminar:");

        int cod = scanner.nextInt();
        scanner.nextLine();

        Articulo encontrado = repoArticulos.buscarPorCodigo(cod);

        if (encontrado == null) {
            System.out.println("Error: El artículo no existe.");
            return;
        }
        repoArticulos.eliminar(encontrado);
        System.out.println("Artículo eliminado con éxito.");

    }

    private String pedirNombreArticulo() {
        String nombre;
        do {
            System.out.print("Nombre: ");
            nombre = scanner.nextLine().trim();

            if (!Validaciones.validarTextoNoVacio(nombre)) {
                System.out.println("Error: El nombre no puede estar vacío. Por favor, intente de nuevo.");
            }
        } while (!Validaciones.validarTextoNoVacio(nombre));
        return nombre;
    }

    private double pedirPrecio() {
        double precio = -1;
        while (precio < 0) {
            try {
                System.out.print("Precio: ");
                precio = scanner.nextDouble();

                if (!Validaciones.validarNoNegativo(precio)) {
                    System.out.println("El precio no puede ser negativo.");
                    precio = -1;
                }
            } catch (Exception e) {
                System.out.println("Número inválido.");
                scanner.next();
            }
        }
        return precio;
    }

        private Categoria pedirCategoriaExistente() {
        System.out.println("\n--- CATEGORÍAS DISPONIBLES ---");
        for (Categoria c : repoCategorias.listar()) {
            System.out.println("ID: " + c.getCodigo() + " - " + c.getNombre());
        }

        Categoria catEncontrada = null;
        while (catEncontrada == null) {
            System.out.print("Ingrese el código de la categoría para este artículo: ");
            int codCat = scanner.nextInt();
            catEncontrada = repoCategorias.buscarPorCodigo(codCat);
            if (catEncontrada == null) {
                System.out.println("Error: la categoría no existe. Intente de nuevo.");
            }
        }
        return catEncontrada;
    }

    private int pedirGarantia() {
        int garantia = -1;
        while (garantia < 0) {
            System.out.print("Ingrese la garantía en meses: ");
            if (scanner.hasNextInt()) {
                garantia = scanner.nextInt();
                if (garantia < 0) System.out.println("Error: la garantía no puede ser negativa.");
            } else {
                System.out.println("Error: debe ingresar un número entero.");
                scanner.next();
            }
        }
        return garantia;
    }

    private int pedirDiasParaVencimiento() {
        int dias = -1;
        while (dias < 0) {
            System.out.print("Ingrese los días para vencimiento: ");
            if (scanner.hasNextInt()) {
                dias = scanner.nextInt();
                if (dias < 0) System.out.println("Error: los días no pueden ser negativos.");
            } else {
                System.out.println("Error: debe ingresar un número entero.");
                scanner.next();
            }
        }
        return dias;
    }



}