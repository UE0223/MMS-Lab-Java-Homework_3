class CarException extends Exception
{

}

class Car
{
	private int num;
	private double gas;
	public Car(int n, double g) throws CarException
	{
		if(g<0){
			CarException e = new CarException();
			throw e;
		}
		num=n;
		gas=g;
		System.out.println("將車號設為"+num+"汽油量設為"+gas);
	}
}