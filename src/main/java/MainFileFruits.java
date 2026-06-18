import java.io.*;
import java.util.TreeSet;

public class MainFileFruits {
    public static void main(String[] args) {
        TreeSet<String> fruits = new TreeSet<>();
        populateSet(fruits);
        System.out.println(fruits);

        writeListToFile(fruits,"fruits", "fruits.txt");
    }

    private static void populateSet(TreeSet<String> fruits) {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        while (true ) {
            try {
                System.out.print("enter any fruit >>> ");
                String answer = br.readLine();
                fruits.add(answer);

                System.out.print("another fruit (y/n)? >>> ");
                answer = br.readLine();
                if (answer.equalsIgnoreCase("n")){
                    br.close();
                    break;
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }
    private static void writeListToFile(TreeSet<String> set,String folderName, String fileName) {
        String home = System.getProperty("user.home");
        String folderPath = home + File.separator + folderName;
        String filePath = folderPath + File.separator + fileName;

        File fld = new File(folderPath);
        if (!fld.exists())
            fld.mkdirs();

        File fl = new File(filePath);
        if (!fl.exists()) {
            try {
                fl.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            FileWriter fw = new FileWriter(fl, true);
            BufferedWriter bw = new BufferedWriter(fw);

            for (String item: set){
                bw.write(item);
                bw.newLine();
            }
            bw.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
