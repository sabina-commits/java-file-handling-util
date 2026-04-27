import com.example.io.Util;

public class Main {
    public static void main(String[] args) {

        Util.createBaseFolder();
        Util.createFolder("test");
        Util.createNested("a/b/c");

        Util.printStructure();

        Util.deleteFolder("test");
    }
}
