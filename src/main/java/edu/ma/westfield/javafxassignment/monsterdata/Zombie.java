package edu.ma.westfield.javafxassignment.monsterdata;

import java.time.LocalDate;

public class Zombie extends HorrorCharacter
{
    /**
     * The Zombie class extends HorrorCharacter
     * Zombies can attack and flee
     * They are vulnerable to fire and holy light
     */
    public Zombie(String name, int health, LocalDate dateOfRebirth)
    {
        super(name, health, new Vulnerability[]{
            Vulnerability.FIRE,
            Vulnerability.HOLY_LIGHT
    },dateOfRebirth);
    }

    /**
     * Performs a basic attack
     */
    @Override
    public void attack()
    {
        System.out.println(super.getName() + " chomps the flesh off of your arm!");
    }

    /**
     * Performs the flee action
     */
    @Override
    public void flee()
    {
        System.out.println(super.getName() + " got scared and limped away!");
    }
}