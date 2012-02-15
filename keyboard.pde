void keyDown()
{
  if (key == 'a')
    movable.velx -= 0.8;
  if (key == 'd')
    movable.velx +=0.8;
  if (key == 's')
  {
    if (falldown != 0)
    {
      cont.isup = false;
      cont.moveitems(40);
    }
  }
}

void keyReleased()
{
  if (key == 's' && falldown != 0 && currentscreen.getClass() == gameplay.class)
    falldown--;
}
