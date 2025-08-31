import java.util.Random;

public class Server {
    public static final String[] computerChoices = { "Rock", "Paper", "Scissors"};

    private String computerChoice;// 1

    public String getComputerChoice() {
        return computerChoice;
    }

    public int getComputerScore() {
        return computerScore;
    }

    public int getPlayerScore() {
        return playerScore;
    }

    private int computerScore, playerScore; // 2

    private Random random;

    public Server(){
        random = new Random();
    }

    public String play(String playersChoice){
        computerChoice =  computerChoices[random.nextInt(computerChoices.length)];
        String result;
        if(computerChoice.equals("Rock")){
            if(playersChoice.equals("Paper")){
                result = "You Won";
                playerScore++;
            }else if(playersChoice.equals("Scissors")){
                result = "Computer Won";
                computerScore++;
            }else {
                result = "Draw";
            }
        }else if(computerChoice.equals("Paper")){
            if(playersChoice.equals("Scissors")){
                result = "You Won";
                playerScore++;
            }else if(playersChoice.equals("Rock")){
                result = "Computer Won";
                computerScore++;
            }else {
                result = "Draw";
            }
        }else{
            if(playersChoice.equals("Rock")){
                result = "You Won";
                playerScore++;
            }else if(playersChoice.equals("Paper")){
                result = "Computer Won";
                computerScore++;
            }else {
                result = "Draw";
            }
        }
        return result;
    }

}
