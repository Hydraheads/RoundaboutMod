package net.hydra.jojomod.dynamic_dimensions;

public class DimensionData {

    public long seed;
    public int border;
    public boolean generated;
    public DimensionData(long seed, int border, boolean generated){
        this.seed = seed;
        this.border = border;
        this.generated = generated;
    }
}
