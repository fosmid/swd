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

    public void setColor(String chosen_color)
    {
        color = chosen_color;
    }

    public String getColor()
    {
        return color;
    }
}
