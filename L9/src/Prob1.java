abstract class Hero{
    abstract void execute(BadLuck bl);
}

class Warrior extends Hero{
    public void execute(BadLuck bl){
    }
}

class Ninja extends Hero{
    public void execute(BadLuck bl){

    }
}

class Rogue extends Hero{
    public void execute(BadLuck bl){

    }
}

class StormFire extends BadLuck{
    public void execute(Hero h){

    }
    public void execute(Warrior w){

    }
    public void execute(Ninja n){

    }
    public void execute(Rogue r){

    }
}

class Binding {
    public static void main(String args[]) {
        Hero h1 = new Warrior(), h2 = new Ninja();
        Hero h3 = new Rogue();
        BadLuck bl = new StormFire();
        bl.execute(h1);
        bl.execute(h2);
        bl.execute(h3);
    }
}

abstract class BadLuck {
    abstract void execute(Hero h);
    abstract void execute(Warrior w);
    abstract void execute(Ninja n);
    abstract void execute(Rogue r);
}