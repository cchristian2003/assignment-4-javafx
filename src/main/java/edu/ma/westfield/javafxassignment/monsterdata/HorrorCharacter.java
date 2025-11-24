package edu.ma.westfield.javafxassignment.monsterdata;

import java.time.LocalDate;

/**
 * The HorrorCharacter class is an abstract class that provides attributes (name, health, vulnerabilities)
 * and common methods/actions (attack, flee) that following "monsters" can perform.
 */

public abstract class HorrorCharacter
{
    private String name;
    private int health;
    private Vulnerability[] vulnerabilities;
    private LocalDate dateOfRebirth;

    /**
     * Constructs a new HorrorCharacter
     * @param name              name of the monster
     * @param health            the amount of health that the monster possesses
     * @param vulnerabilities   the array of vulnerabilities that affect this monster
     */

    public HorrorCharacter(String name, int health, Vulnerability[] vulnerabilities, LocalDate dateOfRebirth)
    {
        this.name = name;
        this.health = health;
        this.vulnerabilities = vulnerabilities;
        this.dateOfRebirth = dateOfRebirth;
    }

    /**
     * Performs a basic attack,
     * this will be overridden by subclasses and assigned unique functionality
     */
    void attack(){}

    /**
     * Performs the flee action,
     * this will be overridden by subclasses and assigned unique functionality
     */
    void flee(){}

    /**
     * Returns the vulnerabilities of this monster
     * @return an array of vulnerabilities
     */
    public Vulnerability[] getVulnerabilities()
    {
        return vulnerabilities;
    }

    /**
     * Returns the name of the monster
     * @return name of the monster
     */
    public String getName() {
        return name;
    }

    /**
     * Updates the monster's name
     * @param name new name for the monster
     */
    public void setName(String name)
    {
        this.name = name;
    }

    /**
     * Return the health value of the monster
     * @return the health value of this monster
     */
    public int getHealth()
    {
        return health;
    }

    /**
     * Updates health value of monster,
     * cannot be below 0
     * @param health new health of monster
     */
    public void setHealth(int health)
    {
        if(health > 0)
            this.health = health;
    }

    /**
     * Sets the vulnerabilities of this monster
     * @param vulnerabilities an array of Vunerability enums
     */
    public void setVulnerabilities(Vulnerability[] vulnerabilities)
    {
        this.vulnerabilities = vulnerabilities;
    }

    @Override
    public String toString()
    {
        return (getName() + " (" + getClass().getSimpleName() + ") "+"   | HP: " + getHealth() + "   | Date of Rebirth: " + getDateOfRebirth());
    }

    public LocalDate getDateOfRebirth() {
        return dateOfRebirth;
    }

    public void setDateOfRebirth(LocalDate dateOfRebirth) {
        this.dateOfRebirth = dateOfRebirth;
    }
}
