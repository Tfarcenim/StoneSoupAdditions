package tfar.stonesoupadditions;

import net.minecraft.client.model.AnimationUtils;
import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;
import net.neoforged.neoforge.client.IArmPoseTransformer;

import static net.minecraft.client.model.AnimationUtils.bobArms;

public class CustomEnums {
    public static final EnumProxy<HumanoidModel.ArmPose> CUSTOM_ARM_POSE =
            new EnumProxy<>(
                    HumanoidModel.ArmPose.class, true, new IArmPoseTransformer() {
                @Override
                public void applyTransform(HumanoidModel<?> model, LivingEntity entity, HumanoidArm arm) {
                    holdWeaponHigh(model, entity, arm);
                }
            }
            );

    private static void holdWeaponHigh(HumanoidModel<?> model, LivingEntity entity, HumanoidArm arm) {
        if (arm == HumanoidArm.LEFT) {
            model.leftArm.xRot = -1.5F;
        } else {
            model.rightArm.xRot = -1.5F;
        }
    }

    /*public static <T extends LivingEntity> void swingWeaponDown(ModelPart rightArm, ModelPart leftArm, T mob, float attackTime, float ageInTicks) {
        float f = Mth.sin(attackTime * (float) Math.PI);
        float f1 = Mth.sin((1.0F - (1.0F - attackTime) * (1.0F - attackTime)) * (float) Math.PI);
        rightArm.zRot = 0.0F;
        leftArm.zRot = 0.0F;
        rightArm.yRot = (float) (Math.PI / 20);
        leftArm.yRot = (float) (-Math.PI / 20);
        if (mob.getMainArm() == HumanoidArm.RIGHT) {
            rightArm.xRot = -1.8849558F + Mth.cos(ageInTicks * 0.09F) * 0.15F;
            leftArm.xRot = -0.0F + Mth.cos(ageInTicks * 0.19F) * 0.5F;
            rightArm.xRot += f * 2.2F - f1 * 0.4F;
            leftArm.xRot += f * 1.2F - f1 * 0.4F;
        } else {
            rightArm.xRot = -0.0F + Mth.cos(ageInTicks * 0.19F) * 0.5F;
            leftArm.xRot = -1.8849558F + Mth.cos(ageInTicks * 0.09F) * 0.15F;
            rightArm.xRot += f * 1.2F - f1 * 0.4F;
            leftArm.xRot += f * 2.2F - f1 * 0.4F;
        }

        bobArms(rightArm, leftArm, ageInTicks);
    }*/
}
