public class spriteRandom extends sprite
{
  float randx;
  float rectlen;
  float bouncefactor;

  String whatisthis;

  /*boolean ismovable = false;
   boolean isremoved = false;
   boolean ispert = false;*/

  public spriteRandom(float x, float y, float w, float h)
  {
    super(x, y, w, h);

    rectlen = random(40, 60);
    randx = random(w - rectlen);

    if (25 == (int)random(0, 500))
      whatisthis = "diken";
    else if (random(12312312) % 70 == 1)
      whatisthis = "carrot";
    else whatisthis = getRandomVisible() ? "brick" : "nonvisible";
    bouncefactor = 25;
  }

  public boolean iscollisioned(sprite sp)
  {
    return false;
  }

  public boolean iscollisionedx(sprite sp)
  {
    return false && (whatisthis != "nonvisible" && lib.rectinter(randx + velx, getY(), randx + rectlen  + velx, getY() + getHeight(), sp.getX() + velx, sp.getY(), sp.getX() + sp.getWidth() + velx, sp.getY() + sp.getHeight()));
  }

  public boolean iscollisionedy(sprite sp)
  {
    return (whatisthis != "nonvisible" && lib.rectinter(randx, getY() + vely, randx + rectlen, getY() + getHeight() + vely, sp.getX(), sp.getY() + vely, sp.getX() + sp.getWidth(), sp.getY() + sp.getHeight() + sp.vely));
  }

  public void notifycollisionedy(sprite sp)
  {
    if (sp.getClass() != spriteRandom.class)
    {
      sp.vely = - (whatisthis == "carrot" ? bouncefactor * 5 : bouncefactor);

      if (whatisthis == "diken")
      {
        sp.vely *=10; 
        scream.trigger();
      }
      else
        in.trigger();
        
      if (cont.items.indexOf(this) != -1)
      {
        //cont.items.remove(cont.items.indexOf(this));

        //cont.items.add(new spriteRandom(randx, super.y, rectlen, super.height));
        //cont.items.get(cont.items.size() - 1).visible = false;
        //this.velx = random(-25, 25);

        psx.arrMovable.add(this);     
        //cont.additional.add(this);
        println(psx.arrMovable.size());
      }
    }
  }

  public void notifycollisionedx(sprite sp)
  {
    notifycollisionedy(sp);
  }

  public void draw()
  {
    if (whatisthis ==  "diken")
      image(diken, randx, super.y, rectlen, super.height + 25);
    else if (whatisthis ==  "carrot")
      image(carrot, (randx < super.x ? (randx = super.width) : randx--), super.y, rectlen, super.height);
    else if (whatisthis ==   "brick")
      image(python, getX() +  randx, super.y, rectlen, super.height);
    else if (whatisthis ==    "brokenbrick")
      image(pythonfalse, getX() +  randx, super.y, rectlen, super.height);
  }

  public sprite clone()
  {
    return new spriteRandom(super.x, super.y, super.width, super.height);
  }
}

