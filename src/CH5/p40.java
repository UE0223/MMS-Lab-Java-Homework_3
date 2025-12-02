import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

class java_3
{
	public static void main(String[] args) throws IOException
	{
		if(args.length != 1){
			System.out.println("請指定正確的檔案名稱。");
			System.exit(-1);
		}

		FileReader fr = new FileReader(args[0]);
		BufferedReader br = new BufferedReader(fr);

		String str;

		while((str = br.readLine()) != null){
			System.out.println(str);
		}

		br.close();
	}
}