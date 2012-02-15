public class spritePython extends sprite
{
  public spritePython(float x, float y, float w, float h)
  {
    super(x, y, w, h);

    bounce = -1;
    canfraction = false;
  } 

  public void draw()
  {    
    if (15 < vely)
      vely = 14; 
    image(abs(vely) < 7 ? pythonimage : pythonimage, super.x, super.y, super.width, super.height);
  }

  public sprite clone()
  {
    return new spritePython(super.x, super.y, super.width, super.height);
  }
}

