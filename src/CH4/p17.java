
public class java_3
{
	public static void main(String[] args)
    {
        Car[] cars = new Car[2];

        // 建立父類別的物件
        cars[0] = new Car();
        cars[0].setCar(1234, 20.5);

        // 建立子類別的物件
        cars[1] = new RacingCar();
        cars[1].setCar(4567, 30.5);

        // 兩者皆能用父類別的陣列操作
        for(int i=0; i<cars.length; i++)
        {
            cars[i].show();
        }
    }
}

class Car
{
    // P9 範例：使用 protected 成員
    protected int num;
    protected double gas;

    // P4 範例：預設建構式
    public Car()
    {
        System.out.println("生產了車子");
    }

    // P6 範例：帶參數建構式
    public Car(int n, double g)
    {
        num = n;
        gas = g;
        System.out.println("生產了車號為" + num + ",汽油量為" + gas + "的車子");
    }

    // P4 範例：設定車號與汽油量的方法
    public void setCar(int n, double g)
    {
        num = n;
        gas = g;
        System.out.println("將車號設為" + num + ",汽油量設為" + gas);
    }

    // P17 範例：父類別的 show() 方法
    public void show()
    {
        System.out.println("車號是" + num + ",汽油量是" + gas);
    }
}

class RacingCar extends Car
{
    private int course;

    // P4 範例：預設建構式
    public RacingCar()
    {
        // 隱含呼叫 super()
        System.out.println("生產了賽車");
    }

    // P6 範例：帶參數建構式，呼叫父類別建構式
    public RacingCar(int n, double g, int c)
    {
        super(n, g); // 呼叫父類別的建構式
        course = c;
        System.out.println("生產了賽車編號為" + course + "的賽車");
    }

    // P4 範例：設定賽道編號的方法
    public void setCourse(int c)
    {
        course = c;
        System.out.println("將賽車編號設為" + course);
    }

    // P9 範例：展示新資訊的方法 (存取 protected 的父類別成員)
    public void newShow()
    {
        System.out.println("賽車的車號是" + num);
        System.out.println("汽油量是" + gas);
        System.out.println("賽車編號是" + course);
    }

    // P17 範例：覆寫 (Overriding) 父類別的 show() 方法
    @Override
    public void show()
    {
        // 呼叫父類別的方法 (非必要，但有助於維護)
        // super.show(); 

        System.out.println("賽車的車號是" + num + ",汽油量是" + gas);
        System.out.println("賽車編號是" + course);
    }
}