package studio.lingye.story;

import com.aspose.pdf.Document;
import com.aspose.pdf.FolderFontSource;
import com.aspose.pdf.PptxSaveOptions;
import com.aspose.pdf.SaveFormat;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.FileOutputStream;
import java.util.ArrayList;

//@SpringBootTest
class StoryApplicationTests {

	@Test
	void contextLoads() {
	}

	public static void main(String[] args) {
		String pdfPath = "/Users/chailinxiao/Downloads/原发性骨质疏松症诊疗指南2.pdf";
		long old = System.currentTimeMillis();
		try {
			//新建一个word文档
			String wordPath = pdfPath.substring(0, pdfPath.lastIndexOf(".")) + ".pptx";
			FileOutputStream os = new FileOutputStream(wordPath);
			//doc是将要被转化的word文档
			Document doc = new Document(pdfPath);
			//全面支持DOC, DOCX, OOXML, RTF HTML, OpenDocument, PDF, EPUB, XPS, SWF 相互转换


			PptxSaveOptions pptxOptions = new PptxSaveOptions();
			pptxOptions.setSlidesAsImages(true);



			doc.save(os, pptxOptions);
			os.close();
			//转化用时
			long now = System.currentTimeMillis();
			System.out.println("Pdf 转 PPT 共耗时：" + ((now - old) / 1000.0) + "秒");
		} catch (Exception e) {
			System.out.println("Pdf 转 PPT 失败...");
			e.printStackTrace();
		}
	}

}
