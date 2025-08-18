package net.sas.avelwinter.entity.client;

import net.minecraft.client.model.*;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.SinglePartEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.sas.avelwinter.entity.animation.ModAnimations;
import net.sas.avelwinter.entity.custom.BlueWolfEntity;

public class BlueWolfModel <T extends BlueWolfEntity> extends SinglePartEntityModel<T> {
	private final ModelPart wolf;
	private final ModelPart golova;
	public BlueWolfModel(ModelPart root) {
		this.wolf = root.getChild("wolf");
		this.golova = wolf.getChild("golova");
	}
	public static TexturedModelData getTexturedModelData() {
		ModelData modelData = new ModelData();
		ModelPartData modelPartData = modelData.getRoot();
		ModelPartData wolf = modelPartData.addChild("wolf", ModelPartBuilder.create().uv(0, 22).cuboid(-6.0F, -5.0F, -10.0F, 11.0F, 10.0F, 10.0F, new Dilation(0.0F)), ModelTransform.pivot(0.5F, 7.5F, -1.5F));

		ModelPartData cube_r1 = wolf.addChild("cube_r1", ModelPartBuilder.create().uv(42, 34).cuboid(-5.0F, -11.0F, -11.0F, 9.0F, 3.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 2.75F, 4.5F, 0.2618F, 0.0F, 0.0F));

		ModelPartData cube_r2 = wolf.addChild("cube_r2", ModelPartBuilder.create().uv(56, 42).cuboid(-4.0F, -11.0F, -11.0F, 7.0F, 3.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 2.25F, 1.0F, 0.3927F, 0.0F, 0.0F));

		ModelPartData cube_r3 = wolf.addChild("cube_r3", ModelPartBuilder.create().uv(0, 56).cuboid(-3.0F, -4.0F, -20.0F, 6.0F, 4.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, 13.75F, 3.0F, -0.5672F, 0.0F, 0.0F));

		ModelPartData bone17 = wolf.addChild("bone17", ModelPartBuilder.create().uv(44, 16).cuboid(-5.0F, 0.0F, 0.0F, 11.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(-1.0F, -5.0F, 0.0F));

		ModelPartData bone16 = wolf.addChild("bone16", ModelPartBuilder.create(), ModelTransform.pivot(-1.4F, -6.1F, -5.0F));

		ModelPartData cube_r4 = bone16.addChild("cube_r4", ModelPartBuilder.create().uv(56, 50).cuboid(-5.0F, -11.0F, -7.0F, 9.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(1.4F, 8.85F, 9.5F, 0.2618F, 0.0F, 0.0F));

		ModelPartData bone15 = wolf.addChild("bone15", ModelPartBuilder.create(), ModelTransform.pivot(-1.0F, -5.25F, -9.5F));

		ModelPartData cube_r5 = bone15.addChild("cube_r5", ModelPartBuilder.create().uv(82, 50).cuboid(-3.0F, -0.6113F, -0.209F, 7.0F, 0.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 0.5F, 0.25F, 0.3927F, 0.0F, 0.0F));

		ModelPartData bone10 = wolf.addChild("bone10", ModelPartBuilder.create(), ModelTransform.pivot(6.25F, 2.25F, -6.0F));

		ModelPartData cube_r6 = bone10.addChild("cube_r6", ModelPartBuilder.create().uv(66, 0).cuboid(-3.0F, -5.0F, -2.0F, 4.0F, 9.0F, 6.0F, new Dilation(0.0F))
		.uv(70, 96).cuboid(1.0F, -5.0F, 4.0F, 0.0F, 9.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.5F, 1.5F, 0.0F, 0.5672F, 0.0F, 0.0F));

		ModelPartData bone11 = bone10.addChild("bone11", ModelPartBuilder.create(), ModelTransform.pivot(-0.75F, 3.5F, 3.75F));

		ModelPartData cube_r7 = bone11.addChild("cube_r7", ModelPartBuilder.create().uv(80, 69).cuboid(-2.0F, -4.0F, -2.0F, 3.0F, 12.0F, 4.0F, new Dilation(0.0F))
		.uv(66, 67).cuboid(-0.5F, -2.0F, -2.0F, 0.0F, 9.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(0.75F, 1.75F, -2.0F, -0.2182F, 0.0F, 0.0F));

		ModelPartData bone12 = bone11.addChild("bone12", ModelPartBuilder.create().uv(26, 59).cuboid(-1.75F, -0.25F, -7.0F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(26, 62).cuboid(0.0F, -0.25F, -7.0F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(98, 98).cuboid(-2.0F, -0.25F, -6.0F, 5.0F, 2.0F, 4.0F, new Dilation(0.0F))
		.uv(20, 67).cuboid(1.75F, -0.25F, -7.0F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(80, 42).cuboid(-1.5F, -1.26F, -4.5F, 4.0F, 3.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.25F, 9.0F, -2.25F));

		ModelPartData bone5 = wolf.addChild("bone5", ModelPartBuilder.create(), ModelTransform.pivot(-6.5F, 0.5F, -6.5F));

		ModelPartData cube_r8 = bone5.addChild("cube_r8", ModelPartBuilder.create().uv(0, 67).cuboid(-1.0F, -5.0F, -2.0F, 4.0F, 9.0F, 6.0F, new Dilation(0.0F))
		.uv(94, 70).cuboid(-1.0F, -5.0F, 4.0F, 0.0F, 9.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(-1.25F, 3.25F, 0.5F, 0.5672F, 0.0F, 0.0F));

		ModelPartData bone13 = bone5.addChild("bone13", ModelPartBuilder.create(), ModelTransform.pivot(-0.25F, 5.5F, 4.5F));

		ModelPartData cube_r9 = bone13.addChild("cube_r9", ModelPartBuilder.create().uv(80, 54).cuboid(-1.0F, -4.0F, -2.0F, 3.0F, 12.0F, 4.0F, new Dilation(0.0F))
		.uv(52, 67).cuboid(0.5F, -2.0F, -2.0F, 0.0F, 9.0F, 7.0F, new Dilation(0.0F)), ModelTransform.of(-0.5F, 1.5F, -2.25F, -0.2182F, 0.0F, 0.0F));

		ModelPartData bone14 = bone13.addChild("bone14", ModelPartBuilder.create().uv(0, 102).cuboid(-3.75F, 0.5F, -6.0F, 5.0F, 2.0F, 4.0F, new Dilation(0.0F))
		.uv(48, 74).cuboid(0.0F, 0.5F, -7.0F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(48, 80).cuboid(-1.75F, 0.5F, -7.0F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(52, 91).cuboid(-3.5F, 0.5F, -7.0F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(38, 83).cuboid(-3.25F, -0.6F, -4.5F, 4.0F, 3.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(1.25F, 8.0F, -2.5F));

		ModelPartData bone2 = wolf.addChild("bone2", ModelPartBuilder.create(), ModelTransform.pivot(-0.5F, -3.75F, 1.0F));

		ModelPartData cube_r10 = bone2.addChild("cube_r10", ModelPartBuilder.create().uv(0, 42).cuboid(-5.0F, -10.0F, -6.0F, 9.0F, 8.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(0.5F, 10.5F, 10.0F, -0.2182F, 0.0F, 0.0F));

		ModelPartData bone18 = bone2.addChild("bone18", ModelPartBuilder.create().uv(3, 3).cuboid(-4.0F, -9.0F, -4.0F, 8.0F, 8.0F, 11.0F, new Dilation(0.0F)), ModelTransform.pivot(0.0F, 8.75F, 0.0F));

		ModelPartData hvost = bone2.addChild("hvost", ModelPartBuilder.create().uv(74, 23).cuboid(-1.5F, 0.0F, 1.0F, 3.0F, 3.0F, 6.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, -0.25F, 7.75F, -0.3054F, 0.0F, 0.0F));

		ModelPartData hvost1 = hvost.addChild("hvost1", ModelPartBuilder.create().uv(94, 54).cuboid(-3.0F, -2.0F, 0.25F, 4.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(1.0F, 1.5F, 6.25F, -0.0873F, 0.0F, 0.0F));

		ModelPartData hvos2 = hvost1.addChild("hvos2", ModelPartBuilder.create().uv(30, 42).cuboid(-2.5F, -2.5F, -1.0F, 5.0F, 5.0F, 8.0F, new Dilation(0.0F)), ModelTransform.of(-1.0F, 0.0F, 4.75F, -0.2182F, 0.0F, 0.0F));

		ModelPartData hvost3 = hvos2.addChild("hvost3", ModelPartBuilder.create().uv(20, 81).cuboid(-2.0F, -3.75F, 1.0F, 3.0F, 3.0F, 6.0F, new Dilation(0.0F))
		.uv(94, 62).cuboid(-2.5F, -4.25F, 0.0F, 4.0F, 4.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.5F, 2.25F, 7.0F, 0.2182F, 0.0F, 0.0F));

		ModelPartData noga1 = bone2.addChild("noga1", ModelPartBuilder.create().uv(44, 0).cuboid(-3.25F, -3.0F, -4.0F, 4.0F, 9.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(7.25F, 4.5F, 7.0F));

		ModelPartData cube_r11 = noga1.addChild("cube_r11", ModelPartBuilder.create().uv(70, 84).cuboid(-3.0F, 3.0F, -2.0F, 3.0F, 8.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(0.25F, 1.5F, -3.75F, 0.6545F, 0.0F, 0.0F));

		ModelPartData bone4 = noga1.addChild("bone4", ModelPartBuilder.create(), ModelTransform.pivot(-1.0F, 8.75F, 4.75F));

		ModelPartData cube_r12 = bone4.addChild("cube_r12", ModelPartBuilder.create().uv(40, 71).cuboid(-2.0F, 7.0F, 3.0F, 0.0F, 7.0F, 4.0F, new Dilation(0.0F))
		.uv(38, 91).cuboid(-3.49F, 7.0F, 0.0F, 3.0F, 7.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(1.75F, -7.75F, -2.0F, -0.3054F, 0.0F, 0.0F));

		ModelPartData bone6 = bone4.addChild("bone6", ModelPartBuilder.create().uv(14, 91).cuboid(1.5F, 0.25F, -8.25F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(48, 71).cuboid(-2.0F, 0.25F, -8.25F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(48, 77).cuboid(-0.25F, 0.25F, -8.25F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(84, 84).cuboid(-2.0F, -0.85F, -5.25F, 4.0F, 3.0F, 5.0F, new Dilation(0.0F))
		.uv(96, 14).cuboid(-2.5F, 0.25F, -7.25F, 5.0F, 2.0F, 4.0F, new Dilation(0.0F)), ModelTransform.pivot(-0.25F, 4.75F, -1.5F));

		ModelPartData noga2 = bone2.addChild("noga2", ModelPartBuilder.create().uv(30, 55).cuboid(-0.75F, -3.0F, -3.0F, 4.0F, 9.0F, 7.0F, new Dilation(0.0F)), ModelTransform.pivot(-7.25F, 4.5F, 6.0F));

		ModelPartData cube_r13 = noga2.addChild("cube_r13", ModelPartBuilder.create().uv(56, 83).cuboid(0.0F, 3.0F, -2.0F, 3.0F, 8.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-0.25F, 1.5F, -2.75F, 0.6545F, 0.0F, 0.0F));

		ModelPartData bone7 = noga2.addChild("bone7", ModelPartBuilder.create(), ModelTransform.pivot(1.25F, 9.0F, 5.25F));

		ModelPartData cube_r14 = bone7.addChild("cube_r14", ModelPartBuilder.create().uv(0, 91).cuboid(-0.01F, 7.0F, 0.0F, 3.0F, 7.0F, 4.0F, new Dilation(0.0F))
		.uv(80, 103).cuboid(1.5F, 7.0F, 3.0F, 0.0F, 7.0F, 4.0F, new Dilation(0.0F)), ModelTransform.of(-1.5F, -8.0F, -1.5F, -0.3054F, 0.0F, 0.0F));

		ModelPartData bone8 = bone7.addChild("bone8", ModelPartBuilder.create().uv(26, 56).cuboid(-2.75F, 0.25F, -7.75F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(24, 68).cuboid(-1.0F, 0.25F, -7.75F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(26, 65).cuboid(0.75F, 0.25F, -7.75F, 1.0F, 2.0F, 1.0F, new Dilation(0.0F))
		.uv(14, 96).cuboid(-2.75F, 0.25F, -6.75F, 5.0F, 2.0F, 4.0F, new Dilation(0.0F))
		.uv(86, 0).cuboid(-2.25F, -0.85F, -4.75F, 4.0F, 3.0F, 5.0F, new Dilation(0.0F)), ModelTransform.pivot(0.25F, 4.5F, -1.5F));

		ModelPartData golova = wolf.addChild("golova", ModelPartBuilder.create().uv(52, 55).cuboid(-3.5F, -2.75F, -3.25F, 8.0F, 7.0F, 5.0F, new Dilation(0.0F))
		.uv(98, 92).cuboid(-2.0F, -2.5F, -9.25F, 5.0F, 2.0F, 4.0F, new Dilation(0.0F))
		.uv(102, 87).cuboid(-1.5F, -1.5F, -8.0F, 4.0F, 2.0F, 2.0F, new Dilation(0.0F))
		.uv(102, 84).cuboid(-2.0F, -0.5F, -7.25F, 5.0F, 1.0F, 2.0F, new Dilation(0.0F))
		.uv(92, 23).cuboid(-2.0F, 0.493F, -9.25F, 5.0F, 3.0F, 4.0F, new Dilation(0.0F))
		.uv(94, 37).cuboid(-1.0F, -1.0F, -14.25F, 3.0F, 3.0F, 9.0F, new Dilation(0.0F))
		.uv(0, 108).cuboid(-0.1F, 1.35F, -13.1F, 0.0F, 2.0F, 5.0F, new Dilation(0.0F))
		.uv(0, 108).cuboid(1.3F, 1.25F, -13.1F, 0.0F, 2.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(-1.0F, -1.25F, -11.75F, 0.4363F, 0.0F, 0.0F));

		ModelPartData cube_r15 = golova.addChild("cube_r15", ModelPartBuilder.create().uv(0, 82).cuboid(-2.0F, -4.0F, -18.0F, 4.0F, 4.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.5F, 10.75F, 9.25F, -0.4363F, 0.0F, 0.0F));

		ModelPartData cube_r16 = golova.addChild("cube_r16", ModelPartBuilder.create().uv(92, 30).cuboid(-3.0F, -8.0F, -22.0F, 2.0F, 6.0F, 5.0F, new Dilation(0.0F))
		.uv(88, 103).cuboid(-1.0F, -8.0F, -17.0F, 0.0F, 6.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(15.75F, 5.5F, 11.75F, 0.0F, 0.5672F, 0.0F));

		ModelPartData cube_r17 = golova.addChild("cube_r17", ModelPartBuilder.create().uv(104, 70).cuboid(1.0F, -8.0F, -17.0F, 0.0F, 6.0F, 3.0F, new Dilation(0.0F))
		.uv(84, 92).cuboid(1.0F, -8.0F, -22.0F, 2.0F, 6.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(-14.75F, 5.5F, 11.75F, 0.0F, -0.5672F, 0.0F));

		ModelPartData cube_r18 = golova.addChild("cube_r18", ModelPartBuilder.create().uv(74, 15).cuboid(-3.0F, -11.0F, -18.0F, 6.0F, 3.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.5F, 1.75F, 15.25F, 0.3491F, 0.0F, 0.0F));

		ModelPartData yxo = golova.addChild("yxo", ModelPartBuilder.create(), ModelTransform.pivot(-1.0F, -2.0F, -5.75F));

		ModelPartData cube_r19 = yxo.addChild("cube_r19", ModelPartBuilder.create().uv(104, 0).cuboid(-2.0F, -12.0F, -23.0F, 2.0F, 4.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(3.0F, 8.0F, 22.25F, 0.0F, 0.0873F, 0.0F));

		ModelPartData yho2 = golova.addChild("yho2", ModelPartBuilder.create(), ModelTransform.pivot(2.0F, -2.0F, -5.75F));

		ModelPartData cube_r20 = yho2.addChild("cube_r20", ModelPartBuilder.create().uv(32, 96).cuboid(0.0F, -12.0F, -23.0F, 2.0F, 4.0F, 1.0F, new Dilation(0.0F)), ModelTransform.of(-3.0F, 8.0F, 22.25F, 0.0F, -0.0873F, 0.0F));

		ModelPartData rot = golova.addChild("rot", ModelPartBuilder.create().uv(18, 102).cuboid(-1.0F, -0.25F, -4.25F, 2.0F, 2.0F, 5.0F, new Dilation(0.0F)), ModelTransform.of(0.6F, 1.75F, -9.5F, 0.0873F, 0.0F, 0.0F));

		ModelPartData bone9 = golova.addChild("bone9", ModelPartBuilder.create(), ModelTransform.pivot(0.5F, -4.25F, -0.75F));

		ModelPartData cube_r21 = bone9.addChild("cube_r21", ModelPartBuilder.create().uv(96, 20).cuboid(-3.0F, -11.0F, -13.0F, 6.0F, 0.0F, 3.0F, new Dilation(0.0F)), ModelTransform.of(0.0F, 6.0F, 16.0F, 0.3491F, 0.0F, 0.0F));

		ModelPartData bone = golova.addChild("bone", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 6.25F, 14.75F));

		ModelPartData bone19 = wolf.addChild("bone19", ModelPartBuilder.create(), ModelTransform.pivot(0.0F, 0.0F, 0.0F));
		return TexturedModelData.of(modelData, 128, 128);
	}
	@Override
	public void setAngles(BlueWolfEntity entity, float limbSwing, float limbSwingAmount, float ageInTicks, float netHeadYaw, float headPitch) {
		this.getPart().traverse().forEach(ModelPart::resetTransform);
		this.setHeadAngles(netHeadYaw, headPitch);

		this.animateMovement(ModAnimations.WALK, limbSwing, limbSwingAmount, 2f, 2.5f);
		this.updateAnimation(entity.idelAnimationState,ModAnimations.IDLE,ageInTicks, 1f);
	}

	private void setHeadAngles(float headYaw, float headPitch) {
		headYaw = MathHelper.clamp(headYaw, -30.0F, 30.0F);
		headPitch = MathHelper.clamp(headPitch, -25.0F, 45.0F);

		this.golova.yaw = headYaw * 0.017453292F;
		this.golova.pitch = headPitch * 0.017453292F;
	}

	@Override
	public void render(MatrixStack matrices, VertexConsumer vertexConsumer, int light, int overlay, float red, float green, float blue, float alpha) {
		wolf.render(matrices, vertexConsumer, light, overlay, red, green, blue, alpha);
	}

	@Override
	public ModelPart getPart() {
		return wolf;
	}
}