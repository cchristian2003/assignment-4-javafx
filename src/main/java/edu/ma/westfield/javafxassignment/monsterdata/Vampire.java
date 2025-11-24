package edu.ma.westfield.javafxassignment.monsterdata;

import java.time.LocalDate;

/**
 * The Vampire class extends HorrorCharacter and implements Transformable.
 * Vampires can attack, flee and transform into an enhanced form which doubles their health
 * They are vulnerable to garlic and sunlight
 */

public class Vampire extends HorrorCharacter implements Transformable
{
    /**
     * Determines whether vampire has transformed or not
     */
    private boolean transformed = false;

    /**
     * Constructs a new Vampire with a customizable name and health value
     * By default, vulnerabilities are set to garlic and sunlight
     * @param name   the name of the vampire
     * @param health the health value of the vampire
     */
    public Vampire(String name, int health, LocalDate dateOfRebirth)
    {
        super(name, health, new Vulnerability[]{
            Vulnerability.GARLIC,
            Vulnerability.SUNLIGHT
    }, dateOfRebirth);
    }

    /**
     * Transforms the vampire into it's enhanced form (King Vampire)
     * Doubles its current health and sets transformed to true
     */
    @Override
    public void transform()
    {
        System.out.println(super.getName() + " transforms into a King Vampire and doubles it's health!");
        super.setHealth(super.getHealth() * 2);
        transformed = true;
    }

    /**
     * Performs a basic attack
     * The attack changes based on the transformation status of the vampire
     */
    @Override
    public void attack()
    {
        if(transformed)
            System.out.println(super.getName() + " lunges at you, sucking every vessel in your body dry of blood!");
        else
            System.out.println(super.getName() + " bites your neck, draining your blood!!");
    }

    /**
     * Performs the flee action
     */
    @Override
    public void flee()
    {
        System.out.println(super.getName() + " turned into a bat and flew away!");
    }

}