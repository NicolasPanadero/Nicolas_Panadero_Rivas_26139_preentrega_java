package com.techlab.articulo.menu;

/**
 * CONSIGNA DE ESTA CLASE
 * ------------------------------------------------------------
 * Esta clase debe heredar de Menu y encargarse del CRUD de categorías.
 *
 * Debe trabajar con:
 * - Repositorio<Categoria>
 * - Repositorio<Articulo>
 *
 * ¿Por qué necesita también artículos?
 * Porque antes de eliminar una categoría debe verificarse si está
 * siendo utilizada por algún artículo.
 *
 * FUNCIONALIDADES ESPERADAS
 * ------------------------------------------------------------
 * 1) Ingresar categoría
 * 2) Listar categorías
 * 3) Consultar una categoría por código
 * 4) Modificar una categoría
 * 5) Eliminar una categoría
 * 0) Volver
 *
 * VALIDACIONES
 * ------------------------------------------------------------
 * - nombre no vacío
 * - descripción no vacía
 * - no permitir categorías repetidas por nombre
 *
 * REGLA DE NEGOCIO IMPORTANTE
 * ------------------------------------------------------------
 * No se puede eliminar una categoría si existe al menos un artículo
 * asociado a ella.
 *
 * SUGERENCIA DE MÉTODOS
 * ------------------------------------------------------------
 * - ingresarCategoria()
 * - listarCategorias()
 * - consultarCategoria()
 * - modificarCategoria()
 * - eliminarCategoria()
 * - categoriaTieneArticulosAsociados(...)
 */

import java.util.ArrayList;
import java.util.Scanner;
import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.repository.Repositorio;

public class MenuCategorias extends Menu {


    private Repositorio<Categoria> repoCategorias;
    private Repositorio<Articulo> repoArticulos;

    public MenuCategorias(Scanner scanner, Repositorio<Categoria> repoCategorias, Repositorio<Articulo> repoArticulos) {
        super(scanner);
        this.repoCategorias = repoCategorias;
        this.repoArticulos = repoArticulos;
    }

    @Override
    public void mostrarMenu() {
        System.out.println("\nMENÚ CATEGORÍAS");
        System.out.println("1- Ingresar categoría");
        System.out.println("2- Listar categorías");
        System.out.println("3- Consultar categoría");
        System.out.println("4- Modificar categoría");
        System.out.println("5- Eliminar categoría");
        System.out.println("0- Volver");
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

    }

    // TODO:
    // Implementar todos los métodos del CRUD de categorías.



    private void ingresarCategoria() {
        System.out.println("\nNueva Categoría\n");

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();


        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }


        for (Categoria c : repoCategorias.listar()) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Error: Ya existe una categoría con ese nombre.");
                return;
            }
        }

        System.out.print("Descripción: ");
        String descripcion = scanner.nextLine().trim();

        int codigo = repoCategorias.listar().size() + 1;

        Categoria nueva = new Categoria(codigo, nombre, descripcion);
        repoCategorias.agregar(nueva);
        System.out.println("Categoría '" + nombre + "' creada con código: " + codigo);
    }

    private void listarCategorias() {
        System.out.println("\nListado de Categorías:");
        if (repoCategorias.estaVacio()) {
            System.out.println("No hay categorías registradas.");
        } else {
            for (Categoria c : repoCategorias.listar()) {
                System.out.println("ID: " + c.getCodigo() + " | Nombre: " + c.getNombre() + " | Descripción: " + c.getDescripcion());
            }
        }

    }

    private void consultarCategorias() {
        if (repoCategorias.estaVacio()) {
            System.out.println("No hay categorías registradas.");
            return;
        } else {
            System.out.println("\nIngrese código de categoría a consultar:");
        }
        int cod = scanner.nextInt();
        scanner.nextLine();

        Categoria encontrada = repoCategorias.buscarPorCodigo(cod);
        if (encontrada != null) {
            System.out.println("Nombre: " + encontrada.getNombre() + " - Descripción: " + encontrada.getDescripcion());
        } else {
            System.out.println("No se encontró ninguna categoría con el código " + cod);
        }


    }



    private void modificarCategoria() {

        if (repoCategorias.estaVacio()) {
            System.out.println("No hay categorías registradas.");
            return;
        } else {
            System.out.println("\nIngrese código de categoría a modificar:");
        }
        int cod = scanner.nextInt();
        scanner.nextLine();

        Categoria encontrada = repoCategorias.buscarPorCodigo(cod);

        if (encontrada == null) {
            System.out.println("Error: La categoría no existe.");
            return;
        }

        System.out.println("Ingrese nuevo nombre (Actual: " + encontrada.getNombre() + "): ");
        String nombre = scanner.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío. No se realizaron cambios.");
            return;
        }
        for (Categoria c : repoCategorias.listar()) {
            if (c.getNombre().equalsIgnoreCase(nombre) && c.getCodigo() != cod) {
                System.out.println("Error: Ya existe otra categoría con ese nombre.");
                return;
            }
        }
        System.out.print("Ingrese nueva descripción: ");
        String descripcion = scanner.nextLine().trim();

        if (descripcion.isEmpty()) {
            System.out.println("La descripción no puede estar vacía.");
            return;
        }
        encontrada.setNombre(nombre);
        encontrada.setDescripcion(descripcion);

        System.out.println("¡Categoría modificada con éxito!");

    }


    private void eliminarCategorias() {

        if (repoCategorias.estaVacio()) {
            System.out.println("No hay categorías registradas.");
            return;
        } else {
            System.out.println("\nIngrese código de categoría a eliminar:");
        }
        int cod = scanner.nextInt();
        scanner.nextLine();

        Categoria encontrada = repoCategorias.buscarPorCodigo(cod);

        if (encontrada == null) {
            System.out.println("Error: La categoría no existe.");
            return;
        }

        // Regla de negocio: Valida si hay artículos usando esa categoria
        boolean tieneArticulos = false;
        for (Articulo a : repoArticulos.listar()) {
            if (a.getCategoria().getCodigo() == cod) {
                tieneArticulos = true;
                break;
            }

        }

        if (tieneArticulos) {
            System.out.println("No se puede eliminar: Hay artículos asociados a '" + encontrada.getNombre());
        } else {
            repoCategorias.eliminar(encontrada);
            System.out.println("Categoría eliminada con éxito.");
        }
    }

}
