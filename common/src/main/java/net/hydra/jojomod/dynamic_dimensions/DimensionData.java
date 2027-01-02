package net.hydra.jojomod.dynamic_dimensions;

public class DimensionData {

    public long seed;
    public int border;
    public boolean generated;
    public String prefix;
    public DimensionData(long seed, int border, boolean generated, String prefix){
        this.seed = seed;
        this.border = border;
        this.generated = generated;
        this.prefix = prefix;
    }
}
