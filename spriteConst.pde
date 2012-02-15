public class spriteConst extends sprite
{
  public spriteConst(float x, float y, float w, float h)
  {
    super(x, y, w, h);

    bounce = -1;
  } 

  public boolean iscollisionedx(sprite sp)
  {
    boolean b;

    if (b = lib.iscolx(this, sp) && sp.getClass() == spritePython.class)
      falldown++;

    return b;
  }

  public boolean iscollisionedy(sprite sp)
  {
    boolean b;

    if (b = lib.iscoly(this, sp) && sp.getClass() == spritePython.class)
      falldown++;

    return b;
  }

  public void draw()
  {
    if (abs(vely) > 25)
    {
      image(rabbitdiken, super.x, super.y, super.width, super.height);
      return;
    } 

    image(abs(vely) < 7 ? rabbit : rabbitjump, super.x, super.y, super.width, super.height);
  }

  public sprite clone()
  {
    return new spriteConst(super.x, super.y, super.width, super.height);
  }
}

