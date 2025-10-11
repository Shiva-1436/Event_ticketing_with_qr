//package service;
//
//import com.google.zxing.BarcodeFormat;
//import com.google.zxing.WriterException;
//import com.google.zxing.client.j2se.MatrixToImageWriter;
//import com.google.zxing.common.BitMatrix;
//import com.google.zxing.qrcode.QRCodeWriter;
//
//import java.io.IOException;
//import java.nio.file.FileSystems;
//import java.nio.file.Path;
//
//public class QRCodeGenerator {
//    public static void generateQRCode(String data, String filePath) {
//        int width = 300;
//        int height = 300;
//        QRCodeWriter qrCodeWriter = new QRCodeWriter();
//        try {
//            BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, width, height);
//            Path path = FileSystems.getDefault().getPath(filePath);
//            MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);
//            System.out.println("✅ QR Code generated: " + filePath);
//        } catch (WriterException | IOException e) {
//            e.printStackTrace();
//        }
//    }
//}
//








package service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;

public class QRCodeGenerator {

    public static void generateQRCode(String data, String fileName) {
        int width = 300;
        int height = 300;

        try {
            // Ensure output folder exists
            File outputDir = new File("output");
            if (!outputDir.exists()) {
                outputDir.mkdirs();
            }

            // Full path to save QR code
            String filePath = "output/" + fileName + ".png";

            // Generate QR code
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, width, height);
            Path path = FileSystems.getDefault().getPath(filePath);
            MatrixToImageWriter.writeToPath(bitMatrix, "PNG", path);

            // Print success message with absolute path
            System.out.println("✅ QR Code generated at: " + new File(filePath).getAbsolutePath());

        } catch (WriterException | IOException e) {
            System.err.println("❌ Error generating QR code: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

