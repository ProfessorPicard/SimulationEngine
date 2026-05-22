package Engine.Tiles;

public abstract class TileDefinition {

    public static final byte NONE = 0b00;
    public static final byte SOLID = 0b01;
    public static final byte LIQUID = 0b10;
    public static final byte GAS = 0b11;

    protected byte id;
    protected String name;
    protected int textureId;

    protected boolean usesGravity;

    protected byte matterType;

    protected int cellColour;

    //Tile Thermal Properties
    protected float thermalConductivity;

    //Tile Physical Properties
    protected float hardness;

}
