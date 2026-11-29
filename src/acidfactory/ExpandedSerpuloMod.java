package acidfactory;

import mindustry.mod.Mod;
import mindustry.world.Block;

public class ExpandedSerpuloMod extends Mod {

    public static Block selectiveWasteIncinerator;
    public static Block wasteIncinerator;
    public static Block pyratiteIncinerator;
    public static Block electricIncinerator;
    public static Block slaggingIncinerator;
    public static Block explosiveWall;
    public static Block explosiveBarricade;
    public static Block arsonist;

    @Override
    public void loadContent() {
        selectiveWasteIncinerator = new SelectiveWasteIncinerator("selective-waste-incinerator");
        wasteIncinerator = new WasteIncinerator("waste-incinerator");
        electricIncinerator = new ElectricIncinerator("electric-incinerator");
        slaggingIncinerator = new SlaggingIncinerator("slagging-incinerator");

        explosiveWall = new ExplosiveWall("explosive-wall") {{
            size = 1;
            health = 600;
        }};

        explosiveBarricade = new ExplosiveWall("explosive-barricade") {{
            size = 2;
            health = 2400;
        }};

        arsonist = new ArsonistTurret("arsonist");
    }
}
