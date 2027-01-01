package net.hydra.jojomod.event;

public class TimeAcceleratingInstance {

    /**
     * The id component of the user.
     */

    public int id;

    /**
     * The x component of the vector.
     */
    public double x;
    /**
     * The y component of the vector.
     */
    public double y;
    /**
     * The z component of the vector.
     */
    public double z;
    /**
     * The range component of the vector.
     */
    public double range;

    public int type;


    public TimeAcceleratingInstance(int id, double x, double y, double z, double range, int type){
        this.id = id;
        this.x = x;
        this.y = y;
        this.z = z;
        this.range = range;

        this.type = type;
    }
}
