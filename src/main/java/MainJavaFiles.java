import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class MainJavaFiles {
    public static void main(String[] args) {
        String home = System.getProperty("user.home");
        String folderPath = home + File.separator + "myFiles";
        File fld = new File(folderPath);
        fld.mkdirs();
        String filePath = folderPath + File.separator + "myFile.txt";
        File fl = new File(filePath);

        try {
            if(!fl.exists())
            fl.createNewFile();
            FileWriter fw = new FileWriter(fl);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("Hello file !");
            bw.newLine();
            bw.write(" How are you");

            bw.close();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }



        System.out.println("end");
    }
}
