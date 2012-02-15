public class enginePhysic
{
  public float DEFAULT_GRAVITY = 0.5;
  public float DEFAULT_AIRFRACTION = 0.950;

  public float gravity;
  public float airfraction;

  List<sprite> arrEnvironment;
  List<sprite> arrMovable;

  public enginePhysic(ArrayList env, ArrayList mov)
  {
    this.arrEnvironment= env;
    this.arrMovable = mov;

    this.airfraction = DEFAULT_AIRFRACTION;
    this.gravity = DEFAULT_GRAVITY;
  }

  public sprite iscollisioned(sprite it, char d)
  {
    for (sprite i: arrEnvironment)
      if ((d == 'x' && i.iscollisionedx(it)) || (d == 'y' && i.iscollisionedy(it)))
        return i;

    for (sprite i: arrMovable)
      if (i != it && ((d == 'x' && i.iscollisionedx(it)) || (d == 'y' && i.iscollisionedy(it))))
        return i;

    return null;
  }

  public void update()
  {
    //gravity
    for (sprite i: arrMovable)
      i.vely += this.gravity;
    //movement

    sprite spx;
    List<sprite> tempMovable = new ArrayList();
    tempMovable.addAll(arrMovable);

    for (int i = 0; i <  tempMovable.size(); i++)
    { 
      if (null != (spx = iscollisioned(tempMovable.get(i), 'y'))) {
        tempMovable.get(i).vely *= (tempMovable.get(i).bounce);
        spx.notifycollisionedy(tempMovable.get(i));
      }

      if (null != (spx = iscollisioned(tempMovable.get(i), 'x'))) {
        tempMovable.get(i).velx *= tempMovable.get(i).bounce;
        spx.notifycollisionedx(tempMovable.get(i));
      }

      if (tempMovable.get(i).canfraction)
      {
        tempMovable.get(i).velx *= airfraction;
        tempMovable.get(i).vely *= airfraction;
      }

      tempMovable.get(i).process('x');
      tempMovable.get(i).process('y');
    }
    
    tempMovable.clear();
  }

  public void draw()
  {
    for (sprite i: arrMovable)  
      i.draw();

    for (sprite i: arrEnvironment)  
      i.draw();
  }
}

