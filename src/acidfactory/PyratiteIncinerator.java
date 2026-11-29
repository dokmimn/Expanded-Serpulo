package acidfactory;

import arc.math.Mathf;
import arc.scene.ui.layout.Table;
import mindustry.content.Fx;
import mindustry.content.Items;
import mindustry.gen.Building;
import mindustry.type.Item;
import mindustry.world.blocks.production.GenericCrafter;
import mindustry.type.ItemStack;

public class PyratiteIncinerator extends GenericCrafter {

    public PyratiteIncinerator(String name) {
        super(name);
        hasItems = true;
        update = true;
        craftTime = 300f;
        buildType = PyratiteIncineratorBuild::new;
        
        consumeItems(ItemStack.with(Items.pyratite, 1));
    }

    public class PyratiteIncineratorBuild extends GenericCrafterBuild {

        @Override
        public boolean acceptItem(Building source, Item item) {
            if (item == Items.pyratite) {
                return items.get(Items.pyratite) < itemCapacity && source != this;
            }
            return efficiency > 0;
        }

        @Override
        public void handleItem(Building source, Item item) {
            if (item == Items.pyratite) {
                super.handleItem(source, item);
                return;
            }

            if (efficiency > 0) {
                Fx.fire.at(x + Mathf.range(6f), y + Mathf.range(6f));
            }
        }

        @Override
        public void buildConfiguration(Table table) {
            super.buildConfiguration(table);
        }
    }
}
