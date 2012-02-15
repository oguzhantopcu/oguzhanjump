abstract class sprite implements Cloneable
{
  public sprite(float x, float y, float w, float h)
  {
    this.x = x;
    this.y = y;
    this.width = w;
    this.height = h;

    vely = velx = 0;

    col = 255;
  }
  
  public String tag;

  public float velx;
  public float vely;

  public float bounce = 1;
  public boolean canfraction = true;

  public color col;

  boolean visible;
  private float x;
  private float y;
  private float width;
  private float height;

  public float getX() { 
    return x;
  }

  public void setX(float x) {    
    this.x = x;
  }

  public float getY() {
    return y;
  }

  public void setY(float y)
  {
    this.y = y;
  }
  public float getWidth()
  {
    return width;
  }

  public void setWidth(float y)
  {
    this.width = width;
  }

  public float getHeight()
  {
    return this.height;
  }

  public void setHeight(float x)
  {
    this.x = height;
  }

  public float nextx()
  {
    return x + velx;
  }

  public float nexty()
  {
    return y + vely;
  }

  public boolean iscollisioned(sprite sp)
  {
    return lib.iscollisioned(sp, this);
  }

  public boolean iscollisionedx(sprite sp)
  {
    return lib.iscolx(this, sp);
  }

  public boolean iscollisionedy(sprite sp)
  {
    return lib.iscoly(this, sp);
  }
  
  public void notifycollisionedx(sprite sp)
  {
    
  }
  
  public void notifycollisionedy(sprite sp)
  {
    
  }

  public void process(char dimension)
  {
    if (dimension == 'x') x = nextx();
    else if (dimension == 'y') y = nexty();
  }

  abstract void draw();

  abstract sprite clone();
}

