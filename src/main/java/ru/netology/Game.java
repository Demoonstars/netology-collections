package ru.netology;

import java.util.HashMap;
import java.util.Map;

public class Game {
    // Заменяем List на Map.
    private Map<String, Player> players = new HashMap<>();

    public void register(Player player) {
        // Кладем игрока в мапу. Ключ - его имя.
        players.put(player.getName(), player);
    }

    public int round(String playerName1, String playerName2) {
        // Ищем игроков в мапе по имени
        Player player1 = players.get(playerName1);
        Player player2 = players.get(playerName2);

        // Если игрока нет в мапе, get вернет null
        if (player1 == null) {
            throw new NotRegisteredException(
                    "Player with name: " + playerName1 + " is not registered"
            );
        }
        if (player2 == null) {
            throw new NotRegisteredException(
                    "Player with name: " + playerName2 + " is not registered"
            );
        }

        // Логика сравнения силы осталась той же
        if (player1.getStrength() > player2.getStrength()) {
            return 1;
        } else if (player1.getStrength() < player2.getStrength()) {
            return 2;
        } else {
            return 0;
        }
    }
}