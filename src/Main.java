import com.copertech.exceptions.TicTacToeInvalidInputException;
import com.copertech.game.Player;
import com.copertech.game.TicTacToe;

import java.util.HashMap;
import java.util.Scanner;

import static com.copertech.game.StringConstants.BLANK;


public class Main {
    public static void main(String[] args) {

        final var game = new TicTacToe();

        var player = Player.FIRST;
        var players = initPlayer();

        while (true) {

           try {
               System.out.println(game);
               System.out.println(players.get(player) +" / Saisissez un nombre entre 1 et 9 :");
               final var inputUser = getInputUser();
               game.processInput(player, inputUser);

               if (game.checkWin()){
                   System.out.println("Le joueur "+ players.get(player) +" a gagné, Félicitations\uD83C\uDF89\uD83D\uDC4F\uD83E\uDD73\uD83D\uDD25");
                   System.out.println(game);
                   break;
               }

               if (game.checkDraw()){
                   System.out.println("Personne n'a gagné la partie");
                   System.out.println(game);
                   break;
               }
               player = nextPlayer(player);
           } catch (TicTacToeInvalidInputException e) {
               System.out.println(e.getMessage());
           } catch (NumberFormatException e){
               System.out.println("Vous devez saisir un chiffre entre 1 et 9");
           }
        }

    }

    private static HashMap<Player, String> initPlayer() {
        var players= new HashMap<Player, String>();
        var scanner = new Scanner(System.in);

        do {
            System.out.println("Saisissez le nom du joueur 1: ");
            players.put(Player.FIRST, scanner.nextLine());

        } while (players.get(Player.FIRST).equals(BLANK));

        do {
            System.out.println("Saisissez le nom du joueur 2: ");
            players.put(Player.SECOND, scanner.nextLine());

        } while (players.get(Player.SECOND).equals(BLANK));

        return players;
    }

    private static int getInputUser() throws TicTacToeInvalidInputException {
        var scanner = new Scanner(System.in);
        var input = scanner.nextLine();

        if (input.equals("exit") || input.equals("quit")) {
            System.exit(0);

        }

        var InputEntier = Integer.parseInt(input);

        if (InputEntier < 0 || InputEntier > 9) {
            throw new TicTacToeInvalidInputException("Le chiffre doit être entre 1 et 9");
        }
        return InputEntier;
    }

    private static Player nextPlayer(Player player) {
        if (player == Player.FIRST) {
            return Player.SECOND;
        } else if (player == Player.SECOND) {
            return Player.FIRST;
        }
        return player;
    }
}