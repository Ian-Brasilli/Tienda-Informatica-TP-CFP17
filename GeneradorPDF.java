package servicio;

/**
 * @author IAN-B
 * @version ZX
 * Archivo que genera el ticket PDF tras registrar una venta
 */

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import modelo.Cliente;
import modelo.DetalleVenta;
import modelo.Producto;


public class GeneradorPDF {

    private static String dinero(double valor) {
        DecimalFormatSymbols simbolos = new DecimalFormatSymbols(new Locale("es", "AR"));
        simbolos.setDecimalSeparator(',');
        simbolos.setGroupingSeparator('.');
        return "$ " + new DecimalFormat("#,##0.00", simbolos).format(valor);
    }

    public static File generar(int ventaId, Cliente cliente,
            ArrayList<DetalleVenta> detalles, ArrayList<Producto> productos)
            throws Exception {
        File carpeta = new File("comprobantes");
        if (!carpeta.exists() && !carpeta.mkdirs()) {
            throw new Exception("No se pudo crear la carpeta de comprobantes.");
        }
        File archivo = new File(carpeta, "Venta_" + ventaId + ".pdf");

        Document documento = new Document(PageSize.A4, 42, 42, 45, 45);
        PdfWriter.getInstance(documento, new FileOutputStream(archivo));
        documento.open();

        Font titulo = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD, new BaseColor(35, 55, 80));
        Font subtitulo = new Font(Font.FontFamily.HELVETICA, 11, Font.BOLD, BaseColor.DARK_GRAY);
        Font normal = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.BLACK);
        Font encabezado = new Font(Font.FontFamily.HELVETICA, 9, Font.BOLD, BaseColor.WHITE);

        Paragraph nombreTienda = new Paragraph("TIENDA INFORMATICA", titulo);
        nombreTienda.setAlignment(Element.ALIGN_CENTER);
        documento.add(nombreTienda);
        Paragraph comprobante = new Paragraph("COMPROBANTE DE VENTA", subtitulo);
        comprobante.setAlignment(Element.ALIGN_CENTER);
        documento.add(comprobante);
        documento.add(new Paragraph(" "));

        String fecha = new SimpleDateFormat("dd/MM/yyyy HH:mm", new Locale("es", "AR")).format(new Date());
        PdfPTable datos = new PdfPTable(2);
        datos.setWidthPercentage(100);
        datos.setWidths(new float[]{1, 1});
        datos.addCell(celda("Venta N°: " + ventaId, normal, BaseColor.WHITE));
        datos.addCell(celda("Fecha: " + fecha, normal, BaseColor.WHITE));
        datos.addCell(celda("Cliente: " + cliente.getNombre() + " " + cliente.getApellido(), normal, BaseColor.WHITE));
        datos.addCell(celda("Documento: " + cliente.getDocumento(), normal, BaseColor.WHITE));
        documento.add(datos);
        documento.add(new Paragraph(" "));

        PdfPTable tabla = new PdfPTable(new float[]{4, 1, 1.5f, 1.5f});
        tabla.setWidthPercentage(100);
        tabla.setHeaderRows(1);
        String[] titulos = {"Producto", "Cant.", "Precio unitario", "Subtotal"};
        for (String t : titulos) tabla.addCell(celda(t, encabezado, new BaseColor(35, 55, 80)));

        double total = 0;
        for (DetalleVenta detalle : detalles) {
            String nombreProducto = "Producto ID " + detalle.getProductoId();
            for (Producto producto : productos) {
                if (producto.getId() == detalle.getProductoId()) {
                    nombreProducto = producto.getNombre();
                    break;
                }
            }
            tabla.addCell(celda(nombreProducto, normal, BaseColor.WHITE));
            tabla.addCell(celda(String.valueOf(detalle.getCantidad()), normal, BaseColor.WHITE));
            tabla.addCell(celda(dinero(detalle.getPrecioUnitario()), normal, BaseColor.WHITE));
            tabla.addCell(celda(dinero(detalle.getSubtotal()), normal, BaseColor.WHITE));
            total += detalle.getSubtotal();
        }
        documento.add(tabla);
        documento.add(new Paragraph(" "));
        Paragraph totalTexto = new Paragraph("TOTAL: " + dinero(total),
                new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD, new BaseColor(35, 55, 80)));
        totalTexto.setAlignment(Element.ALIGN_RIGHT);
        documento.add(totalTexto);
        documento.add(new Paragraph(" "));
        Paragraph gracias = new Paragraph("¡Gracias por su compra!", subtitulo);
        gracias.setAlignment(Element.ALIGN_CENTER);
        documento.add(gracias);
        documento.close();
        return archivo;
    }

    private static com.itextpdf.text.pdf.PdfPCell celda(String texto, Font fuente, BaseColor fondo) {
        com.itextpdf.text.pdf.PdfPCell celda = new com.itextpdf.text.pdf.PdfPCell(new Phrase(texto, fuente));
        celda.setPadding(7);
        celda.setBackgroundColor(fondo);
        return celda;
    }
}
