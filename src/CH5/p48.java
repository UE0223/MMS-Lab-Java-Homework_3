class java_3
{
	public static void main(String[] args)
	{
		Car car1 = new Car("car1");
		car1.start();

		try{
			car1.join();
		}
		catch(InterruptedException e){
			System.out.println("發生例外了");
		}

		System.out.println("car1的處理已經結束了");
	}
}

class Car extends Thread
{
	private String name;

	public Car(String nm)
	{
		name = nm;
	}

	public void run()
	{
		for(int i=0; i<5; i++){
			try{
				sleep(1000);
				System.out.println("正在進行"+name+"的處理工作");
			}
			catch(InterruptedException e){
				System.out.println("發生例外了");
			}
		}
	}
}