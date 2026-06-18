import java.io.*;
import java.util.ArrayList;

public class MainInputOutputFiles {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        ArrayList<String> listFromFile = new ArrayList<>();

       fillList(list);

       System.out.println(list);
       writeListToFile(list);

       readLinesFromFile(listFromFile, "names", "name.txt");
       readLinesFromFile(listFromFile, "fruits", "fruits.txt");

       readLinesFromFile(listFromFile, "fruit", "fruits.txt");
       readLinesFromFile(listFromFile, "fruits", "    ");
       readLinesFromFile(listFromFile, "", "fruits.txt");
       readLinesFromFile(listFromFile, "names", "fruits111111.txt");
       readLinesFromFile(listFromFile, null, "fruits111111.txt");
       readLinesFromFile(listFromFile, "names", null);

       System.out.println(listFromFile);

    }

    private static void readLinesFromFile(ArrayList<String> list, String folderName, String fileName) {
        if (fileName==null||fileName.isBlank()
            || folderName==null||folderName.isBlank()) {
            System.out.println("Incorrect file or folder name");
            return;
        }
        String folderPath = System.getProperty("user.home") + File.separator + folderName;
        String filePath = folderPath + File.separator + fileName;
        File fld = new File(folderPath);

        if (!fld.exists()){
            System.out.println("folder <<<" + folderName + ">>> doesn't exist" );
            return;
        }

        File fl = new File(filePath);
        if(!fl.exists()){
            System.out.println("file <<<" + fileName + ">>> doesn't exist");
            return;
        }

        try {
            FileReader fr = new FileReader(fl);
            BufferedReader br = new BufferedReader(fr);
            while (true){
                String line = br.readLine();
                if(line==null){
                    br.close();
                    break;
                }
                list.add(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void writeListToFile(ArrayList<String> list) {
        String home = System.getProperty("user.home");
        String folderPath = home + File.separator + "names";

        File fld = new File(folderPath);
        if (!fld.exists())
            fld.mkdirs();

        String filePath = folderPath + File.separator + "name.txt";
        File fl = new File(filePath);

        try {
            if (!fl.exists())
                fl.createNewFile();
            FileWriter fw = new FileWriter(fl);
            BufferedWriter bw = new BufferedWriter(fw);
            for (String name: list){
                bw.write(name);
                bw.newLine();
            }
            bw.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void fillList(ArrayList<String> list) {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        while (true){
            try {
                System.out.print("enter any text >>> ");
                String  answer = br.readLine();
                if (!answer.isBlank())
                 list.add(answer);
                System.out.print("Do you want to continue (y/n) ?");
                answer = br.readLine();
                if (answer.equalsIgnoreCase("n")) {
                    br.close();
                    break;
                }
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}

/*
Homework
#1
1.create folder -> "friuts" in user.home
2. in folder "fruits" reate file "myFavoriteFtuits.txt"
3. Ask user to enter any fruts anf add them to TreeSet<String>;
4. Write all fruits from TreeSet to file

#2

private static void readNamesFromFile(ArrayList<String> list) {

    }

 */