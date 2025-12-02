import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

class java_3
{
	public static void main(String[] args) throws IOException
	{
		FileWriter fw = new FileWriter("test1.txt");
		PrintWriter pw = new PrintWriter(fw);

		pw.println("Hello!");
		pw.println("GoodBye!");

		pw.close();

		System.out.println("資料已經寫入檔案了");
	}
}