package acidfactory;

import arc.Core;
import arc.graphics.Color;
import arc.graphics.g2d.Draw;
import arc.graphics.g2d.TextureRegion;
import arc.math.Interp;
import mindustry.content.Fx;
import mindustry.content.Liquids;
import mindustry.content.StatusEffects;
import mindustry.entities.bullet.BulletType;
import mindustry.entities.effect.ParticleEffect;
import mindustry.entities.pattern.ShootSpread;
import mindustry.gen.Building;
import mindustry.type.Liquid;
import mindustry.world.blocks.defense.turrets.Turret;
import mindustry.world.consumers.ConsumeLiquid;

public class ArsonistTurret extends Turret {
    public float oilPerSecond = 30f;
    public float slagPerSecond = 30f;
    public TextureRegion liquidRegion;
    public BulletType shootType;

    public ArsonistTurret(String name) {
        super(name);
        size = 3;
        health = 2400;
        range = 175f;
        reload = 4f;
        recoil = 1.2f;
        rotateSpeed = 3.8f;
        inaccuracy = 10f;
        hasLiquids = true;
        hasPower = true;
        liquidCapacity = 80f;
        targetAir = true;
        targetGround = true;

        shoot = new ShootSpread(3, 4f);

        consumePower(10f);
        consume(new ConsumeLiquid(Liquids.oil, oilPerSecond / 60f));
        consume(new ConsumeLiquid(Liquids.slag, slagPerSecond / 60f));

        shootType = new BulletType(7.5f, 28f) {{
            lifetime = 24f;
            pierce = true;
            pierceBuilding = true;
            collidesAir = true;
            collidesGround = true;
            status = StatusEffects.melting;
            statusDuration = 480f;
            makeFire = true;
            hittable = false;
            reflectable = false;
            absorbable = false;
            hitSize = 14f;

            shootEffect = new ParticleEffect() {{
                particles = 16;
                sizeFrom = 9f;
                sizeTo = 0f;
                length = 175f;
                lifetime = 24f;
                interp = Interp.pow2Out;
                colorFrom = Color.valueOf("fff2a6");
                colorTo = Color.valueOf("ff4400");
                cone = 13f;
            }};

            smokeEffect = Fx.fireSmoke;
            hitEffect = Fx.fire;
            despawnEffect = Fx.none;
        }};
    }

    @Override
    public void load() {
        super.load();
        liquidRegion = Core.atlas.find(name + "-liquid");
    }

    public class ArsonistBuild extends TurretBuild {
        @Override
        public boolean acceptLiquid(Building source, Liquid liquid) {
            return (liquid == Liquids.oil || liquid == Liquids.slag) && liquids.get(liquid) < liquidCapacity;
        }

        @Override
        public void updateTile() {
            if (isShooting() && hasAmmo()) {
                consume();
            }
            super.updateTile();
        }

        @Override
        public boolean shouldConsume() {
            return isShooting() && hasAmmo();
        }

        @Override
        public void draw() {
            super.draw();
            if (liquidRegion.found()) {
                float oilRatio = liquids.get(Liquids.oil) / liquidCapacity;
                float slagRatio = liquids.get(Liquids.slag) / liquidCapacity;
                float totalFill = Math.max(oilRatio, slagRatio);

                if (totalFill > 0.01f) {
                    Draw.color();
                    Draw.alpha(totalFill);
                    Draw.rect(liquidRegion, x + recoilOffset.x, y + recoilOffset.y, drawrot());
                    Draw.reset();
                }
            }
        }

        @Override
        public boolean hasAmmo() {
            return power != null && power.status > 0.01f &&
                   liquids.get(Liquids.oil) >= 0.5f &&
                   liquids.get(Liquids.slag) >= 0.5f;
        }

        @Override
        public BulletType peekAmmo() {
            return shootType;
        }

        @Override
        public BulletType useAmmo() {
            return shootType;
        }
    }
}
