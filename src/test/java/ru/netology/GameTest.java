package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class GameTest {

    @Test
    public void shouldWinFirstPlayer() {
        Game game = new Game();
        Player player1 = new Player(1, "Vasya", 100);
        Player player2 = new Player(2, "Petya", 80);

        game.register(player1);
        game.register(player2);

        int expected = 1;
        int actual = game.round("Vasya", "Petya");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldWinSecondPlayer() {
        Game game = new Game();
        Player player1 = new Player(1, "Vasya", 50);
        Player player2 = new Player(2, "Petya", 80);

        game.register(player1);
        game.register(player2);

        int expected = 2;
        int actual = game.round("Vasya", "Petya");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldBeDraw() {
        Game game = new Game();
        Player player1 = new Player(1, "Vasya", 100);
        Player player2 = new Player(2, "Petya", 100);

        game.register(player1);
        game.register(player2);

        int expected = 0;
        int actual = game.round("Vasya", "Petya");

        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldThrowExceptionIfFirstNotRegistered() {
        Game game = new Game();
        Player player1 = new Player(1, "Vasya", 100);
        Player player2 = new Player(2, "Petya", 100);

        // Регистрируем только Петю
        game.register(player2);

        // Пытаемся заставить Васю играть, но он не зарегистрирован
        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Vasya", "Petya");
        });
    }

    @Test
    public void shouldThrowExceptionIfSecondNotRegistered() {
        Game game = new Game();
        Player player1 = new Player(1, "Vasya", 100);
        Player player2 = new Player(2, "Petya", 100);

        // Регистрируем только Васю
        game.register(player1);

        Assertions.assertThrows(NotRegisteredException.class, () -> {
            game.round("Vasya", "Petya");
        });
    }
}