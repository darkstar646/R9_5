
/*public class TicTacToe extends MyFrame2 {
	int[][] coord = {
			{ 0, 0 }, { 1, 0 }, { 2, 0 },
			{ 0, 1 }, { 1, 1 }, { 2, 1 },
			{ 0, 2 }, { 1, 2 }, { 2, 2 },
	};

	//int[][] moves = { { 0, 0 }, { 2, 1 }, { 2, 2 } };
	int[][] moves = { { 0, 0 }, { 2, 1 }, { 2, 1 }, {1, 1}};

	
	int[][] mem = new int[3][3];
   

	public void run() {
		setSize(400,600);
		
		setColor(110, 110, 110);
		fillRect(50, 50, 150, 150);
		setColor(167, 183, 22);
		fillRect(100, 50, 50, 50);
		fillRect(50, 100, 50, 50);
		fillRect(150, 100, 50, 50);
		fillRect(100, 150, 50, 50);

		

		for (int i = 0; i < coord.length; i++) {
			int x = coord[i][0];
		    int y = coord[i][1];
		    
		  
		   if (x == moves[0][0] && y == moves[0][1]) {
			   if(mem[0][0]!=0) {
				   setColor(255,0,0);
				   drawString("Illegal Move!",50 , 250, 30);
				   break;
			   }else {
				   setColor(0, 0, 0);
		           fillOval(50 + x * 50, 50 + y * 50, 50, 50);
		           mem[0][0] = 1;
			   }
	           
	            
	        }else if (x == moves[1][0] && y == moves[1][1]) {
	        	if(mem[2][1]!=0) {
					   setColor(255,0,0);
					   drawString("Illegal Move!",50 , 250, 30);
					   break;
				  }else {
					  setColor(225, 225, 225);
			          fillOval(50 + x * 50, 50 + y * 50, 50, 50);
			          mem[2][1] = 2;
				  }
	            
	        }else if (x == moves[2][0] && y == moves[2][1]) {
	        	if(mem[2][2]!=0) {
					   setColor(255,0,0);
					   drawString("Illegal Move!",50 , 250, 30);
					   break;
				 }else {
					 setColor(0, 0, 0);
			         fillOval(50 + x * 50, 50 + y * 50, 50, 50);
			         mem[2][2] = 1;
				 }
	        }
			sleep(0.3);
		   
		   
		    
		    
			
		    //System.out.print(mem[y][x] + " ");

		}
	}

	static void stop(int[][] mem, int x, int y, int i) {
		if(mem[y][x]!=0) {
			   setColor(255,0,0);
			   drawString("Illegal Move!",50 , 250+20*i, 30);
			   break;
		   }
	}
	
	public static void main(String[] args) {
		MyFrame2 f = new TicTacToe();
	}
}*/

//完成品_1
/*public class TicTacToe extends MyFrame2 {
	int[][] coord = {
			{ 0, 0 }, { 1, 0 }, { 2, 0 },
			{ 0, 1 }, { 1, 1 }, { 2, 1 },
			{ 0, 2 }, { 1, 2 }, { 2, 2 },
	};

	//int[][] moves = { { 0, 0 }, { 2, 1 }, { 2, 2 } };
	//int[][] moves = { { 0, 0 }, { 2, 1 }, { 2, 1 }, {1, 1}};
	//Black Wins!
	int[][] moves = { { 0, 0 }, { 2, 1 }, { 1, 1 }, {2, 2}, {2, 0}, {1, 0}, {0, 2}};
	//White Wins!
	//int[][] moves = { { 0, 0 }, { 2, 1 }, { 1, 1 }, {2, 2}, {0, 2}, {2, 0}};

	
	//int[][] mem = new int[3][3];
	int[][] mem = {
			{0, 0, 0},
			{0, 0, 0},
			{0, 0, 0}
	};

	public void run() {
		setSize(400,400);
		
		setColor(110, 110, 110);
		fillRect(50, 50, 150, 150);
		setColor(167, 183, 22);
		fillRect(100, 50, 50, 50);
		fillRect(50, 100, 50, 50);
		fillRect(150, 100, 50, 50);
		fillRect(100, 150, 50, 50);

		

		for (int i = 0; i <moves.length; i++) {
			int x = moves[i][0];
		    int y = moves[i][1];
		    
		    int r,g,b,color;
		    
		    if(i%2==0) {
		    	r=0;
		    	g=0;
		    	b=0;
		    	color=1;
		    }else {
		    	r=255;
		    	g=255;
		    	b=255;
		    	color=2;
		    }
		  
		   if (x == coord[0][0] && y == coord[0][1]) {			//0
			   if(mem[0][0]!=0) {
				   setColor(255,0,0);
				   drawString("Illegal Move!",50 , 250, 30);
				   break;
			   }else {
				   setColor(r, g, b);
		           fillOval(50 + x * 50, 50 + y * 50, 50, 50);
		           mem[0][0] = color;
			   } 
	        }else if (x == coord[1][0] && y == coord[1][1]) {		//1
	        	if(mem[0][1]!=0) {
					   setColor(255,0,0);
					   drawString("Illegal Move!",50 , 250, 30);
					   break;
				  }else {
					  setColor(r, g, b);
			          fillOval(50 + x * 50, 50 + y * 50, 50, 50);
			          mem[0][1] = color;
				  } 
	        }else if (x == coord[2][0] && y == coord[2][1]) {		//2
	        	if(mem[0][2]!=0) {
					   setColor(255,0,0);
					   drawString("Illegal Move!",50 , 250, 30);
					   break;
				 }else {
					 setColor(r, g, b);
			         fillOval(50 + x * 50, 50 + y * 50, 50, 50);
			         mem[0][2] = color;
				 }
	        }else if (x == coord[3][0] && y == coord[3][1]) {		//3
	        	if(mem[1][0]!=0) {
					   setColor(255,0,0);
					   drawString("Illegal Move!",50 , 250, 30);
					   break;
				  }else {
					  setColor(r, g, b);
			          fillOval(50 + x * 50, 50 + y * 50, 50, 50);
			          mem[1][0] = color;
				  }  
	        }else if (x == coord[4][0] && y == coord[4][1]) {		//4
	        	if(mem[1][1]!=0) {
					   setColor(255,0,0);
					   drawString("Illegal Move!",50 , 250, 30);
					   break;
				 }else {
					 setColor(r, g, b);
			         fillOval(50 + x * 50, 50 + y * 50, 50, 50);
			         mem[1][1] = color;
				 }
	        }else if (x == coord[5][0] && y == coord[5][1]) {		//5
	        	if(mem[1][2]!=0) {
					   setColor(255,0,0);
					   drawString("Illegal Move!",50 , 250, 30);
					   break;
				  }else {
					  setColor(r, g, b);
			          fillOval(50 + x * 50, 50 + y * 50, 50, 50);
			          mem[1][2] = color;
				  }
	        }else if (x == coord[6][0] && y == coord[7][1]) {		//6
	        	if(mem[2][0]!=0) {
					   setColor(255,0,0);
					   drawString("Illegal Move!",50 , 250, 30);
					   break;
				 }else {
					 setColor(r, g, b);
			         fillOval(50 + x * 50, 50 + y * 50, 50, 50);
			         mem[2][0] = color;
				 }
	        }else if (x == coord[7][0] && y == coord[7][1]) {		//7
	        	if(mem[2][1]!=0) {
					   setColor(255,0,0);
					   drawString("Illegal Move!",50 , 250, 30);
					   break;
				  }else {
					  setColor(r, g, b);
			          fillOval(50 + x * 50, 50 + y * 50, 50, 50);
			          mem[2][1] = color;
				  }  
	        }else if (x == coord[8][0] && y == coord[8][1]) {		//8
	        	if(mem[2][2]!=0) {
					   setColor(255,0,0);
					   drawString("Illegal Move!",50 , 250, 30);
					   break;
				 }else {
					 setColor(r, g, b);
			         fillOval(50 + x * 50, 50 + y * 50, 50, 50);
			         mem[2][2] = color;
				 }
	        }
		   sleep(1);
		   
			
		   setColor(255,0,0);
		   if(mem[0][0]==color && mem[1][0]==color && mem[2][0]==color) {
			   if(color==1) {
				   drawString("Black Wins!",50 , 250, 30);
			   }else if(color==2) {
				   drawString("White Wins!",50 , 250, 30);
			   }
			   break;
		   }else if(mem[0][1]==color && mem[1][1]==color && mem[2][1]==color) {
			   if(color==1) {
				   drawString("Black Wins!",50 , 250, 30);
			   }else if(color==2) {
				   drawString("White Wins!",50 , 250, 30);
			   }
			   break;
		   }else if(mem[0][2]==color && mem[1][2]==color && mem[2][2]==color) {
			   if(color==1) {
				   drawString("Black Wins!",50 , 250, 30);
			   }else if(color==2) {
				   drawString("White Wins!",50 , 250, 30);
			   }
			   break;
		   }else if(mem[0][0]==color && mem[0][1]==color && mem[0][2]==color) {
			   if(color==1) {
				   drawString("Black Wins!",50 , 250, 30);
			   }else if(color==2) {
				   drawString("White Wins!",50 , 250, 30);
			   }
			   break;
		   }else if(mem[1][0]==color && mem[1][1]==color && mem[1][2]==color) {
			   if(color==1) {
				   drawString("Black Wins!",50 , 250, 30);
			   }else if(color==2) {
				   drawString("White Wins!",50 , 250, 30);
			   }
			   break;
		   }else if(mem[2][0]==color && mem[2][1]==color && mem[2][2]==color) {
			   if(color==1) {
				   drawString("Black Wins!",50 , 250, 30);
			   }else if(color==2) {
				   drawString("White Wins!",50 , 250, 30);
			   }
			   break;
		   }else if(mem[0][0]==color && mem[1][1]==color && mem[2][2]==color) {
			   if(color==1) {
				   drawString("Black Wins!",50 , 250, 30);
			   }else if(color==2) {
				   drawString("White Wins!",50 , 250, 30);
			   }
			   break;
		   }else if(mem[2][0]==color && mem[1][1]==color && mem[0][2]==color) {
			   if(color==1) {
				   drawString("Black Wins!",50 , 250, 30);
			   }else if(color==2) {
				   drawString("White Wins!",50 , 250, 30);
			   }
			   break;
		   }
		   
		}
		
		//コマの配置の確認
		System.out.println("mem is");
        for(int i = 0; i<mem.length; i++) {
            for(int j=0; j< mem[i].length; j++) {
                System.out.print(mem[i][j] + " "); // 改行なし
            }
            System.out.println(); // 改行だけ行う
        }
	}
	
	public static void main(String[] args) {
		MyFrame2 f = new TicTacToe();
	}
}
*/

//改善版
public class TicTacToe extends MyFrame2 {
	/*int[][] coord = {
			{ 0, 0 }, { 1, 0 }, { 2, 0 },
			{ 0, 1 }, { 1, 1 }, { 2, 1 },
			{ 0, 2 }, { 1, 2 }, { 2, 2 },
	};*/

	//int[][] moves = { { 0, 0 }, { 2, 1 }, { 2, 2 } };
	//int[][] moves = { { 0, 0 }, { 2, 1 }, { 2, 1 }, {1, 1}};
	//Black Wins!
	int[][] moves = { { 0, 0 }, { 2, 1 }, { 1, 1 }, {2, 2}, {2, 0}, {1, 0}, {0, 2}};
	//White Wins!
	//int[][] moves = { { 0, 0 }, { 2, 1 }, { 1, 1 }, {2, 2}, {0, 2}, {2, 0}};

	
	//int[][] mem = new int[3][3];
	int[][] mem = {
			{0, 0, 0},
			{0, 0, 0},
			{0, 0, 0}
	};

	public void run() {
		setSize(400,400);
		
		setColor(200, 200, 200);
		fillRect(50, 50, 150, 150);
		setColor(0, 200, 0);
		fillRect(100, 50, 50, 50);
		fillRect(50, 100, 50, 50);
		fillRect(150, 100, 50, 50);
		fillRect(100, 150, 50, 50);

		

		for (int i = 0; i <moves.length; i++) {
			int x = moves[i][0];
		    int y = moves[i][1];
		    int color;
		    
		    //順番から色を決める
		    if(i%2==0) {
		    	setColor(0,0,0);
		    	color=1;
		    }else {
		    	setColor(255,255,255);
		    	color=2;
		    }
		    
		    //コマの配置と重複配置の判定
		    if(mem[y][x]!=0) {
		    	setColor(255,0,0);
				drawString("Illegal Move!",50 , 250, 30);
				break;
		    }else {
		         fillOval(50 + x * 50, 50 + y * 50, 50, 50);
		         mem[y][x] = color;
		    }
			sleep(1);
		   
			//勝利判定
		   setColor(255,0,0);
		   if(mem[0][0]==color && mem[1][0]==color && mem[2][0]==color) {
			   win(color);
			   break;
		   }else if(mem[0][1]==color && mem[1][1]==color && mem[2][1]==color) {
			   win(color);
			   break;
		   }else if(mem[0][2]==color && mem[1][2]==color && mem[2][2]==color) {
			   win(color);
			   break;
		   }else if(mem[0][0]==color && mem[0][1]==color && mem[0][2]==color) {
			   win(color);
			   break;
		   }else if(mem[1][0]==color && mem[1][1]==color && mem[1][2]==color) {
			   win(color);
			   break;
		   }else if(mem[2][0]==color && mem[2][1]==color && mem[2][2]==color) {
			   win(color);
			   break;
		   }else if(mem[0][0]==color && mem[1][1]==color && mem[2][2]==color) {
			   win(color);
			   break;
		   }else if(mem[2][0]==color && mem[1][1]==color && mem[0][2]==color) {
			   win(color);
			   break;
		   }
		   
		}
		
		//コマの配置の確認
		System.out.println("mem is");
        for(int i = 0; i<mem.length; i++) {
            for(int j=0; j< mem[i].length; j++) {
                System.out.print(mem[i][j] + " "); // 改行なし
            }
            System.out.println(); // 改行だけ行う
        }
	}
	
	public void win(int color) {
		if(color==1) {
			   drawString("Black Wins!",50 , 250, 30);
		   }else if(color==2) {
			   drawString("White Wins!",50 , 250, 30);
		   }
	}
	
	public static void main(String[] args) {
		MyFrame2 f = new TicTacToe();
	}
}
