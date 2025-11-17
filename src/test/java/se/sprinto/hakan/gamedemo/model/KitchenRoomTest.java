package se.sprinto.hakan.gamedemo.model;

import org.junit.jupiter.api.BeforeEach;
import se.sprinto.hakan.gamedemo.view.FakeUI;
import se.sprinto.hakan.gamedemo.view.UI;

import static org.junit.jupiter.api.Assertions.assertTrue;

class KitchenRoomTest {
    private User user;
    private FakeUI fakeUI;
    private KitchenRoom kitchenRoom;

    @BeforeEach
    public void arrange() {
        //Arrange
        user = new User("Håkan");
        fakeUI = new FakeUI();
        fakeUI.setInput("ja");
        kitchenRoom = new KitchenRoom();

        System.out.println("arrange()");
    }

    @org.junit.jupiter.api.Test
    void enterRoom() {
        //Act
        kitchenRoom.enterRoom(user, fakeUI);

        //Assert
        assertTrue(user.isRingFound());
    }

    public void testThis() {
        //anonym klass
        UI ui = new UI() {
            private String input;


            @Override
            public String prompt(String message) {
                return "";
            }

        };
        kitchenRoom.enterRoom(user, ui);
    }
}