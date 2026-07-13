package week_1;
// Product Interface
interface Document {
    void create();
}

// Concrete Products
class WordDocument implements Document {
    public void create() {
        System.out.println("Word Document Created");
    }
}

class PdfDocument implements Document {
    public void create() {
        System.out.println("PDF Document Created");
    }
}

class ExcelDocument implements Document {
    public void create() {
        System.out.println("Excel Document Created");
    }
}

// Creator
abstract class DocumentFactory {
    public abstract Document createDocument();
}

// Concrete Creators
class WordFactory extends DocumentFactory {
    public Document createDocument() {
        return new WordDocument();
    }
}

class PdfFactory extends DocumentFactory {
    public Document createDocument() {
        return new PdfDocument();
    }
}

class ExcelFactory extends DocumentFactory {
    public Document createDocument() {
        return new ExcelDocument();
    }
}

// Client
class FactoryMethodPatternExample {

    public static void main(String[] args) {

        DocumentFactory wordFactory = new WordFactory();
        Document word = wordFactory.createDocument();
        word.create();

        DocumentFactory pdfFactory = new PdfFactory();
        Document pdf = pdfFactory.createDocument();
        pdf.create();

        DocumentFactory excelFactory = new ExcelFactory();
        Document excel = excelFactory.createDocument();
        excel.create();
    }
}