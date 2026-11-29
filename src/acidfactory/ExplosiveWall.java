package acidfactory;

import mindustry.world.blocks.defense.Wall;
import mindustry.gen.Bullet;
import mindustry.entities.Effect;
import arc.graphics.Color;
import mindustry.entities.Damage;
import mindustry.entities.Units;
import mindustry.entities.effect.MultiEffect;
import mindustry.entities.effect.ParticleEffect;
import mindustry.Vars;

public class ExplosiveWall extends Wall {
    public float damageOnHit = 60f;
    public float damageOnDestroy = 500f;

    public static Effect customRedHit;
    public static Effect customRedDestroy;
    public static Effect bigRedHit;
    public static Effect bigRedDestroy;

    static {
        customRedHit = new MultiEffect(
            new ParticleEffect() {{
                line = true;
                particles = 24;
                lifetime = 20f;
                length = 32f;
                strokeFrom = 3f;
                strokeTo = 0f;
                colorFrom = Color.valueOf("ff1111");
                colorTo = Color.valueOf("880000");
            }},
            new ParticleEffect() {{
                particles = 15;
                lifetime = 18f;
                length = 24f;
                sizeFrom = 4f;
                sizeTo = 0f;
                colorFrom = Color.valueOf("ff4444");
                colorTo = Color.valueOf("220000");
            }}
        );

        bigRedHit = new MultiEffect(
            new ParticleEffect() {{
                line = true;
                particles = 35;
                lifetime = 20f;
                length = 36f;
                strokeFrom = 4f;
                strokeTo = 0f;
                colorFrom = Color.valueOf("ff1111");
                colorTo = Color.valueOf("aa0000");
            }},
            new ParticleEffect() {{
                particles = 20;
                lifetime = 18f;
                length = 26f;
                sizeFrom = 5.5f;
                sizeTo = 0f;
                colorFrom = Color.valueOf("ff5555");
                colorTo = Color.valueOf("330000");
            }}
        );

        customRedDestroy = new MultiEffect(
            new ParticleEffect() {{
                line = true;
                particles = 45;
                lifetime = 50f;
                length = 75f;
                strokeFrom = 5f;
                strokeTo = 0f;
                colorFrom = Color.valueOf("ff0000");
                colorTo = Color.valueOf("440000");
            }},
            new ParticleEffect() {{
                particles = 35;
                lifetime = 45f;
                length = 65f;
                sizeFrom = 9f;
                sizeTo = 0f;
                colorFrom = Color.valueOf("ff3333");
                colorTo = Color.valueOf("220000");
            }},
            new ParticleEffect() {{
                particles = 20;
                lifetime = 40f;
                length = 50f;
                sizeFrom = 6f;
                sizeTo = 0f;
                colorFrom = Color.valueOf("ffaa66");
                colorTo = Color.valueOf("550000");
            }}
        );

        bigRedDestroy = new MultiEffect(
            new ParticleEffect() {{
                line = true;
                particles = 65;
                lifetime = 50f;
                length = 60f;
                strokeFrom = 6.5f;
                strokeTo = 0f;
                colorFrom = Color.valueOf("ff0000");
                colorTo = Color.valueOf("550000");
            }},
            new ParticleEffect() {{
                particles = 50;
                lifetime = 45f;
                length = 50f;
                sizeFrom = 12f;
                sizeTo = 0f;
                colorFrom = Color.valueOf("ff2222");
                colorTo = Color.valueOf("220000");
            }},
            new ParticleEffect() {{
                particles = 40;
                lifetime = 60f;
                length = 45f;
                sizeFrom = 8f;
                sizeTo = 2f;
                colorFrom = Color.valueOf("ff6644");
                colorTo = Color.valueOf("441111");
            }},
            new ParticleEffect() {{
                particles = 1;
                lifetime = 35f;
                length = 0.1f;
                sizeFrom = 0f;
                sizeTo = 45f;
                colorFrom = Color.valueOf("ff3333");
                colorTo = Color.valueOf("000000");
            }}
        );
    }

    public ExplosiveWall(String name) {
        super(name);
        update = true;
    }

    public class ExplosiveWallBuild extends WallBuild {
        @Override
        public boolean collision(Bullet bullet) {
            boolean result = super.collision(bullet);
            
            if (health > 0 && bullet != null && bullet.team != team) {
                float currentX = this.x;
                float currentY = this.y;
                
                float calculatedRange = (size == 2 ? 6.0f : 6.5f) * Vars.tilesize;
                float calculatedDamage = damageOnHit * (size == 2 ? 2.0f : 1.0f);
                
                Damage.damage(team, currentX, currentY, calculatedRange, calculatedDamage, true, true);
                
                Units.nearbyEnemies(team, currentX, currentY, calculatedRange, unit -> {
                    unit.damage(calculatedDamage);
                });
                
                if (size == 2) {
                    bigRedHit.at(currentX, currentY);
                } else {
                    customRedHit.at(currentX, currentY);
                }
            }
            
            return result;
        }

        @Override
        public void onDestroyed() {
            super.onDestroyed();
            float currentX = this.x;
            float currentY = this.y;
            
            float calculatedRange = (size == 2 ? 10.0f : 15.0f) * Vars.tilesize;
            float calculatedDamage = damageOnDestroy * (size == 2 ? 2.5f : 1.0f);
            
            Damage.damage(team, currentX, currentY, calculatedRange, calculatedDamage, true, true);
            
            Units.nearbyEnemies(team, currentX, currentY, calculatedRange, unit -> {
                unit.damage(calculatedDamage);
            });
            
            if (size == 2) {
                bigRedDestroy.at(currentX, currentY);
            } else {
                customRedDestroy.at(currentX, currentY);
            }
        }
    }
}
