package dev.skincosmetics;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.PlayerModel;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.RenderLayer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;

import java.util.Locale;

public class CosmeticLayer extends RenderLayer<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> {
    private static final ResourceLocation WHITE =
            ResourceLocation.fromNamespaceAndPath(SkinCosmetics.ID, "textures/white.png");

    public CosmeticLayer(RenderLayerParent<AbstractClientPlayer, PlayerModel<AbstractClientPlayer>> parent) {
        super(parent);
    }

    @Override
    public void render(PoseStack pose, MultiBufferSource buffers, int light, AbstractClientPlayer player,
                       float limbSwing, float limbSwingAmount, float partialTick, float age, float headYaw, float headPitch) {
        Config c = SkinCosmetics.CONFIG.getConfig();
        // only your own character
        if (!c.enabled || player != Minecraft.getInstance().player || player.isInvisible()) return;

        VertexConsumer out = buffers.getBuffer(RenderType.entityCutoutNoCull(WHITE));

        if (c.bandana) draw("bandana", c.bandanaColor, c, pose, out, light, age);
        if (c.headwear != Config.Headwear.NONE) draw(name(c.headwear), c.accessoryColor, c, pose, out, light, age);
        if (c.glasses) draw("glasses", c.accessoryColor, c, pose, out, light, age);
        // wings are hidden while an elytra is worn
        boolean elytra = player.getItemBySlot(net.minecraft.world.entity.EquipmentSlot.CHEST)
                .is(net.minecraft.world.item.Items.ELYTRA);
        if (c.wings != Config.Wings.NONE && !elytra) draw(name(c.wings), c.wingColor, c, pose, out, light, age);
        if (c.pet != Config.Pet.NONE) draw(name(c.pet), c.accessoryColor, c, pose, out, light, age);
        if (c.scarf) draw("scarf", c.accessoryColor, c, pose, out, light, age);
        if (c.backpack) draw("backpack", c.accessoryColor, c, pose, out, light, age);
        if (c.sword) draw("sword", c.accessoryColor, c, pose, out, light, age);
        if (c.tail) draw("tail", c.accessoryColor, c, pose, out, light, age);
    }

    private static String name(Enum<?> value) {
        return value.name().toLowerCase(Locale.ROOT);
    }

    private void draw(String name, Config.Color color, Config c, PoseStack pose, VertexConsumer out, int light, float age) {
        Parts.Part part = Parts.get(name);
        if (part == null) return;
        boolean isWings = name.endsWith("_wings");
        boolean isPet = c.pet != Config.Pet.NONE && name.equals(name(c.pet));

        pose.pushPose();
        if (part.head()) getParentModel().head.translateAndRotate(pose);
        else getParentModel().body.translateAndRotate(pose);

        // pet shapes are built on the left shoulder; move them across for the right one
        if (isPet && c.petSide == Config.Side.RIGHT) pose.translate(-12.4f / 16, 0, 0);
        if (isPet) pose.translate(0, (float) Math.sin(age * 0.12f) * 0.15f / 16, 0);

        float scale = !isWings ? 1f : switch (c.wingSize) {
            case SMALL -> 0.7f;
            case NORMAL -> 1f;
            case BIG -> 1.3f;
        };

        for (Parts.Box box : part.boxes()) {
            pose.pushPose();
            if (isWings) {
                // grow and flap around the point where the wing joins the back
                float hx = box.side() / 16f, hy = 1f / 16, hz = 3f / 16;
                pose.translate(hx, hy, hz);
                if (c.flap) pose.mulPose(Axis.YP.rotationDegrees(box.side() * -(float) ((Math.sin(age * 0.15f) + 1) * 12)));
                pose.scale(scale, scale, scale);
                pose.translate(-hx, -hy, -hz);
            }
            int rgb = switch (box.color()) {
                case "main" -> color.rgb;
                case "dark" -> ((color.rgb & 0xFEFEFE) >> 1) + 0x101010;
                default -> Integer.parseInt(box.color().substring(1), 16);
            };
            cube(pose.last(), out, box, 0xFF000000 | rgb, light);
            pose.popPose();
        }
        pose.popPose();
    }

    private static void cube(PoseStack.Pose pose, VertexConsumer out, Parts.Box b, int argb, int light) {
        // convert to model space: blocks, y down from the neck, -z is the front
        float x0 = b.x0() / 16, x1 = b.x1() / 16;
        float y0 = (24 - b.y1()) / 16, y1 = (24 - b.y0()) / 16;
        float z0 = -b.z1() / 16, z1 = -b.z0() / 16;

        quad(pose, out, argb, light, 0, -1, 0, x0, y0, z0, x1, y0, z0, x1, y0, z1, x0, y0, z1);
        quad(pose, out, argb, light, 0, 1, 0, x0, y1, z1, x1, y1, z1, x1, y1, z0, x0, y1, z0);
        quad(pose, out, argb, light, 0, 0, -1, x0, y0, z0, x0, y1, z0, x1, y1, z0, x1, y0, z0);
        quad(pose, out, argb, light, 0, 0, 1, x1, y0, z1, x1, y1, z1, x0, y1, z1, x0, y0, z1);
        quad(pose, out, argb, light, -1, 0, 0, x0, y0, z1, x0, y1, z1, x0, y1, z0, x0, y0, z0);
        quad(pose, out, argb, light, 1, 0, 0, x1, y0, z0, x1, y1, z0, x1, y1, z1, x1, y0, z1);
    }

    private static void quad(PoseStack.Pose pose, VertexConsumer out, int argb, int light,
                             float nx, float ny, float nz, float... v) {
        for (int i = 0; i < 12; i += 3) {
            out.addVertex(pose, v[i], v[i + 1], v[i + 2])
                    .setColor(argb)
                    .setUv(0.5f, 0.5f)
                    .setOverlay(OverlayTexture.NO_OVERLAY)
                    .setLight(light)
                    .setNormal(pose, nx, ny, nz);
        }
    }
}
