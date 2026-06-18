import java.io.*;

public class MainReadJavaFile {
    public static void main(String[] args) {
        String home = System.getProperty("user.home");
        String folderPath = home + File.separator + "myFiles";
        //File fd = new File(folderPath);
        String filePath = folderPath + File.separator + "myFile.txt";
        File fl = new File(filePath);

        if(!fl.exists()) {
            System.out.println("file doesn't exist");
            return;
        }

        try {
            FileReader fr = new FileReader(fl);
            BufferedReader br = new BufferedReader(fr);

            while (true) {
                String line = br.readLine();
                if (line==null) break;
                System.out.println(line);
//                line = br.readLine();
//                System.out.println(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("The end");

    }
}
