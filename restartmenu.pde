public class restartmenu extends sprite
{
  public restartmenu()
  {
    super(0, 0, width, height);

    tag = "restartmenu";
  }

  public void draw()
  {
    image(failmenu, getX(), getY(), getWidth(), getHeight());
  }

  public sprite clone()
  {
    return this;
  }
}
