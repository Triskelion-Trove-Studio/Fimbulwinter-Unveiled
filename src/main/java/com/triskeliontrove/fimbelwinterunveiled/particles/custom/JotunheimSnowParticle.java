package com.triskeliontrove.fimbelwinterunveiled.particles.custom;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.util.RandomSource;

public class JotunheimSnowParticle extends FallingParticle {

    public JotunheimSnowParticle(ClientLevel level, double x, double y, double z, TextureAtlasSprite sprite, float fallAcceleration, float sideAcceleration, boolean swirl, boolean flowAway, float scale, float startVelocity) {
        super(level, x, y, z, sprite, fallAcceleration, sideAcceleration, swirl, flowAway, scale, startVelocity);

        if (!this.level.canSeeSky(BlockPos.containing(this.getPos()))){
            this.remove();
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.setAlpha(1.0f);
    }

    public static class JotunheimSnowProvider implements ParticleProvider<SimpleParticleType> {
        private final SpriteSet sprites;

        public JotunheimSnowProvider(SpriteSet sprites) {
            this.sprites = sprites;
        }

        public Particle createParticle(SimpleParticleType options, ClientLevel level, double x, double y, double z, double xAux, double yAux, double zAux, RandomSource random) {
            JotunheimSnowParticle particle =  new JotunheimSnowParticle(level, x, y, z, this.sprites.get(random), 0.25F, 2.0F, false, true, 1.0F, 0.0F);
            particle.setAlpha(0.0f);
            return particle;
        }
    }
}
