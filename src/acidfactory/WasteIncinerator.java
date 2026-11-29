package acidfactory;

import arc.math.Mathf;
import arc.scene.ui.layout.Table;
import mindustry.content.Fx;
import mindustry.gen.Building;
import mindustry.type.Item;
import mindustry.world.Block;

public class WasteIncinerator extends Block {

    public WasteIncinerator(String name) {
        super(name);
        size = 2;
        hasItems = true;
        hasLiquids = false;
        hasPower = true;
        update = true;
        consumePower(70f / 60f);
    }

    public class WasteIncineratorBuild extends Building {
        
        @Override
        public boolean acceptItem(Building source, Item item) {
            return efficiency > 0f;
        }

        @Override
        public void handleItem(Building source, Item item) {
            Fx.fire.at(x + Mathf.range(4f), y + Mathf.range(4f));
        }

        @Override
        public void buildConfiguration(Table table) {
            super.buildConfiguration(table);
        }
    }
}
