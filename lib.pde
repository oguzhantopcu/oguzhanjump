public static class lib
{
  public static boolean iscollisioned(sprite sp1, sprite sp2)
  {
    return   iscolx(sp1, sp2) || iscoly(sp1, sp2);
  }

  public static boolean rectinter(float left, float top, float right, float bottom, float otherLeft, float otherTop, float otherRight, float otherBottom)
  {
    return !(left > otherRight || right < otherLeft || top > otherBottom || bottom < otherTop);
  }

  public static boolean iscolx(sprite sp1, sprite sp2)
  {
    return rectinter(sp1.nextx(), sp1.getY(), sp1.nextx() + sp1.getWidth(), sp1.getY() + sp1.getHeight(), 
    sp2.nextx(), sp2.getY(), sp2.nextx() + sp2.getWidth(), sp2.getY() + sp2.getHeight());

    //return (sp1.nextx() < (sp2.nextx() + sp2.getWidth())) && (sp2.nextx() < (sp1.nextx() + sp1.getWidth())) && (sp1.getY() <  (sp2.getY() + sp2.getHeight())) && (sp2.getY() < (sp1.getY() + sp1.getHeight()));
  }

  public static boolean iscoly(sprite sp1, sprite sp2)
  {
    return rectinter(sp1.getX(), sp1.nexty(), sp1.nextx() + sp1.getWidth(), sp1.nexty() + sp1.getHeight(), 
    sp2.getX(), sp2.nexty(), sp2.nextx() + sp2.getWidth(), sp2.nexty() + sp2.getHeight());
  }

  public static float getWidth(List<sprite> sp)
  {
    float w = 0;
    for (sprite s: sp)
      w += s.width;
      
    return w;
  }

  public static float getHeight(List<sprite> sp)
  {
    float w = 0;
    for (sprite s: sp)
      w += s.height;

    return w;
  }

  public static float getMinY(List<sprite> sp)
  {
    float m = sp.size() == 0 ? 0 : sp.get(0).getY();

    for (sprite i:sp)
      if (m > i.getY())
        m = i.getY();

    return m;
  }

  public static float getMaxY(List<sprite> sp)
  {
    float m = sp.size() == 0 ? 0 : sp.get(0).getY();

    for (sprite i:sp)
      if (m < i.getY())
        m = i.getY();

    return m;
  }

  public static void thrustit(sprite sp, List<sprite> items)
  {    
    for (sprite item : items)
    {
      if (item.iscollisioned(item))
      {
        if (sp.getX() > item.getX())
        {
          item.velx *= item.bounce; item.setX(sp.getX()); 
        }
        if (sp.getX() + sp.getWidth() <= item.getX() + item.getWidth()){
          item.velx *= item.bounce; item.setX(sp.getX() + sp.getWidth() - item.getWidth());}
      }
    }
  }
  
  public static int getLevel()
  {
    return (puan == 0 ? 1 : puan) / 10000;
  }
}

static int maxnonvisible = 10;
static int minnonvisible = 4;
static int lastvisible = minnonvisible;

boolean getRandomVisible()
{
  boolean deger;
  if (deger = lastvisible-- == 0)
    lastvisible = (int)random( minnonvisible,maxnonvisible);

  return deger;
}

