// 假設為 Sample4_7.java (主程式)
public class java_3
{
    public static void main(String[] args)
    {
        Car car1 = new Car();
        RacingCar rccar1 = new RacingCar();

        Class cl1 = car1.getClass();
        Class cl2 = rccar1.getClass();

        System.out.println("第一個物件為" + cl1);
        System.out.println("第二個物件為" + cl2);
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