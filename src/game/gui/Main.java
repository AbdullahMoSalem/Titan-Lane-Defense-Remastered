package game.gui;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import game.engine.Battle;
import game.engine.exceptions.InsufficientResourcesException;
import game.engine.exceptions.InvalidLaneException;
import game.engine.lanes.Lane;
import game.engine.titans.Titan;
import game.engine.weapons.Weapon;
import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.event.EventHandler;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class Main extends Application{

	public boolean Diff;
	// Redraws the battlefield (titans, lost lanes, side panel) after any turn,
	// whether the turn came from Pass Turn or from buying a weapon.
	private Runnable refreshBattlefield = () -> {};
	
	//Wall Start at X:-335
	//Lanes Start at X:815
	//lane 1 at Y:-400
	//lane 2 at Y:-200
	//lane 3 at Y:0
	//lane 4 at Y:200
	//lane 5 at Y:400
	
	//one distance from base = 23
	
	public void start(Stage primaryStage) throws FileNotFoundException {
		
		primaryStage.setTitle("Titan Lane Defense");
		StackPane root = new StackPane() ;
		Image img = new Image("Stage1.png");  
		ImageView image = new ImageView(img);
		image.setFitHeight(1020);
		//image.setFitWidth(1700);
	    image.setPreserveRatio(true);
	    image.setY(0);
	    image.setX(0);
	   
	    root.getChildren().add(image);
		
		Image buttonImg = new Image("start_game.png");
        ImageView buttonImgView = new ImageView(buttonImg);
	    
        Button b1 = new Button("",buttonImgView) ;
        b1.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
	    root.getChildren().add(b1);
	    b1.setTranslateX(0);
	    b1.setTranslateY(300);        
	    
	    
        //Start Game
	    b1.setOnAction(new EventHandler<ActionEvent>() {
	    	public void handle(ActionEvent event) { 
	    		try {
					diff(primaryStage);
				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    	} 
	    });
	    
	    Scene s1 = new Scene(root,1700,1020); 
	    //  primaryStage.setFullScreen(true);
		primaryStage.setScene(s1) ; 
		primaryStage.show() ;
		primaryStage.setY(0);
		//primaryStage.centerOnScreen();

	
	}
	
	public void diff(Stage primaryStage) throws FileNotFoundException {
		
		Image img2 = new Image("Scene2.png");  
		ImageView image2 = new ImageView(img2);
		image2.setFitHeight(1020);		
		//image2.setFitWidth(1700);
		//image2.setFitHeight(1050);
	    image2.setPreserveRatio(true);
	    image2.setY(0);
	    image2.setX(0);
        
        StackPane root2 = new StackPane();
        root2.getChildren().add(image2);
        Scene s2 = new Scene(root2,1700,1020);
        
        //sora lel easy button
        Image EasyImg = new Image("EASY.png");
        ImageView EasyView = new ImageView(EasyImg);
        
        //sora lel hard button
        Image HardImg = new Image("HARD.png");
        ImageView HardView = new ImageView(HardImg);
        
      //zorar el easy
        Button b2 = new Button("",EasyView);
	    b2.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");
	    //zorar el hard
	    Button b3 = new Button("",HardView);
	    b3.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;");

	    //scene 34an ne pick easy wala hard
	    root2.getChildren().add(b2);
	    root2.getChildren().add(b3);
	    
	    b2.setTranslateX(80);
	    b2.setTranslateY(50);
	    
	    b3.setTranslateX(80);
	    b3.setTranslateY(350);
	    
	    primaryStage.setScene(s2);
	    //primaryStage.setFullScreen(true);
	    //primaryStage.setY(primaryStage.getY());
	    primaryStage.setY(0);
	    //primaryStage.centerOnScreen();

        
	    b2.setOnAction(new EventHandler<ActionEvent>() {
	    	public void handle(ActionEvent event) { 
	    		Diff = false;
	    		try {
					instruction(primaryStage);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    	} 
	    });
	    
	    b3.setOnAction(new EventHandler<ActionEvent>() {
	    	public void handle(ActionEvent event) { 
	    		Diff = true;
	    		try {
					instruction(primaryStage);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    	} 
	    });
	    
	    
	}
	
	public void instruction(Stage primaryStage) throws FileNotFoundException  {
		
		Image img3 = new Image("instructions.png");  
		ImageView image3 = new ImageView(img3);
		image3.setFitHeight(1020);
		//image3.setFitWidth(1700);
	    image3.setPreserveRatio(true);
	    image3.setY(0);
	    image3.setX(0);
        
        StackPane root3 = new StackPane();
        root3.getChildren().add(image3);
        Scene s3 = new Scene(root3,1700,1020);
        
        primaryStage.setScene(s3);
        //primaryStage.setFullScreen(true);
        //primaryStage.setY(primaryStage.getY());
        primaryStage.setY(0);
        //primaryStage.centerOnScreen();
        
        s3.setOnKeyPressed(event -> {if (event.getCode() == KeyCode.X) {
            
        	if(Diff) {
            	try {
					hard(primaryStage);
            	} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}// Switch to scene 2 when X is pressed
            }else {
            	try {
					easy(primaryStage);
				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
            }
        }
        });
        
	}
	
	public void easy(Stage primaryStage)throws Exception {
    	
		//sora lel easy lanes
        Image imgEasy = new Image("battleEasy.png");  
		ImageView imageEasy = new ImageView(imgEasy);
		imageEasy.setFitHeight(1020);
		//imageEasy.setFitWidth(1700);
	    imageEasy.setPreserveRatio(true);
	    imageEasy.setY(0);
	    imageEasy.setX(0);
        
	    //scene el easy ba2a
	    StackPane rootEasy = new StackPane();
        rootEasy.getChildren().add(imageEasy);
        Scene sEasy = new Scene(rootEasy,1700,1020);
        
        Battle X = new Battle(1, 0, 50, 3,250);
        
        Image Play = new Image("Play.png");
        ImageView PlayView = new ImageView(Play);
        PlayView.setFitHeight(150);
        PlayView.setPreserveRatio(true);
        Button passTurn = new Button("Pass Turn",PlayView);
        //passTurn.setStyle("-fx-background-color: white; -fx-border-color: transparent;");
        
        passTurn.setTranslateX(-675);
        passTurn.setTranslateY(60);
        passTurn.setMaxSize(300, 150);
        
        Image Shop = new Image("Weapon.png");
        ImageView ShopView = new ImageView(Shop);
        ShopView.setFitHeight(150);
        ShopView.setPreserveRatio(true);
        Button ShopButton = new Button("Weapon Shop",ShopView);
        //ShopButton.setStyle("-fx-background-color: white; -fx-border-color: transparent;");
        
        ShopButton.setTranslateX(-675);
        ShopButton.setTranslateY(230);
        ShopButton.setMaxSize(300, 150);
        
        Image End = new Image("Quit.png");
        ImageView EndView = new ImageView(End);
        EndView.setFitHeight(150);
        EndView.setPreserveRatio(true);
        Button EndGame = new Button("Quit Game",EndView);
        //ShopButton.setStyle("-fx-background-color: white; -fx-border-color: transparent;");
        
        EndGame.setTranslateX(-675);
        EndGame.setTranslateY(400);
        EndGame.setMaxSize(300, 150);
        
        ArrayList<Lane> lanes = new ArrayList<>(X.getOriginalLanes());
        Lane lane1 = lanes.get(0);
        Lane lane2 = lanes.get(1);
        Lane lane3 = lanes.get(2);
        
        String info = "Score: "+X.getScore()+"\nTurn: "+X.getNumberOfTurns()+"\nPhase: "+X.getBattlePhase()+"\nResources: "+X.getResourcesGathered();
        String laneDanger1 = "Lane 1"+"\nDanger Level: "+lane1.getDangerLevel()+"\nWall 1 Health: "+lane1.getLaneWall().getCurrentHealth()+"/\n"+lane1.getLaneWall().getBaseHealth()+"("+((100*lane1.getLaneWall().getCurrentHealth())/lane1.getLaneWall().getBaseHealth())+"%)";
        String laneDanger2 = "Lane 2"+"\nDanger Level: "+lane2.getDangerLevel()+"\nWall 2 Health: "+lane2.getLaneWall().getCurrentHealth()+"/\n"+lane2.getLaneWall().getBaseHealth()+"("+((100*lane2.getLaneWall().getCurrentHealth())/lane2.getLaneWall().getBaseHealth())+"%)";
        String laneDanger3 = "Lane 3"+"\nDanger Level: "+lane3.getDangerLevel()+"\nWall 3 Health: "+lane3.getLaneWall().getCurrentHealth()+"/\n"+lane3.getLaneWall().getBaseHealth()+"("+((100*lane3.getLaneWall().getCurrentHealth())/lane3.getLaneWall().getBaseHealth())+"%)";
        
        Button leftSide1 = new Button(info);
        Button leftSide2 = new Button(laneDanger1);
        Button leftSide3 = new Button(laneDanger2);
        Button leftSide4 = new Button(laneDanger3);
        
        leftSide1.setTranslateX(-750);
        leftSide1.setTranslateY(-410);
        leftSide1.setMaxSize(150, 150);
        leftSide2.setTranslateX(-600);
        leftSide2.setTranslateY(-410);
        leftSide2.setMaxSize(150, 150);
        leftSide3.setTranslateX(-750);
        leftSide3.setTranslateY(-260);
        leftSide3.setMaxSize(150, 150);
        leftSide4.setTranslateX(-600);
        leftSide4.setTranslateY(-260);
        leftSide4.setMaxSize(150, 150);
               
        rootEasy.getChildren().add(leftSide1);
        rootEasy.getChildren().add(leftSide2);
        rootEasy.getChildren().add(leftSide3);
        rootEasy.getChildren().add(leftSide4);
        //rootHard.getChildren().add(empty);
        
        Label test = new Label("X");
        test.setTranslateX(815);
        rootEasy.getChildren().add(test);
        Label test1 = new Label("L1");
        test1.setTranslateX(-350);
        test1.setTranslateY(-500);
        rootEasy.getChildren().add(test1);
        Label test2 = new Label("L2");
        test2.setTranslateX(-350);
        test2.setTranslateY(-300);
        rootEasy.getChildren().add(test2);
        Label test3 = new Label("L3");
        test3.setTranslateX(-350);
        test3.setTranslateY(-100);
        rootEasy.getChildren().add(test3);
        Label test4 = new Label("L4");
        test4.setTranslateX(-350);
        test4.setTranslateY(100);
        rootEasy.getChildren().add(test4);
        Label test5 = new Label("L5");
        test5.setTranslateX(-350);
        test5.setTranslateY(300);
        rootEasy.getChildren().add(test5);
        
        //ArrayList<>;
        
        primaryStage.setScene(sEasy);
        //primaryStage.setFullScreen(true);
        //primaryStage.setY(primaryStage.getY());
        primaryStage.setY(0);
        //primaryStage.centerOnScreen();
        
        AnchorPane laneView1 = new AnchorPane();
        AnchorPane laneView2 = new AnchorPane();
        AnchorPane laneView3 = new AnchorPane();
       
//        laneView1.resize(1175, 200);
//        laneView2.resize(1175, 200);
//        laneView3.resize(1175, 200);
//        laneView4.resize(1175, 200);
//        laneView5.resize(1175, 200);
        laneView1.setPrefWidth(1175);
        laneView2.setPrefWidth(1175);
        laneView3.setPrefWidth(1175);
        
//        laneView1.setTranslateX(-350);
//        laneView1.setTranslateY(-500);
//        laneView2.setTranslateX(-350);
//        laneView2.setTranslateY(-300);
//        laneView3.setTranslateX(-350);
//        laneView3.setTranslateY(-100);
//        laneView4.setTranslateX(-350);
//        laneView4.setTranslateY(100);
//        laneView5.setTranslateX(-350);
//        laneView5.setTranslateY(300);

        
        ArrayList<AnchorPane>laneViews = new ArrayList<>();
        
        laneViews.add(0, laneView1);
        laneViews.add(1, laneView2);
        laneViews.add(2, laneView3);
        
        try {
        	rootEasy.getChildren().add(laneView1);
            System.out.println("Added laneView1");

            rootEasy.getChildren().add(laneView2);
            System.out.println("Added laneView2");

            rootEasy.getChildren().add(laneView3);
            System.out.println("Added laneView3");

        } catch (Exception e) {
            e.printStackTrace();
        }
        
        AnchorPane l1 = new AnchorPane();
        AnchorPane l2 = new AnchorPane();
        AnchorPane l3 = new AnchorPane();
 
        l1.resize(200, 200);
        l2.resize(200, 200);
        l3.resize(200, 200);
      
        ArrayList<AnchorPane>weaponViews = new ArrayList<>();
        
        weaponViews.add(0, l1);
        weaponViews.add(1, l2);
        weaponViews.add(2, l3);
        
        rootEasy.getChildren().addAll(l1,l2,l3);

        rootEasy.getChildren().add(EndGame);
        rootEasy.getChildren().add(ShopButton);
        rootEasy.getChildren().add(passTurn);
        
        
        laneView1.setLayoutX(525);
        laneView1.setLayoutY(0);
        laneView2.setLayoutX(525);
        laneView2.setLayoutY(-200);
        laneView3.setLayoutX(525);
        laneView3.setLayoutY(-400);
        
        refreshBattlefield = () -> {
	    	ArrayList<Lane> lanesAfter = new ArrayList<>(X.getOriginalLanes());
					PassTurnAnime(lanesAfter, laneViews);
					checkLostLanes(lanesAfter,laneViews);
		    		leftSide1.setText("Score: "+X.getScore()+"\nTurn: "+X.getNumberOfTurns()+"\nPhase: "+X.getBattlePhase()+"\nResources: "+X.getResourcesGathered());
		    		leftSide2.setText("Lane 1"+"\nDanger Level: "+lane1.getDangerLevel()+"\nWall 1 Health: "+lane1.getLaneWall().getCurrentHealth()+"/\n"+lane1.getLaneWall().getBaseHealth()+"("+((100*lane1.getLaneWall().getCurrentHealth())/lane1.getLaneWall().getBaseHealth())+"%)");
		    		leftSide3.setText("Lane 2"+"\nDanger Level: "+lane2.getDangerLevel()+"\nWall 2 Health: "+lane2.getLaneWall().getCurrentHealth()+"/\n"+lane2.getLaneWall().getBaseHealth()+"("+((100*lane2.getLaneWall().getCurrentHealth())/lane2.getLaneWall().getBaseHealth())+"%)");
		    		leftSide4.setText("Lane 3"+"\nDanger Level: "+lane3.getDangerLevel()+"\nWall 3 Health: "+lane3.getLaneWall().getCurrentHealth()+"/\n"+lane3.getLaneWall().getBaseHealth()+"("+((100*lane3.getLaneWall().getCurrentHealth())/lane3.getLaneWall().getBaseHealth())+"%)");
		    		
	    	if (X.isGameOver() || X.getLanes().isEmpty()) {
	    		GameOver(primaryStage, X.getScore());
	    	}
        };

        passTurn.setOnAction(new EventHandler<ActionEvent>() {
	    	public void handle(ActionEvent event) { 
	    		if(!X.isGameOver()&&!X.getLanes().isEmpty()) {
	    			X.passTurn();
	    			refreshBattlefield.run();
	    		}else {
	    			try {
	    				GameOver(primaryStage, X.getScore());
	    			}catch(Exception e){
	    				e.printStackTrace();
	    			}
	    			
	    		}
	    		
	    	} 
	    });
        
        ShopButton.setOnAction(new EventHandler<ActionEvent>() {
        	public void handle(ActionEvent event) {
        		ArrayList<Lane> lanesAfter = new ArrayList<>(X.getOriginalLanes());
        		WeaponShop(X, lanesAfter, weaponViews);
        		lanesAfter = new ArrayList<>(X.getOriginalLanes());
        		WeaponWall(lanesAfter, weaponViews);
        	}
        });
        
        EndGame.setOnAction(new EventHandler<ActionEvent>() {
	    	public void handle(ActionEvent event) {
	    		try {
					start(primaryStage);
				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    	} 
	    });
	    
        
    }
	
	public void hard(Stage primaryStage)throws Exception{
		
        //sora lel hard lanes
        Image imgHard = new Image("battleHard.png");  
		ImageView imageHard = new ImageView(imgHard); 
		imageHard.setFitHeight(1020);
		//imageHard.setFitWidth(1700);
	    imageHard.setPreserveRatio(true);
	    imageHard.setY(0);
	    imageHard.setX(0);
        
	    //scene el hard
        StackPane rootHard = new StackPane();
        rootHard.getChildren().add(imageHard);
        Scene sHard = new Scene(rootHard,1700,1020);
        
        Battle X = new Battle(1, 0, 50, 5,125);
        
        Image Play = new Image("Play.png");
        ImageView PlayView = new ImageView(Play);
        PlayView.setFitHeight(150);
        PlayView.setPreserveRatio(true);
        Button passTurn = new Button("Pass Turn",PlayView);
        //passTurn.setStyle("-fx-background-color: white; -fx-border-color: transparent;");
        
        passTurn.setTranslateX(-675);
        passTurn.setTranslateY(60);
        passTurn.setMaxSize(300, 150);
        
        Image Shop = new Image("Weapon.png");
        ImageView ShopView = new ImageView(Shop);
        ShopView.setFitHeight(150);
        ShopView.setPreserveRatio(true);
        Button ShopButton = new Button("Weapon Shop",ShopView);
        //ShopButton.setStyle("-fx-background-color: white; -fx-border-color: transparent;");
        
        ShopButton.setTranslateX(-675);
        ShopButton.setTranslateY(230);
        ShopButton.setMaxSize(300, 150);
        
        Image End = new Image("Quit.png");
        ImageView EndView = new ImageView(End);
        EndView.setFitHeight(150);
        EndView.setPreserveRatio(true);
        Button EndGame = new Button("Quit Game",EndView);
        //ShopButton.setStyle("-fx-background-color: white; -fx-border-color: transparent;");
        
        EndGame.setTranslateX(-675);
        EndGame.setTranslateY(400);
        EndGame.setMaxSize(300, 150);
        
        ArrayList<Lane> lanes = new ArrayList<>(X.getOriginalLanes());
        Lane lane1 = lanes.get(0);
        Lane lane2 = lanes.get(1);
        Lane lane3 = lanes.get(2);
        Lane lane4 = lanes.get(3);
        Lane lane5 = lanes.get(4);
        String info = "Score: "+X.getScore()+"\nTurn: "+X.getNumberOfTurns()+"\nPhase: "+X.getBattlePhase()+"\nResources: "+X.getResourcesGathered();
        String laneDanger1 = "Lane 1"+"\nDanger Level: "+lane1.getDangerLevel()+"\nWall 1 Health: "+lane1.getLaneWall().getCurrentHealth()+"/"+lane1.getLaneWall().getBaseHealth()+"("+((100*lane1.getLaneWall().getCurrentHealth())/lane1.getLaneWall().getBaseHealth())+"%)";
        String laneDanger2 = "Lane 2"+"\nDanger Level: "+lane2.getDangerLevel()+"\nWall 2 Health: "+lane2.getLaneWall().getCurrentHealth()+"/"+lane2.getLaneWall().getBaseHealth()+"("+((100*lane2.getLaneWall().getCurrentHealth())/lane2.getLaneWall().getBaseHealth())+"%)";
        String laneDanger3 = "Lane 3"+"\nDanger Level: "+lane3.getDangerLevel()+"\nWall 3 Health: "+lane3.getLaneWall().getCurrentHealth()+"/"+lane3.getLaneWall().getBaseHealth()+"("+((100*lane3.getLaneWall().getCurrentHealth())/lane3.getLaneWall().getBaseHealth())+"%)";
        String laneDanger4 = "Lane 4"+"\nDanger Level: "+lane4.getDangerLevel()+"\nWall 4 Health: "+lane4.getLaneWall().getCurrentHealth()+"/"+lane4.getLaneWall().getBaseHealth()+"("+((100*lane4.getLaneWall().getCurrentHealth())/lane4.getLaneWall().getBaseHealth())+"%)";
        String laneDanger5 = "Lane 5"+"\nDanger Level: "+lane5.getDangerLevel()+"\nWall 5 Health: "+lane5.getLaneWall().getCurrentHealth()+"/"+lane5.getLaneWall().getBaseHealth()+"("+((100*lane5.getLaneWall().getCurrentHealth())/lane5.getLaneWall().getBaseHealth())+"%)";
        
        Button leftSide1 = new Button(info);
        Button leftSide2 = new Button(laneDanger1);
        Button leftSide3 = new Button(laneDanger2);
        Button leftSide4 = new Button(laneDanger3);
        Button leftSide5 = new Button(laneDanger4);
        Button leftSide6 = new Button(laneDanger5);
        
        leftSide1.setTranslateX(-750);
        leftSide1.setTranslateY(-410);
        leftSide1.setMaxSize(150, 150);
        leftSide2.setTranslateX(-600);
        leftSide2.setTranslateY(-410);
        leftSide2.setMaxSize(150, 150);
        leftSide3.setTranslateX(-750);
        leftSide3.setTranslateY(-260);
        leftSide3.setMaxSize(150, 150);
        leftSide4.setTranslateX(-600);
        leftSide4.setTranslateY(-260);
        leftSide4.setMaxSize(150, 150);
        leftSide5.setTranslateX(-750);
        leftSide5.setTranslateY(-110);
        leftSide5.setMaxSize(150, 150);
        leftSide6.setTranslateX(-600);
        leftSide6.setTranslateY(-110);
        leftSide6.setMaxSize(150, 150);
        
        rootHard.getChildren().add(leftSide1);
        rootHard.getChildren().add(leftSide2);
        rootHard.getChildren().add(leftSide3);
        rootHard.getChildren().add(leftSide4);
        rootHard.getChildren().add(leftSide5);
        rootHard.getChildren().add(leftSide6);
        
        //rootHard.getChildren().add(empty);
        
        Label test = new Label("X");
        test.setTranslateX(815);
        rootHard.getChildren().add(test);
        Label test1 = new Label("L1");
        test1.setTranslateX(-350);
        test1.setTranslateY(-500);
        rootHard.getChildren().add(test1);
        Label test2 = new Label("L2");
        test2.setTranslateX(-350);
        test2.setTranslateY(-300);
        rootHard.getChildren().add(test2);
        Label test3 = new Label("L3");
        test3.setTranslateX(-350);
        test3.setTranslateY(-100);
        rootHard.getChildren().add(test3);
        Label test4 = new Label("L4");
        test4.setTranslateX(-350);
        test4.setTranslateY(100);
        rootHard.getChildren().add(test4);
        Label test5 = new Label("L5");
        test5.setTranslateX(-350);
        test5.setTranslateY(300);
        rootHard.getChildren().add(test5);
        
        //ArrayList<>;
        
        primaryStage.setScene(sHard);
        //primaryStage.setFullScreen(true);
        //primaryStage.setY(primaryStage.getY());
        primaryStage.setY(0);
        //primaryStage.centerOnScreen();
        
        AnchorPane laneView1 = new AnchorPane();
        AnchorPane laneView2 = new AnchorPane();
        AnchorPane laneView3 = new AnchorPane();
        AnchorPane laneView4 = new AnchorPane();
        AnchorPane laneView5 = new AnchorPane();
        
//        laneView1.resize(1175, 200);
//        laneView2.resize(1175, 200);
//        laneView3.resize(1175, 200);
//        laneView4.resize(1175, 200);
//        laneView5.resize(1175, 200);
        laneView1.setPrefWidth(1175);
        laneView2.setPrefWidth(1175);
        laneView3.setPrefWidth(1175);
        laneView4.setPrefWidth(1175);
        laneView5.setPrefWidth(1175);

//        laneView1.setTranslateX(-350);
//        laneView1.setTranslateY(-500);
//        laneView2.setTranslateX(-350);
//        laneView2.setTranslateY(-300);
//        laneView3.setTranslateX(-350);
//        laneView3.setTranslateY(-100);
//        laneView4.setTranslateX(-350);
//        laneView4.setTranslateY(100);
//        laneView5.setTranslateX(-350);
//        laneView5.setTranslateY(300);

        
        ArrayList<AnchorPane>laneViews = new ArrayList<>();
        
        laneViews.add(0, laneView1);
        laneViews.add(1, laneView2);
        laneViews.add(2, laneView3);
        laneViews.add(3, laneView4);
        laneViews.add(4, laneView5);
        
        try {
            rootHard.getChildren().add(laneView1);
            System.out.println("Added laneView1");

            rootHard.getChildren().add(laneView2);
            System.out.println("Added laneView2");

            rootHard.getChildren().add(laneView3);
            System.out.println("Added laneView3");

            rootHard.getChildren().add(laneView4);
            System.out.println("Added laneView4");

            rootHard.getChildren().add(laneView5);
            System.out.println("Added laneView5");
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        AnchorPane l1 = new AnchorPane();
        AnchorPane l2 = new AnchorPane();
        AnchorPane l3 = new AnchorPane();
        AnchorPane l4 = new AnchorPane();
        AnchorPane l5 = new AnchorPane();

        l1.resize(200, 200);
        l2.resize(200, 200);
        l3.resize(200, 200);
        l4.resize(200, 200);
        l5.resize(200, 200);
        
        ArrayList<AnchorPane>weaponViews = new ArrayList<>();
        
        weaponViews.add(0, l1);
        weaponViews.add(1, l2);
        weaponViews.add(2, l3);
        weaponViews.add(3, l4);
        weaponViews.add(4, l5);
        
        rootHard.getChildren().addAll(l1,l2,l3,l4,l5);

        rootHard.getChildren().add(EndGame);
        rootHard.getChildren().add(ShopButton);
        rootHard.getChildren().add(passTurn);
        
        
        laneView1.setLayoutX(525);
        laneView1.setLayoutY(0);
        laneView2.setLayoutX(525);
        laneView2.setLayoutY(-200);
        laneView3.setLayoutX(525);
        laneView3.setLayoutY(-400);
        laneView4.setLayoutX(525);
        laneView4.setLayoutY(-600);
        laneView5.setLayoutX(525);
        laneView5.setLayoutY(-800);
        
        refreshBattlefield = () -> {
	    	ArrayList<Lane> lanesAfter = new ArrayList<>(X.getOriginalLanes());
					PassTurnAnime(lanesAfter, laneViews);
					checkLostLanes(lanesAfter,laneViews);
		    		leftSide1.setText("Score: "+X.getScore()+"\nTurn: "+X.getNumberOfTurns()+"\nPhase: "+X.getBattlePhase()+"\nResources: "+X.getResourcesGathered());
		    		leftSide2.setText("Lane 1"+"\nDanger Level: "+lane1.getDangerLevel()+"\nWall 1 Health: "+lane1.getLaneWall().getCurrentHealth()+"/"+lane1.getLaneWall().getBaseHealth()+"("+((100*lane1.getLaneWall().getCurrentHealth())/lane1.getLaneWall().getBaseHealth())+"%)");
		    		leftSide3.setText("Lane 2"+"\nDanger Level: "+lane2.getDangerLevel()+"\nWall 2 Health: "+lane2.getLaneWall().getCurrentHealth()+"/"+lane2.getLaneWall().getBaseHealth()+"("+((100*lane2.getLaneWall().getCurrentHealth())/lane2.getLaneWall().getBaseHealth())+"%)");
		    		leftSide4.setText("Lane 3"+"\nDanger Level: "+lane3.getDangerLevel()+"\nWall 3 Health: "+lane3.getLaneWall().getCurrentHealth()+"/"+lane3.getLaneWall().getBaseHealth()+"("+((100*lane3.getLaneWall().getCurrentHealth())/lane3.getLaneWall().getBaseHealth())+"%)");
		    		leftSide5.setText("Lane 4"+"\nDanger Level: "+lane4.getDangerLevel()+"\nWall 4 Health: "+lane4.getLaneWall().getCurrentHealth()+"/"+lane4.getLaneWall().getBaseHealth()+"("+((100*lane4.getLaneWall().getCurrentHealth())/lane4.getLaneWall().getBaseHealth())+"%)");
					leftSide6.setText("Lane 5"+"\nDanger Level: "+lane5.getDangerLevel()+"\nWall 5 Health: "+lane5.getLaneWall().getCurrentHealth()+"/"+lane5.getLaneWall().getBaseHealth()+"("+((100*lane5.getLaneWall().getCurrentHealth())/lane5.getLaneWall().getBaseHealth())+"%)");
	    	if (X.isGameOver() || X.getLanes().isEmpty()) {
	    		GameOver(primaryStage, X.getScore());
	    	}
        };

        passTurn.setOnAction(new EventHandler<ActionEvent>() {
	    	public void handle(ActionEvent event) { 
	    		if(!X.isGameOver()&&!X.getLanes().isEmpty()) {
	    			X.passTurn();
	    			refreshBattlefield.run();
	    		}else {
	    			try {
	    				GameOver(primaryStage, X.getScore());
	    			}catch(Exception e){
	    				e.printStackTrace();
	    			}
	    			
	    		}
	    		
	    	} 
	    });
        
        ShopButton.setOnAction(new EventHandler<ActionEvent>() {
        	public void handle(ActionEvent event) {
        		ArrayList<Lane> lanesAfter = new ArrayList<>(X.getOriginalLanes());
        		WeaponShop(X, lanesAfter, weaponViews);
        		lanesAfter = new ArrayList<>(X.getOriginalLanes());
        		WeaponWall(lanesAfter, weaponViews);
        	}
        });
        
        EndGame.setOnAction(new EventHandler<ActionEvent>() {
	    	public void handle(ActionEvent event) {
	    		try {
					start(primaryStage);
				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	    	} 
	    });
	    
	}
	
	public void PassTurnAnime(ArrayList<Lane> lanes, ArrayList<AnchorPane> laneViews) {
		if(Diff) {
			int y_axis;
			for(int i = 0; i<lanes.size(); i++) {
				if(!lanes.get(i).isLaneLost()) {
					y_axis = 200*(i)+25;
					int x_axis;
					laneViews.get(i).getChildren().clear();
					ArrayList<Titan> titans = new ArrayList<>(lanes.get(i).getTitans());
					for(int j = 0; j<titans.size(); j++) {
						ImageView titanV = createTitan(titans.get(j));
						Label titanVL = labeMakerTitan(titans.get(j));
						titanVL.setTextAlignment(TextAlignment.CENTER);
						titanVL.setStyle("-fx-alignment: center; -fx-text-fill: white;");
						VBox titanVB = new VBox(titanV);
						titanVB.getChildren().add(titanVL);
						if(titans.get(j).hasReachedTarget()) {
							x_axis = 525;
						}else {
							x_axis = 1650 - (50-titans.get(j).getDistance())*23;
						}		
						laneViews.get(i).getChildren().add(titanVB);
						titanVB.setLayoutX(x_axis);
						titanVB.setLayoutY(y_axis);	
						System.out.println("1 titan added");
					}
					System.out.println("2 titan added");
				}
			}
		}else {
			int y_axis;
			for(int i = 0; i<lanes.size(); i++) {
				if(!lanes.get(i).isLaneLost()) {
					y_axis = 200*(i)+225;
					int x_axis;
					laneViews.get(i).getChildren().clear();
					ArrayList<Titan> titans = new ArrayList<>(lanes.get(i).getTitans());
					for(int j = 0; j<titans.size(); j++) {
						ImageView titanV = createTitan(titans.get(j));
						Label titanVL = labeMakerTitan(titans.get(j));
						titanVL.setTextAlignment(TextAlignment.CENTER);
						titanVL.setStyle("-fx-alignment: center; -fx-text-fill: white;");
						VBox titanVB = new VBox(titanV);
						titanVB.getChildren().add(titanVL);
						if(titans.get(j).hasReachedTarget()) {
							x_axis = 525;
						}else {
							x_axis = 1650 - (50-titans.get(j).getDistance())*23;
						}		
						laneViews.get(i).getChildren().add(titanVB);
						titanVB.setLayoutX(x_axis);
						titanVB.setLayoutY(y_axis);	
						System.out.println("1 titan added");
					}
					System.out.println("2 titan added");
				}
			}
		}
	}
	
	public void WeaponWall(ArrayList<Lane> lanes, ArrayList<AnchorPane>weaponViews) {
		if(Diff) {
			int y_axis;
			int x_axis = 505;
			for(int i = 0; i<lanes.size(); i++) {
				if(!lanes.get(i).isLaneLost()) {
					y_axis = 200*(i)+25;
					weaponViews.get(i).getChildren().clear();
					ArrayList<Weapon> weapons = new ArrayList<>(lanes.get(i).getWeapons());
					for(int j = 0; j<weapons.size(); j++) {
						ImageView weaponV = createWeapon(weapons.get(j));
						VBox weapoVB = new VBox();
						weapoVB.setLayoutX(x_axis);
						weapoVB.setLayoutY(y_axis);
						weapoVB.getChildren().add(weaponV);
						weaponViews.get(i).getChildren().add(weapoVB);
					}
				}
			}
		}else {
			int y_axis;
			int x_axis = 505;
			for(int i = 0; i<lanes.size(); i++) {
				if(!lanes.get(i).isLaneLost()) {
					y_axis = 200*(i)+225;
					weaponViews.get(i).getChildren().clear();
					ArrayList<Weapon> weapons = new ArrayList<>(lanes.get(i).getWeapons());
					for(int j = 0; j<weapons.size(); j++) {
						ImageView weaponV = createWeapon(weapons.get(j));
						VBox weapoVB = new VBox();
						weapoVB.setLayoutX(x_axis);
						weapoVB.setLayoutY(y_axis);
						weapoVB.getChildren().add(weaponV);
						weaponViews.get(i).getChildren().add(weapoVB);
					}
				}
			}
		}
	}
	
	public void WeaponShop(Battle x, ArrayList<Lane> lanes, ArrayList<AnchorPane>weaponViews) {
		
		Stage WeaponShop = new Stage();
		WeaponShop.setTitle("Weapon Shop");
		
		Image Shop = new Image("WeaponShop.jpg");  
		ImageView ShopView = new ImageView(Shop); 
		ShopView.setFitWidth(1500);
		ShopView.setFitHeight(875);
		ShopView.setPreserveRatio(true);
		
        
        StackPane rootShop = new StackPane();
        rootShop.getChildren().add(ShopView);
        Scene sShop = new Scene(rootShop,1500,875);
        
        WeaponShop.setScene(sShop);
        WeaponShop.show();
        WeaponShop.setFullScreen(false);
        
        Button weapon1 = new Button("Purchase Anti-Titan Shell");
        Button weapon2 = new Button("Purchase Long Range Spear");
        Button weapon3 = new Button("Purchase Wall Spread Cannon");
        Button weapon4 = new Button("Purchase Proximity Trap");
        
        weapon1.setPrefHeight(200);
        weapon1.setPrefWidth(400);
        weapon2.setPrefHeight(200);
        weapon2.setPrefWidth(400);
        weapon3.setPrefHeight(200);
        weapon3.setPrefWidth(400);
        weapon4.setPrefHeight(200);
        weapon4.setPrefWidth(400);
        
        weapon1.setStyle("-fx-alignment: center; -fx-text-fill: white;-fx-background-color: transparent; -fx-border-color: transparent;-fx-font-size: 30px;-fx-font-family: 'BANKGOTHIC MD BT'");
        weapon2.setStyle("-fx-alignment: center; -fx-text-fill: white;-fx-background-color: transparent; -fx-border-color: transparent;-fx-font-size: 30px;-fx-font-family: 'BANKGOTHIC MD BT'");
        weapon3.setStyle("-fx-alignment: center; -fx-text-fill: white;-fx-background-color: transparent; -fx-border-color: transparent;-fx-font-size: 30px;-fx-font-family: 'BANKGOTHIC MD BT'");
        weapon4.setStyle("-fx-alignment: center; -fx-text-fill: white;-fx-background-color: transparent; -fx-border-color: transparent;-fx-font-size: 30px;-fx-font-family: 'BANKGOTHIC MD BT'");
        
        weapon1.setTranslateX(540);
        weapon1.setTranslateY(-330);
        weapon2.setTranslateX(540);
        weapon2.setTranslateY(-110);
        weapon3.setTranslateX(540);
        weapon3.setTranslateY(110);
        weapon4.setTranslateX(540);
        weapon4.setTranslateY(330);
        
        rootShop.getChildren().addAll(weapon1,weapon2,weapon3,weapon4);
        
        weapon1.setOnAction(new EventHandler<ActionEvent>() {
	    	public void handle(ActionEvent event) { 
	    		addNewWeaponToLane(1, x,weaponViews);
	    		WeaponShop.close();
	    		ArrayList<Lane>lanes = new ArrayList<>(x.getOriginalLanes());
	    		WeaponWall(lanes, weaponViews);
	    		WeaponShop.close();
	    	}	
	    		
	    });
        weapon2.setOnAction(new EventHandler<ActionEvent>() {
	    	public void handle(ActionEvent event) { 
	    		addNewWeaponToLane(2, x,weaponViews);
	    		WeaponShop.close();
	    		ArrayList<Lane>lanes = new ArrayList<>(x.getOriginalLanes());
	    		WeaponWall(lanes, weaponViews);
	    		WeaponShop.close();
	    	}	
	    		
	    });
        weapon3.setOnAction(new EventHandler<ActionEvent>() {
	    	public void handle(ActionEvent event) { 
	    		addNewWeaponToLane(3, x,weaponViews);
	    		WeaponShop.close();
	    		ArrayList<Lane>lanes = new ArrayList<>(x.getOriginalLanes());
	    		WeaponWall(lanes, weaponViews);
	    		WeaponShop.close();
	    	}	
	    		
	    });
        weapon4.setOnAction(new EventHandler<ActionEvent>() {
	    	public void handle(ActionEvent event) { 
	    		addNewWeaponToLane(4, x, weaponViews);
	    		WeaponShop.close();
	    		ArrayList<Lane>lanes = new ArrayList<>(x.getOriginalLanes());
	    		WeaponWall(lanes, weaponViews);
	    		WeaponShop.close();
	    	}	
	    		
	    });
        ArrayList<Lane>lanes2 = new ArrayList<>(x.getOriginalLanes());
        WeaponWall(lanes2, weaponViews);
		
	}
	
	public void GameOver(Stage primaryStage, int score) {
		
		Image gameOver = new Image("GameOverScene.png");  
		ImageView gameOverView = new ImageView(gameOver); 
		gameOverView.setFitHeight(1020);
		//gameOverView.setFitWidth(1700);
		gameOverView.setPreserveRatio(true);
		gameOverView.setY(0);
		gameOverView.setX(0);
        
		HBox info = new HBox();
		info.setTranslateX(0);
		info.setTranslateY(0);
		Label l1 = new Label("Game Score: "+score);
		l1.setStyle("-fx-alignment: center; -fx-text-fill: white;-fx-background-color: transparent; -fx-border-color: transparent;-fx-font-size: 30px;-fx-font-family: 'BANKGOTHIC MD BT'");
		l1.setTranslateY(750);
		l1.setTranslateX(750);
		
		Button home = new Button("> Back To Main Menu <");
		home.setStyle("-fx-font-size: 30px; -fx-text-fill: white; -fx-font-family: 'Arial'; -fx-font-weight: bold; -fx-background-color: transparent;");
		home.setTranslateX(-10);
		home.setTranslateY(400);
		
		info.getChildren().add(l1);
		
	    //scene el hard
        StackPane rootGO = new StackPane();
        rootGO.getChildren().addAll(gameOverView, info, home);
        Scene SGO = new Scene(rootGO,1700,1020);
        
        home.setOnAction(new EventHandler<ActionEvent>() {
        	public void handle(ActionEvent event) {
        		try {
					start(primaryStage);
				} catch (FileNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
        	}
        });
        
        primaryStage.setScene(SGO);
        //primaryStage.setFullScreen(true);
        primaryStage.setY(0);
        //primaryStage.centerOnScreen();
        
	}
	
	public ImageView createTitan(Titan titan) {
		ImageView xyz;
		if(titan.getDangerLevel()==1) {
			Image Pure = new Image("Titan8.png");
			ImageView PureV = new ImageView(Pure);
			PureV.setFitHeight(100);
			PureV.setPreserveRatio(true);
			xyz = PureV;
			System.out.println("titan 1 created");
		}else if(titan.getDangerLevel()==2) {
			Image Abnormal = new Image("Titan5.png");
			ImageView AbnormalV = new ImageView(Abnormal);
			AbnormalV.setFitHeight(75);
			AbnormalV.setPreserveRatio(true);
			xyz = AbnormalV;
			System.out.println("titan 2 created");
		}else if(titan.getDangerLevel()==3) {
			Image Armored = new Image("Titan3.png");
			ImageView ArmoredV = new ImageView(Armored);
			ArmoredV.setFitHeight(100);
			ArmoredV.setPreserveRatio(true);
			xyz = ArmoredV;
			System.out.println("titan 3 created");
		}else{
			Image Colossal = new Image("Titan2.png");
			ImageView ColossalV = new ImageView(Colossal);
			ColossalV.setFitHeight(150);
			ColossalV.setPreserveRatio(true);
			xyz = ColossalV;
			System.out.println("titan 4 created");
		}
        xyz.setPreserveRatio(true);

		return xyz;
	}
	
	public ImageView createWeapon(Weapon weaponn) {
		ImageView xyz;
		if(weaponn.getDamage()==10) {
			Image Piercing = new Image("Weapon4.png");
			ImageView PiercingV = new ImageView(Piercing);
			PiercingV.setFitHeight(75);
			PiercingV.setPreserveRatio(true);
			xyz = PiercingV;
		}else if(weaponn.getDamage()==35) {
			Image Sniper = new Image("Weapon3.png");
			ImageView SniperV = new ImageView(Sniper);
			SniperV.setFitHeight(75);
			SniperV.setPreserveRatio(true);
			xyz = SniperV;
		}else if(weaponn.getDamage()==5) {
			Image Volley = new Image("Weapon2.png");
			ImageView VolleyV = new ImageView(Volley);
			VolleyV.setFitHeight(75);
			VolleyV.setPreserveRatio(true);
			xyz = VolleyV;
		}else{
			Image Wall = new Image("Weapon1.png");
			ImageView WallV = new ImageView(Wall);
			WallV.setFitHeight(75);
			WallV.setPreserveRatio(true);
			xyz = WallV;
		}
        xyz.setPreserveRatio(true);

		return xyz;
	}
	
	public Label labeMakerTitan(Titan titan) {
		Label l = new Label(titan.getCurrentHealth()+"/"+titan.getBaseHealth());
		return l;
		
	}
        
	public void addNewWeaponToLane(int code, Battle x, ArrayList<AnchorPane>weaponViews) {
		Stage picklane = new Stage();
		picklane.setTitle("Pick A Lane");
//		ImageView pickV = new ImageView(new Image("holo.png"));
//		pickV.setFitHeight(352);
//		pickV.setPreserveRatio(true);
		//352 x 626
		VBox pick = new VBox();
//		pick.setPrefHeight(176);
//		pick.setPrefWidth(313);
		
		Label l = new Label("Choose the lane you wish to add you're weapon");
		
		Button confirmLane = new Button("Confirm Lane");
        ToggleGroup group = new ToggleGroup();
        
        RadioButton lane1 = new RadioButton("Lane 1");
        lane1.setToggleGroup(group);
        lane1.setUserData(0);

        RadioButton lane2 = new RadioButton("Lane 2");
        lane2.setToggleGroup(group);
        lane2.setUserData(1);

        RadioButton lane3 = new RadioButton("Lane 3");
        lane3.setToggleGroup(group);
        lane3.setUserData(2);
        
        RadioButton lane4 = new RadioButton("Lane 4");
        lane4.setToggleGroup(group);
        lane4.setUserData(3);

        RadioButton lane5 = new RadioButton("Lane 5");
        lane5.setToggleGroup(group);
        lane5.setUserData(4);
		
        confirmLane.setOnAction(event -> {
            RadioButton selectedRadioButton = (RadioButton) group.getSelectedToggle();
            if (selectedRadioButton != null) {
                int selectedValue = (int) selectedRadioButton.getUserData();
                l.setText("Selected value: " + selectedValue);
                try {
					x.purchaseWeapon(code,x.getOriginalLanes().get(selectedValue));
					picklane.close();
					ArrayList<Lane> lanes = new ArrayList<>(x.getOriginalLanes());
					// Buying a weapon also plays a turn, so redraw the battlefield now
					WeaponWall(lanes, weaponViews);
					refreshBattlefield.run();
					if (!x.isGameOver() && !x.getLanes().isEmpty()) {
						WeaponShop(x,lanes, weaponViews);
					}
				} catch (InsufficientResourcesException e) {
					// TODO Auto-generated catch block
					errorLog("Unsuccessful Purchase","Not enough resources");
				} catch (InvalidLaneException e) {
					// TODO Auto-generated catch block
					errorLog("Unsuccessful Purchase","Lane is Lost");
				}
            } else {
                l.setText("No Lane Selected");
            }
        });

       if(Diff) {
    	   pick.getChildren().addAll(lane1, lane2, lane3, lane4, lane5, confirmLane, l);
       }else {
    	   pick.getChildren().addAll(lane1, lane2, lane3, confirmLane, l);
       }
        
        Scene scene = new Scene(pick,176,176);
        picklane.setScene(scene);
        picklane.show();
	}
	
	public void checkLostLanes(ArrayList<Lane> lanes, ArrayList<AnchorPane> laneViews) {
		if(Diff) {
			for(int i = 0; i<lanes.size(); i++) {
				if(lanes.get(i).isLaneLost()) {
					ImageView lostlane = new ImageView("LostLaneEffect.png");
					lostlane.setLayoutX(525);
					lostlane.setLayoutY(200*(i)+25);
					laneViews.get(i).getChildren().clear();
					laneViews.get(i).getChildren().add(lostlane);
				}
			}
		}else {
			for(int i = 0; i<lanes.size(); i++) {
				if(lanes.get(i).isLaneLost()) {
					ImageView lostlane = new ImageView("LostLaneEffect.png");
					lostlane.setLayoutX(525);
					lostlane.setLayoutY(200*(i)+225);
					laneViews.get(i).getChildren().clear();
					laneViews.get(i).getChildren().add(lostlane);
				}
			}
		}
	}
       
	public void errorLog(String txt1, String txt2) {
		Stage alertStage = new Stage();
        alertStage.setTitle(txt1);

        Label label = new Label(txt2);
        Button closeButton = new Button("Continue Shopping");
        closeButton.setOnAction(event -> alertStage.close());

        BorderPane pane = new BorderPane();
        pane.setTop(label);
        pane.setCenter(closeButton);

        Scene scene = new Scene(pane, 500, 100);
        alertStage.setScene(scene);
        alertStage.show();
	}
	
	public static void main(String[] args) { 
		
		launch(args);
	
	}
	
}