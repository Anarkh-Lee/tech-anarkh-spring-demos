package tech.anarkh.springboot.file.word.poitl.service;

import java.io.IOException;

import com.deepoove.poi.XWPFTemplate;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

/**
 * @author anarkh
 */
public interface IUserService {

    XWPFTemplate generateWordXWPFTemplate() throws IOException;

    XWPFTemplate generateWordXWPFTemplateMD() throws IOException;
}
