//package defaultpackage;
//
//public class LaunchGame {
//	public static void main(String[] args) {
//		TicTacToe t = new TicTacToe();
//		
//		HumanPlayer p1 = new HumanPlayer("prabhu", 'X');
////		HumanPlayer p2 = new HumanPlayer("sunil", 'O');
//		AIPlayer p2 = new AIPlayer("shivu", 'O');
//		
//		Player cp;
//		 cp = p1;
//		 
//		 while(true)
//		 {
//			 System.out.println(cp.name + " turun");
//			 cp.makeMove();
//			 TicTacToe.dispBoard();
//			 
//			 if(TicTacToe.checkColWin() || TicTacToe.checkRowWin() 
//					 ||TicTacToe.checkDiagWin())
//			 {
//				 System.out.println(cp.name + " has won");
//				 break;
//			 }
//			 else
//			 {
//				 if(cp == p1)
//				 {
//					 cp = p2;
//				 }
//				 else
//				 {
//					 cp = p1;
//				 }
//			 }
//		 }
//		 
//	}
//
//}


package defaultpackage;

public class LaunchGame {
    public static void main(String[] args) {

        TicTacToe t = new TicTacToe();

        Player p1 = new HumanPlayer("prabhu", 'X');
        Player p2 = new AIPlayer("shivu", 'O');

        Player cp = p1;

        while (true) {
            System.out.println(cp.name + " turn");
            cp.makeMove();
            TicTacToe.dispBoard();

            if (TicTacToe.checkColWin() ||
                TicTacToe.checkRowWin() ||
                TicTacToe.checkDiagWin()) {

                System.out.println(cp.name + " has won 🎉");
                break;
            }

            if(TicTacToe.checkDraw()) {
            	System.out.println("Game is draw 🤝");
            }
            
            cp = (cp == p1) ? p2 : p1;
        }
    }
}
