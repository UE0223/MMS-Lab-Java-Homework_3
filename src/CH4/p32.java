// 修正後的 Sample4_8.java (主程式)
public class java_3
{
	public static void main(String[] args)
    {
        Vehicle[] vc = new Vehicle[2];
        vc[0] = new Car(1234, 20.5);
        vc[1] = new Plane(232);

        for(int i=0; i<vc.length; i++)
        {
            if(vc[i] instanceof Car)
            {
                System.out.println("第" + (i+1) + "個物件是Car類別");
            }
            else
            {
                System.out.println("第" + (i+1) + "個物件不是Car類別");
            }
        }
    }
}

// 抽象類別
abstract class Vehicle
{
    protected int speed;
    public void setSpeed(int s)
    {
        speed = s;
        System.out.println("將速度設為" + speed + "了");
    }

    // 抽象方法
    abstract void show();
}

// 實作類別 Car
class Car extends Vehicle
{
    private int num;
    private double gas;

    // 唯一的建構式 (需要兩個參數)
    public Car(int n, double g)
    {
        num = n;
        gas = g;
        System.out.println("生產了車號為" + num + "汽油量為" + gas + "的車子");
    }

    // 實作抽象方法 show()
    public void show()
    {
        System.out.println("車號是" + num);
        System.out.println("汽油量是" + gas);
        System.out.println("速度是" + speed);
    }
}

// 實作類別 Plane
class Plane extends Vehicle
{
    private int flight;

    // 唯一的建構式 (需要一個參數)
    public Plane(int f)
    {
        flight = f;
        System.out.println("生產了班次為" + flight + "的飛機");
    }

    // 實作抽象方法 show()
    public void show()
    {
        System.out.println("飛機的班次是" + flight);
        System.out.println("速度是" + speed);
    }
}