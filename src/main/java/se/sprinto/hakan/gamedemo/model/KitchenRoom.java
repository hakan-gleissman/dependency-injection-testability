package se.sprinto.hakan.gamedemo.model;

import se.sprinto.hakan.gamedemo.view.UI;

public class KitchenRoom implements Room {
    @Override
    public void enterRoom(User user, UI ui) {
        String input = ui.prompt("Vill du plocka upp ringen? Ja eller nej");
        if (input.equalsIgnoreCase("ja")) {
            String input2 = ui.prompt("Vill du hellre strunta i det?");
            if (input2.equalsIgnoreCase("nej")) {
                user.setRingFound(true);
            }

        }
    }

}
