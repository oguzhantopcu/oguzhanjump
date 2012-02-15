public class mainmenu extends sprite
{
  public mainmenu()
  {
    super(0, 0, width, height);

    tag = "mainmenu";
  }

  public void draw()
  {
    image(mainmenu, getX(), getY(), getWidth(), getHeight());
  }

  public sprite clone()
  {
    return this;
  }
}

