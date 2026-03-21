import com.copertech.game.Player;
import com.copertech.game.TicTacToe;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        final var scanner = new Scanner(System.in);
        final var game = new TicTacToe();

        var player = Player.FIRST;

        while (true) {
            System.out.println(game);
            System.out.println(player +" / Saisissez un nombre entre 1 et 9 :");
            final var inputUser = scanner.nextInt();
            game.processInput(player, inputUser);
            if (game.checkWin()){
                System.out.println("Le joueur "+ player +" a gagné, Félicitations\uD83C\uDF89\uD83D\uDC4F\uD83E\uDD73\uD83D\uDD25");
                System.out.println(game);
                break;
            }
            player = nextPlayer(player);
        }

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