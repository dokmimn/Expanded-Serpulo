package acidfactory;

import arc.graphics.g2d.TextureRegion;
import arc.math.Mathf;
import arc.scene.ui.layout.Table;
import mindustry.content.Fx;
import mindustry.gen.Building;
import mindustry.type.Item;
import mindustry.world.blocks.distribution.Sorter;

public class SelectiveWasteIncinerator extends Sorter {

    public SelectiveWasteIncinerator(String name) {
        super(name);
        size = 2;
        configurable = true;
        hasPower = true;
        update = true;
        consumePower(80f / 60f);
    }

    @Override
    public TextureRegion[] icons() {
        return new TextureRegion[]{region};
    }

    @Override
    public void loadIcon() {
        super.loadIcon();
        uiIcon = fullIcon;
    }

    public class SelectiveWasteIncineratorBuild extends SorterBuild {

        public Building findTarget(Item item) {
            for (int i = 0; i < proximity.size; i++) {
                Building nearby = proximity.get(i);
                if (nearby != null && nearby.team == team && nearby.acceptItem(this, item)) {
                    return nearby;
                }
            }
            return null;
        }
        
        @Override
        public boolean acceptItem(Building source, Item item) {
            if (efficiency <= 0f) return false;

            if (item == sortItem) {
                return findTarget(item) != null;
            }
            return true;
        }

        @Override
        public void handleItem(Building source, Item item) {
            if (item == sortItem) {
                Building target = findTarget(item);
                if (target != null) {
                    target.handleItem(this, item);
                } else {
                    Fx.fire.at(x + Mathf.range(4f), y + Mathf.range(4f));
                }
            } else {
                Fx.fire.at(x + Mathf.range(4f), y + Mathf.range(4f));
            }
        }

        @Override
        public void buildConfiguration(Table table) {
            super.buildConfiguration(table);
        }
    }
}
