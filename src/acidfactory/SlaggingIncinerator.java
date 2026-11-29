package acidfactory;

import arc.math.Mathf;
import arc.scene.ui.layout.Table;
import mindustry.content.Fx;
import mindustry.content.Liquids;
import mindustry.gen.Building;
import mindustry.type.Item;
import mindustry.world.Block;

public class SlaggingIncinerator extends Block {

    public SlaggingIncinerator(String name) {
        super(name);
        size = 3;
        hasItems = true;
        hasLiquids = true;
        update = true;
        liquidCapacity = 30f;
        
        consumeLiquid(Liquids.slag, 7.5f / 60f);
    }

    public class SlaggingIncineratorBuild extends Building {
        
        @Override
        public boolean acceptItem(Building source, Item item) {
            return liquids.get(Liquids.slag) > 0f;
        }

        @Override
        public void handleItem(Building source, Item item) {
            Fx.fire.at(x + Mathf.range(6f), y + Mathf.range(6f));
            Fx.lava.at(x + Mathf.range(5f), y + Mathf.range(5f));
        }

        @Override
        public void buildConfiguration(Table table) {
            super.buildConfiguration(table);
        }
    }
}
