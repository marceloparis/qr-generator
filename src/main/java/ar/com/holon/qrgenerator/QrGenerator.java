package ar.com.holon.qrgenerator;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class QrGenerator {

    // Método para generar el código QR
    public static void generateQrCode(String data, String path, int size) 
            throws WriterException, IOException {

        // Opciones de codificación, importante para caracteres especiales (UTF-8)
        Map<EncodeHintType, Object> hints = new HashMap<>();
        hints.put(EncodeHintType.CHARACTER_SET, "UTF-8");
        
        // El contenido que irá codificado en el QR
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(
                data, 
                BarcodeFormat.QR_CODE, 
                size, 
                size, 
                hints
        );

        // Escritura de la matriz de bits a un archivo PNG
        Path filePath = FileSystems.getDefault().getPath(path);
        MatrixToImageWriter.writeToPath(bitMatrix, "PNG", filePath);
    }

    public static void main(String[] args) {
        
        // 1. El enlace que quieres codificar
        //String url = "https://youtu.be/qvm8O9OEu4A";
        
        //String url = "https://drive.google.com/file/d/1gLWcXB4cmMrFoLoJRoUqBahJ3uCbYIDx";
        
//        String url = "https://drive.google.com/file/d/17yxyARY9-UrnGilaEQmvPjSQazcrE8lh";
//        String url = "https://www.youtube.com/watch?v=iZ3g7IHIr-A";
//        String url = "https://www.youtube.com/watch?v=Kb78bmVmkz0";

        //String url = "https://drive.google.com/file/d/1G0lQHW3YLlf_P6HHANnnLCgYlL28EDPj";
        
        String url = "https://docs.google.com/forms/d/e/1FAIpQLSduWKIatwX3Sk4O1ceQNBky5Cl0dMGDt42azycrwSa2_agXJg/viewform?usp=header";
        
        // 2. La ruta y nombre del archivo de salida
        // El QR se guardará en la carpeta raíz de tu proyecto
        //String filePath = "./output/QR_YouTube_Video.png"; 
        
        //String filePath = "./output/tinajores.png";
      //  String filePath = "./output/tinajores_mp4_drive.png";
//        String filePath = "./output/Virgen de las manos juntas.png";
        
        String filePath = "./output/form.png";
        // 3. El tamaño del código QR (en píxeles)
        int size = 300; 

        try {
            generateQrCode(url, filePath, size);
            System.out.println("✅ Código QR generado exitosamente en: " + filePath);
        } catch (WriterException e) {
            System.err.println("❌ Error al escribir el código QR: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("❌ Error de I/O al guardar el archivo: " + e.getMessage());
        }
    }
}