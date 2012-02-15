static int puan = 0;
int falldown = 3;

container cont;
enginePhysic psx;
ArrayList prot = new ArrayList();
ArrayList movables = new ArrayList();

spriteConst movable;

public class gameplay extends sprite
{
  public gameplay()
  {
    super(0, 0, width, height);
    super.tag = "gameplay";

    prot.add(new spriteRandom(25, 0, width - 50, 13));

    cont = new container(prot, 'v', 25, 0, width - 50, height);
    psx = new enginePhysic((ArrayList)cont.items, movables);

    loadItems();
  }

  public void loadItems()
  {
    movable = new spriteConst(60, -100, 32, 53);
    
    cont.additional.clear();
    cont.items.clear();
    movables.clear();

    maxscore = getMaxScore();
    cont.additional.add(movable);

    cont.update();
    cont.moveitems(height);

    movable.setX(120);
    movable.setY(0);

    movables.add(movable);

    falldown = 3 + (puan = 0);
  }

  public void writeScores()
  {
    fill(255);
    textFont(font);
    text(puan + "/" + (maxscore = (maxscore < puan ? puan : maxscore)), 10, 20);
    text("FallBack x "+ falldown, width - 150, 20);
  }

  public void draw()
  {
    image(back, 0, 0, width, height);
    cont.isup = true;

    if (keyPressed) keyDown();

    //send python
    if ((int)random(lib.getLevel(), 400) == 399)
      for (int i = 0, rand = ((int)random(3547)) % 3 ; i != rand; i++)
      { 
        while (movables.size () > 20)
        {
          int ix = 1;
          if (movables.get(ix).getClass() != spriteConst.class) {
            movables.remove(ix); 
            continue;
          }
          ix++;
        }

        sprite sp;  
        movables.add(sp = new spritePython(random(width), 0, 30, 40));
        cont.additional.add(sp);
        sp.velx = random(-15, 15);
      }

    cont.moveitems(0);
    cont.update();

    psx.update();
    psx.draw();
    //scores
    writeScores();

    if(movable.getY() > this.getY() + this.getHeight())
    //if (!movable.iscollisioned(cont))
    {
      setMaxScore(maxscore);

      loadItems();
      currentscreen = fail;
    }
  }

  public sprite clone()
  {
    return this;
  }
}

