class java_3
{
	public static void main(String[] args)
	{
		Car car1 = new Car("car1");
		Car car2 = new Car("car2");
		Thread th1 = new Thread(car1);
		Thread th2 = new Thread(car2);
		th1.start();
		th2.start();
	}
}

class Car implements Runnable
{
	private String name;

	public Car(String nm)
	{
		name = nm;
	}

	public void run()
	{
		for(int i=0; i<5; i++){
			System.out.println("正在進行"+name+"的處理工作");
		}
	}
}