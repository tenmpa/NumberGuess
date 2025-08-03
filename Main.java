import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("数字あてゲームを始めよう");
        System.out.println("YES(1)" + " " + "NO(2)");
        int start = scanner.nextInt();
        
        if(start == 1 ){
            Game game = new Game();
            System.out.println("これだと思う数字を入力してね；");
            int guess = scanner.nextInt();
            game.set(guess);
            game.guess();
        } else {
            System.out.println("また遊びに来てね！");
        } 
       scanner.close(); 
    }
}