import ddf.minim.*;
import ddf.minim.signals.*;
import ddf.minim.analysis.*;
import ddf.minim.effects.*;

//global variables
float width = 340;
float height = 640;

Minim minim;

gameplay game;
mainmenu menu;
restartmenu fail;

sprite currentscreen;

//funcs
void setup()
{
  loadAssets();
  size((int)width, (int)height);
  game = new gameplay();
  fail = new restartmenu();
  
  currentscreen = menu = new mainmenu();
}

void draw()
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

