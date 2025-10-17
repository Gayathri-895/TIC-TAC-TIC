/* import java.util.*;
public class Main{
  static int n=3;
  static int row=3,col=3;
  static char[][] board;
  static Scanner sc=new Scanner(System.in);
  public static void printGreedy(){
    System.out.print("       ");
    for(int i=0;i<n;i++){
      System.out.print(i+"     ");
    }
    System.out.println();
    for(int i=0;i<n;i++){
      System.out.print("   +");
      for(int j=0;j<n;j++){
        System.out.print("-----+");
      }
      System.out.println();
      System.out.print(i+"  |");
      for(int j=0;j<n;j++){
        System.out.print("  "+board[i][j]+"  |");
      }
      // System.out.print("+");
      System.out.println();
    }
    System.out.print("   +");
    for(int j=0;j<n;j++){
        System.out.print("-----+");
    }
    System.out.println();
  }
  public static boolean isValid(int r,int c){
    return r>=0 && r<row && c>=0 && c<col;
  }
  public static boolean isEmpty(int r,int c){
    return (board[r][c]!='O' && board[r][c]!='X');
  }
  public static boolean rowWise(int r,int c,char ch){
    for(int i=0;i<n;i++){
      if(board[r][i]!=ch){
        return false;
      }
    }
    return true;
  }
  public static boolean colWise(int r,int c,char ch){
    for(int i=0;i<n;i++){
      if(board[i][c]!=ch){
        return false;
      }
    }
    return true;
  }
  public static boolean daiWise(int r,int c,char ch){
    boolean flag=true;
    for(int i=0;i<n;i++){
      if(board[i][i]!=ch){
        flag=false;
      }
    }
    if(flag){
      return true;
    }
    for(int i=0;i<n;i++){
      if(board[i][col-1-i]!=ch){
        return false;
      }
    }
    return true;
  }
  public static boolean checkWin(int r,int c,char ch){
    return (rowWise(r, c, ch) || colWise(r, c, ch) || daiWise(r, c, ch));
  }
  public static void greetings(String pp1,String pp2){
    System.out.println("!! Congratulation "+pp1+" , You won the Match !!");
    System.out.println("\n"+pp2+" Best of luck next time !!\n\n");
    
    System.out.println("Do you want to play again[1(yes) / 0(No)] : ");
    int op=sc.nextInt();
    if(op==1){
      for(int i=0;i<n;i++){
       for(int j=0;j<n;j++) {
        board[i][j]=' ';
       }
      }
      Play();
    }
    return;
  }
  public static void Play(){
    //Scanner sc=new Scanner(System.in);
    System.out.print("Enter the Player 1 Nickname : ");
    String p1=sc.next();
    System.out.print("Enter the Player 1 Nickname : ");
    String p2=sc.next();
    System.out.println(p1+" , "+p2+" Play the game ");
    boolean flag=true;
    int m1=0;int m2=0;
    printGreedy();
    while(true){
      if(flag){
        System.out.print("\n"+p1+" Turn on play");
        System.out.print("\nEnter the position : ");
        int r=sc.nextInt(),c=sc.nextInt();
        while(!isValid(r,c)){
          System.out.println("oops!!!(You Entered the incorrect position)");
          System.out.print("\nEnter the correct position :  ");
          r=sc.nextInt();c=sc.nextInt();
        }
        while(!isEmpty(r,c)){
          System.out.println("oops(You Entered the Existed position!!!)");
          System.out.print("\nEnter the correct position :  ");
          r=sc.nextInt();c=sc.nextInt();
        }
        board[r][c]='X';
        printGreedy();
        System.out.println("\n");
        m1++;
        if(m1>=n){
          if(checkWin(r,c,'X')){
            greetings(p1,p2);
            break;
          }
        }
      }
      else{
        System.out.print("\n"+p2+" Turn on play");
        System.out.print("\nEnter the position : ");
        int r=sc.nextInt(),c=sc.nextInt();
        while(!isValid(r,c)){
          System.out.println("oops(You Entered the incorrect position!!)");
          System.out.print("\nEnter the correct position :  ");
          r=sc.nextInt();c=sc.nextInt();
        }
        while(!isEmpty(r,c)){
          System.out.println("oops(You Entered the Existed position!!!)");
          System.out.print("\nEnter the correct position :  ");
          r=sc.nextInt();c=sc.nextInt();
        }
        board[r][c]='O';
        printGreedy();
        System.out.println("\n");
        m2++;
        if(m2>=n){
          if(checkWin(r,c,'O')){
            greetings(p2,p1);
            break;
          }
        }
      }
      flag=!flag;
      // printGreedy();
      if(m1+m2==(n*n)){
        System.out.println(" !!! Both tie !!! ");
      }
    }
  }
  public static void main(String[] args){
    board=new char[row][col];
    for(int i=0;i<row;i++){
      for(int j=0;j<col;j++){
        board[i][j]=' ';
      }
    }
    Play();
  }
} */
public class Main {
    public static void main(String[] args) {
        Play play = new Play(3); // 3x3 board
        play.start();
    }
}
