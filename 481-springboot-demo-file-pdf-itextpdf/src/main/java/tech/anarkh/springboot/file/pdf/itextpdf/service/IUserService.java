package tech.anarkh.springboot.file.pdf.itextpdf.service;

import com.itextpdf.text.Document;

import java.io.OutputStream;

/**
 * @author anarkh
 */
public interface IUserService {

    Document generateItextPdfDocument(OutputStream os) throws Exception;
}
