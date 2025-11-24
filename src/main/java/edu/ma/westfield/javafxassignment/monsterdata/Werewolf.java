package edu.ma.westfield.javafxassignment.monsterdata;

import java.time.LocalDate;

/**
 * The Werewolf class extends HorrorCharacter and implements Transformable.
 * Werewolves can attack, flee and transform into an enhanced form which doubles their health
 * They are vulnerable to silver and wolfsbane
 */

public class Werewolf extends HorrorCharacter implements Transformable
{
    /**
     * Determines whether werewolf has transformed or not
     */
    private boolean transformed = false;

    /**
     * Constructs a new Werewolf with a customizable name and health value
     * By default, vulnerabilities are set to silver and wolfsbane
     * @param name   the name of the werewolf
     * @param health the health value of the werewolf
     */
    public Werewolf(String name, int health, LocalDate dateOfRebirth)
    {
        super(name, health, new Vulnerability[]{
            Vulnerability.SILVER,
            Vulnerability.WOLFSBANE
    }, dateOfRebirth);
    }

    /**
     * Transforms the werewolf into it's enhanced form (Alpha Werewolf)
     * Doubles its current health and sets transformed to true
     */
    @Override
    public void transform()
    {
        System.out.println(super.getName() + " transforms into an Alpha Werewolf and doubles it's health!");
        super.setHealth(super.getHealth() * 2);
        transformed = true;
    }

    /**
     * Performs a basic attack
     * The attack changes based on the transformation status of the werewolf
     */
    @Override
    public void attack()
    {
        if(transformed)
            System.out.println(super.getName() + " impales you with it's ginormous claws!");
        else
            System.out.println(super.getName() + " swipes at you with it's claws!");
    }

    /**
     * Performs the flee action
     */
    @Override
    public void flee()
    {
        System.out.println(super.getName() + " got on all fours and scurried away!");
    }
}