package com.techlab.articulo.model;

import com.techlab.articulo.interfaces.Calculable;
import com.techlab.articulo.interfaces.Identificable;

/**
 * CONSIGNA DE ESTA CLASE
 * ------------------------------------------------------------
 * Esta clase debe heredar de Articulo.
 *
 * Representa un artículo alimenticio.
 *
 * ATRIBUTO ESPECÍFICO
 * ------------------------------------------------------------
 * - diasParaVencimiento : int
 *
 * ESTA CLASE DEBE
 * ------------------------------------------------------------
 * - tener constructor
 * - tener getters y setters
 * - sobrescribir getTipoArticulo()
 * - sobrescribir calcularPrecioFinal()
 *
 * IDEA DIDÁCTICA PARA calcularPrecioFinal()
 * ------------------------------------------------------------
 * Podés definir una regla propia, por ejemplo:
 * - si faltan pocos días para vencer, aplicar descuento
 * - si no, mantener el precio
 */
public class ArticuloAlimenticio extends Articulo implements Calculable, Identificable {

    private int diasParaVencimiento;

    // TODO:
    // Crear constructor.

    public ArticuloAlimenticio(int codigo, String nombre, double precio, Categoria categoria, int diasParaVencimiento) {
        super(codigo, nombre, precio, categoria);
        this.diasParaVencimiento = diasParaVencimiento;
    }

    // TODO:
    // Crear getters y setters.

    public int getDiasParaVencimiento() {
        return diasParaVencimiento;
    }

    public void setDiasParaVencimiento(int diasParaVencimiento) {
        this.diasParaVencimiento = diasParaVencimiento;
    }

    @Override
    public String getTipoArticulo() {
        // TODO:
        return "Alimenticio";
    }

    @Override
    public double calcularPrecioFinal() {
        double precioBase = this.getPrecio();

        if (this.diasParaVencimiento < 5) {
            return precioBase * 0.80;
        } else {
            return precioBase;
        }
    }

    @Override
    public String toString() {
        return "Artículo Alimenticio -> ID: " + getCodigo() +
                " | Nombre: " + getNombre() +
                " | Precio Base: $" + getPrecio() +
                " | Tipo Artículo: " + getTipoArticulo() +
                " | Días para Vencimiento: " + diasParaVencimiento +
                " | Categoría: " + getCategoria().getNombre() +
                " | PRECIO FINAL: $" + calcularPrecioFinal();
    }
}
