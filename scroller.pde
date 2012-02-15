public class container extends sprite
{
  public void setY(float f)
  {
    float temp = f - super.getY();
    
    for (sprite item : items)
      item.setY(item.getY() + temp);

    super.y = f;
  }
  
  public boolean isup = true;

  public char orientation = 'v';

  public List<sprite> items = new ArrayList();
  public List<sprite> additional = new ArrayList();

  List<sprite> baseitems ;
  int lastitem = 0;

  public container(List<sprite> consts, char orient, float x, float y, float width, float height)
  {
    super(x, y, width, height);

    this.orientation = orient;
    this.baseitems = consts;
  }

  public void draw()
  {
    for (sprite i: items)
      i.draw();
  }

  public void update()
  {    
    if (orientation == 'v')
    { 
      float inx = getX();
      float iny = getY();

      for (int i = 0; i < items.size();i++)
        if (isup ? (this.getY() + this.getHeight()) < items.get(i).getY() : (this.getY()) > items.get(i).getY())
          this.items.remove(i--);
          
      for (int i = 0; i < psx.arrMovable.size();i++)
        if (psx.arrMovable.get(i).getClass() != spriteConst.class && (isup ? (this.getY() + this.getHeight()) < psx.arrMovable.get(i).getY() : (this.getY()) > psx.arrMovable.get(i).getY()))
          psx.arrMovable.remove(i--);

      while (lib.getHeight(items) < this.getHeight())
      {
        sprite sp = baseitems.get(lastitem++ % baseitems.size());

        sp.setX(inx);
        sp.setY(isup ? lib.getMinY(items) - sp.getHeight() : lib.getMaxY(items) + sp.getHeight());

        this.items.add(0, sp.clone());
      }

      lib.thrustit(this, items);
      lib.thrustit(this, additional);
    }
    else print("this is not supported");

    super.process('x');
    super.process('y');
  }

  public void moveitems(float len)
  {
    if (len != 0) puan = puan +(isup ? 1 : -1) ;

    for (sprite item : items)
      item.setY(item.getY() + (isup ? len : - len));

    for (sprite item : additional)
      if (isup && item.getClass() == spriteConst.class)
      {
        item.setY(item.getY() + len);
        if ((this.getHeight() / 3) > item.getY())
          moveitems(0.5);
      }
  }

  public sprite clone()
  {
    return this;
  }
}

