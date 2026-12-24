import java.io.File;
import java.io.IOException;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.BufferedReader;

public class FileHandling{

public static void writeText(File file,String text)throws IOException{

FileWriter fw3=new FileWriter(file);
BufferedWriter bw3=new BufferedWriter(fw3);
bw3.write(text);
bw3.newLine();
bw3.close();
fw3.close();

}

public static void readText(File file)throws IOException{

FileReader fr3=new FileReader(file);
BufferedReader br3=new BufferedReader(fr3);
String line="";
while((line=br3.readLine())!=null){
System.out.println(line);
}

br3.close();
fr3.close();
}

public static void main(String[] args)throws IOException{

File f1=new File("data.bcs");
System.out.println(f1.exists());
System.out.println(f1.isFile());
System.out.println(f1.getAbsolutePath());
System.out.println(f1.getPath());

f1.createNewFile();

FileWriter fw=new FileWriter("data.bcs",true);
BufferedWriter bw=new BufferedWriter(fw);
bw.write("File Handling !!");
bw.newLine();
bw.write("admin"+"@"+"134678");
bw.newLine();
bw.close();
fw.close();

FileReader fr=new FileReader("data.bcs");
BufferedReader br=new BufferedReader(fr);
//System.out.println(br.readLine());

String line="";
while((line=br.readLine())!=null){
System.out.println(line);
}
br.close();
fr.close();

FileHandling.writeText(f1,"This is written through a write Text Method.");
FileHandling.readText(f1);
}
}