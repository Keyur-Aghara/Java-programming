class Time {
    int hour;
    int minute;
    public Time(int hour,int minute)
    { 
      this.hour=hour;
      this.minute=minute;
}
   void addition(Time t)
   {
    this.hour+=t.minute;
    if(this.minute>=60)
    {
        this.hour++;
        this.minute-=60;
    }
   }
}
   public class p2{
    public static void main(String[] args)
    {
        Time t1= new Time(5,30);
        Time t2= new Time(6,10);
        t1.addition(t2);
        System.out.println(t1.hour + ":"+ t1.minute +":");
    }
   }