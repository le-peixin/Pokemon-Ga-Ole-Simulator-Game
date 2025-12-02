import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Game loading...Please be patient...");
        Game game = new Game();


        boolean loggedIn = game.login();


        if (loggedIn) {
            game.player.loadUserPokemons();
            List<Pokemon> userPokemons;
            String userId = game.player.getUserId();
            Game.println("Login successful! ");


            Player loadedPlayer = Game.readPlayerData(userId);
            game.player = loadedPlayer; // Update the player object with loaded data
            Game.println("User ID: " + game.player.getUserId());
            Game.println("Battle Points: " + game.player.getBattlePoints());


            game.displayStages();


            // Choose stage and get wild Pokémon for battle
            List<Pokemon> stageWildPokemons = game.chooseStageAndPokemon();


            // Pass user ID to Battle class when starting battle
            userPokemons = game.player.getUserPokemons();
            game.battle.startBattle(userPokemons, stageWildPokemons, userId);


        } else {
        	Game.println("Login failed!"); //login fail
        }
    }
}