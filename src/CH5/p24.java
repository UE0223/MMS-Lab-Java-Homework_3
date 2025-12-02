class java_3
{
	public static void main(String[] args)
	{
		try{
			int[] test = new int[5];
			System.out.println("將值指定給陣列的元素");
			test[10] = 80;
			System.out.println("將80指定給test[10]");
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("超過了陣列元素的數量。");
		}
		finally{
			System.out.println("最後一定會執行的處理。");
		}
		System.out.println("順利地結束了。");
	}
}