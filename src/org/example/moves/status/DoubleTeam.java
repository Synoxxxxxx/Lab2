package org.example.moves.status;

import ru.ifmo.se.pokemon.*;
public class DoubleTeam extends StatusMove{

    public DoubleTeam() {super(Type.NORMAL, Double.NaN, Double.NaN);
    }

    @Override
    protected void applySelfEffects(Pokemon self) {
        self.addEffect(new Effect().stat(Stat.EVASION, +1));
    }
    @Override
    protected String describe() {
        return ("повышает уклонение пользователья на 1 уровень");
    }

}
