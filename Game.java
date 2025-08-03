public class Game{
    private int r;
    private int i;


    Game(){
        this.r = (int)(Math.random() * 10) + 1;
        System .out.println("ランダムな整数が決まりました！");
    }

    public void set(int guess){
        this.i = guess;
    }

    public void guess(){
        if(r == i){
            System.out.println("大当たり、やるね！");
        } else {
            if(r > i){
              System.out.println("惜しい！" + this.i + "より大きい数字だよ！"); 
            } else {
                System.out.println("惜しい！" + this.i + "より小さい数字だよ！");  
            }
        }
        
    }
}
