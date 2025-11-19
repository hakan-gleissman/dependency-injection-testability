package se.sprinto.hakan.gamedemo.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import se.sprinto.hakan.gamedemo.view.UI;

import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
public class KitchenRoomMockTest {
    //Mockat objekt av typen UI
    @Mock
    private UI ui;
    //Klass som behöver ett mockat objekt av typen UI
    //Spring skapar upp en instans av denna klass. Klassen är beroende av mock-objektet
    @InjectMocks
    private KitchenRoom kitchenRoom;

    @Test
    @DisplayName("enterRoom-test with Mock")
    public void enterRoomWithMockDao() {
        //Arrange

        //Delar av Arrange är redan utförda via klassattributen ui och kitchenRoom
        //UI ui = Mockito.mock(UI.class);
        Mockito.when(ui.prompt(Mockito.anyString()))
                .thenReturn("ja")
                .thenReturn("nej");
        User user = new User("Kalle");
        //KitchenRoom kitchenRoom = new KitchenRoom();

        //Act
        kitchenRoom.enterRoom(user, ui);

        //Assert
        assertTrue(user.isRingFound());
        Mockito.verify(ui, Mockito.times(2)).prompt(Mockito.anyString());
    }
}
