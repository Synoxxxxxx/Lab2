package org.example.moves.special;

import ru.ifmo.se.pokemon.*;

public class MudSlap extends SpecialMove{
    public MudSlap()  {
        super(Type.GROUND, 20, 100);
    }

    @Override
    protected void applyOppEffects(Pokemon p){
        p.addEffect(new Effect().stat(Stat.ACCURACY, -1));
    }

    @Override
    protected String describe() {
        return ("сбрасывает грязь в лицо цели, понижая точность");
    }
}

