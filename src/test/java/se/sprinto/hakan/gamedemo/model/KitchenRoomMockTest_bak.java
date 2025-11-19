package se.sprinto.hakan.gamedemo.model;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import se.sprinto.hakan.gamedemo.view.UI;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class KitchenRoomMockTest_bak {
    @Test
    public void enterRoomWithMock() {
        UI ui = Mockito.mock(UI.class);
        Mockito.when(ui.prompt(Mockito.anyString()))
                .thenReturn("ja")
                .thenReturn("nej");
        User user = new User("Håkan");
        KitchenRoom kitchenRoom = new KitchenRoom();
        kitchenRoom.enterRoom(user, ui);

        assertTrue(user.isRingFound());
    }
}
