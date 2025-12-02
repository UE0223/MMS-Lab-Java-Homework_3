// 修正後的 Sample4_8.java (主程式)
public class java_3
{
	public static void main(String[] args)
    {
       Car car1 = new Car(1234, 20.5);
       car1.show();
       car1.mshow();
    }
}

// 抽象類別
interface Vehicle
{
    void show();
}

interface Material
{
    void mshow();
}

// 實作類別 Car
class Car implements Vehicle, Material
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
    public void mshow()
    {
        System.out.println("車子材質是鐵");
    }
    
}