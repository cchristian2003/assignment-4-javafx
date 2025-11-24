package edu.ma.westfield.javafxassignment.monsterdata;

/**
 * The Transformable interface allows for the capability for
 * HorrorCharacters to transform into an enhanced form
 */
public interface Transformable
{
    /**
     * Transforms any implementing HorrorCharacter into an enhanced form,
     * this will be overridden by implementing classes and assigned unique functionality
     */
    void transform();
}
