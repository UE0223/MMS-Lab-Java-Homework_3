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
			System.out.println("發生了例外，種類為："+e);
		}
		System.out.println("順利地結束了。");
	}
}