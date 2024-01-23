public class Door {
    private String color;

    public Door()
    {
        setColor("brown");
    }

    public Door (String color)
    {
        setColor(color);
    }

    public void setColor(String chosenColor)
    {
        color = chosenColor;
    }

    public String getColor()
    {
        return color;
    }
}
