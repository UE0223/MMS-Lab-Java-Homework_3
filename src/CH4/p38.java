// 修正後的 Sample4_8.java (主程式)
public class java_3
{
	public static void main(String[] args)
    {
        Vehicle[] ivc = new Vehicle[2];

        ivc[0] = new Car(1234,20.5);
        ivc[1] = new Plane(232);

        for(int i=0; i<ivc.length; i++)
        {
            ivc[i].show();
        }
    }
}

// 抽象類別
interface Vehicle
{
    
	int weight = 1000;
    // 抽象方法
    void show();
}

// 實作類別 Car
class Car implements Vehicle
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
    }
}

// 實作類別 Plane
class Plane implements Vehicle
{
    private int flight;

    // 唯一的建構式 (需要一個參數)
    public Plane(int f)
    {
        flight = f;
        System.out.println("生產了班次為" + flight + "班次的飛機");
    }

    // 實作抽象方法 show()
    public void show()
    {
        System.out.println("飛機的班次是" + flight);
    }
}