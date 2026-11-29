package acidfactory;

import arc.math.Mathf;
import arc.scene.ui.layout.Table;
import mindustry.content.Fx;
import mindustry.gen.Building;
import mindustry.type.Item;
import mindustry.world.Block;

public class ElectricIncinerator extends Block {

    public ElectricIncinerator(String name) {
        super(name);
        size = 3;
        hasItems = true;
        hasPower = true;
        update = true;
        
        consumePower(250f / 60f);
    }

    public class ElectricIncineratorBuild extends Building {
        
        @Override
        public boolean acceptItem(Building source, Item item) {
            return power.status > 0;
        }

        @Override
        public void handleItem(Building source, Item item) {
            Fx.lightning.at(x + Mathf.range(6f), y + Mathf.range(6f));
            Fx.smoke.at(x + Mathf.range(6f), y + Mathf.range(6f));
        }

        @Override
        public void buildConfiguration(Table table) {
            super.buildConfiguration(table);
        }
    }
}
