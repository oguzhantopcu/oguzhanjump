import processing.core.*; 
import processing.xml.*; 

import ddf.minim.*; 
import ddf.minim.signals.*; 
import ddf.minim.analysis.*; 
import ddf.minim.effects.*; 

import java.applet.*; 
import java.awt.Dimension; 
import java.awt.Frame; 
import java.awt.event.MouseEvent; 
import java.awt.event.KeyEvent; 
import java.awt.event.FocusEvent; 
import java.awt.Image; 
import java.io.*; 
import java.net.*; 
import java.text.*; 
import java.util.*; 
import java.util.zip.*; 
import java.util.regex.*; 

public class sketch_feb01a extends PApplet {






//global variables
float width = 340;
float height = 640;

Minim minim;

gameplay game;
mainmenu menu;
restartmenu fail;

sprite currentscreen;

//funcs
public void setup()
{
  loadAssets();
  size((int)width, (int)height);
  game = new gameplay();
  fail = new restartmenu();
  
  currentscreen = menu = new mainmenu();
}

public void draw()
{
  if (keyPressed)
  {
    switch(key)
    {
      case ' ':
      case '\n':
        currentscreen = game;
    }
  }  
  
  currentscreen.draw();
}

PImage back;
PImage python;
PImage pythonfalse;
PImage rabbit;
PImage rabbitjump;
PImage pythonimage;
PImage carrot;
PImage mainmenu;
PImage failmenu;
PImage diken;
PImage rabbitdiken;

AudioSample scream;
AudioSample in;

PFont font;

public void loadAssets()
{
  carrot = loadImage("carrot.png");
  back   = loadImage("bg.png");
  python = loadImage("yer.png");
  pythonfalse = loadImage("yerkirik.png");
  rabbit = loadImage("rabbit.png");
  rabbitjump = loadImage("rabbitjump.png");
  pythonimage = loadImage("pythonsnake.png");
  mainmenu = loadImage("mainmenu.png");
  failmenu = loadImage("failbunny.png");
  diken = loadImage("diken.png");
  rabbitdiken = loadImage("rabbitpert.png");
  
  font = loadFont("Andy-Bold-25.vlw");

  minim = new Minim(this);
  in = minim.loadSample("sound.wav");
  scream = minim.loadSample("nemesis1.wav");
}
 
public class enginePhysic
{
  public float DEFAULT_GRAVITY = 0.5f;
  public float DEFAULT_AIRFRACTION = 0.950f;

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

public void keyDown()
{
  if (key == 'a')
    movable.velx -= 0.8f;
  if (key == 'd')
    movable.velx +=0.8f;
  if (key == 's')
  {
    if (falldown != 0)
    {
      cont.isup = false;
      cont.moveitems(40);
    }
  }
}

public void keyReleased()
{
  if (key == 's' && falldown != 0 && currentscreen.getClass() == gameplay.class)
    falldown--;
}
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

public boolean getRandomVisible()
{
  boolean deger;
  if (deger = lastvisible-- == 0)
    lastvisible = (int)random( minnonvisible,maxnonvisible);

  return deger;
}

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
public int score = 0;
public int maxscore;
public String scoretxt = "score.txt";

public int getMaxScore()
{
 /* try
  {
    maxscore = Integer.parseInt(loadStrings(scoretxt)[0]);
  }
  catch (Exception ex) {
    setMaxScore(0); 
    getMaxScore();
  }

  return maxscore;*/
  return 0;
}

public void setMaxScore(int score)
{
  /*
  saveStrings(scoretxt, new String[] {
    maxscore + ""
  }
  );*/
}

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
          moveitems(0.5f);
      }
  }

  public sprite clone()
  {
    return this;
  }
}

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

  public int col;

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

  public abstract void draw();

  public abstract sprite clone();
}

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

  static public void main(String args[]) {
    PApplet.main(new String[] { "--bgcolor=#F0F0F0", "sketch_feb01a" });
  }
}
