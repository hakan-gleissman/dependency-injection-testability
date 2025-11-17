package se.sprinto.hakan.gamedemo.view;

public class FakeUI implements UI {
    private String input;

    @Override
    public String prompt(String message) {
        System.out.println(message);
        return input;
    }

    public void setInput(String input) {
        this.input = input;
    }
}
