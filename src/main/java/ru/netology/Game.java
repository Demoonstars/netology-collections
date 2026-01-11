package ru.netology;

import java.util.ArrayList;
import java.util.List;

public class Game {
    // Список для хранения зарегистрированных игроков
    private List<Player> players = new ArrayList<>();

    // Метод регистрации игрока
    public void register(Player player) {
        players.add(player);
    }

    // Метод поиска игрока по имени (вспомогательный)
    // Если игрок найден - возвращаем объект Player, если нет - null
    public Player findByName(String name) {
        for (Player player : players) {
            if (player.getName().equals(name)) {
                return player;
            }
        }
        return null;
    }

    // Метод соревнования
    public int round(String playerName1, String playerName2) {
        Player player1 = findByName(playerName1);
        Player player2 = findByName(playerName2);

        // Если игрок 1 не найден - выкидываем исключение
        if (player1 == null) {
            throw new NotRegisteredException(
                    "Player with name: " + playerName1 + " is not registered"
            );
        }
        // Если игрок 2 не найден - выкидываем исключение
        if (player2 == null) {
            throw new NotRegisteredException(
                    "Player with name: " + playerName2 + " is not registered"
            );
        }

        // Сравниваем силу
        if (player1.getStrength() > player2.getStrength()) {
            return 1; // Победа первого
        } else if (player1.getStrength() < player2.getStrength()) {
            return 2; // Победа второго
        } else {
            return 0; // Ничья
        }
    }
}