package baseclient.gg.dhyeybg.baseclient.module.combat;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import baseclient.gg.dhyeybg.baseclient.module.Category;
import baseclient.gg.dhyeybg.baseclient.module.Module;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;

/**
 * Local target scanner for testing entity classification and range selection.
 * This module never aims at or attacks an entity.
 */
public class KillAuraTest extends Module {

    public boolean players = true;
    public boolean hostileMobs = false;
    public boolean passiveMobs = false;
    public boolean armorStands = false;
    public boolean throughWalls = false;
    public boolean legacyDelayDisplay = true;
    public double range = 4.0D;
    public int cpsDisplay = 12;

    private EntityLivingBase nearestLivingTarget;
    private Entity nearestTarget;
    private int targetsInRange;
    private String targetInfo = "No target";

    public KillAuraTest() {
        super("KillAura Test", "Scans nearby entities for local testing; does not attack or aim", Category.COMBAT);
    }

    @Override
    public void onUpdate() {
        nearestLivingTarget = null;
        nearestTarget = null;
        targetsInRange = 0;
        targetInfo = "No target";

        if (!isToggled() || mc.theWorld == null || mc.thePlayer == null) {
            return;
        }

        List<Entity> targets = new ArrayList<Entity>();
        for (Object object : mc.theWorld.loadedEntityList) {
            if (!(object instanceof Entity)) {
                continue;
            }

            Entity entity = (Entity) object;
            if (entity == mc.thePlayer || entity == mc.thePlayer.getRidingEntity()
                    || entity == mc.getRenderViewEntity() || !entity.isEntityAlive()) {
                continue;
            }

            boolean allowed = (entity instanceof EntityPlayer && players)
                    || (entity instanceof IMob && hostileMobs)
                    || (entity instanceof EntityAnimal && passiveMobs)
                    || (entity instanceof EntityArmorStand && armorStands);

            if (!allowed || mc.thePlayer.getDistance(entity) > range) {
                continue;
            }
            if (!throughWalls && !mc.thePlayer.canEntityBeSeen(entity)) {
                continue;
            }

            targets.add(entity);
        }

        Collections.sort(targets, new Comparator<Entity>() {
            @Override
            public int compare(Entity first, Entity second) {
                return Float.compare(mc.thePlayer.getDistance(first), mc.thePlayer.getDistance(second));
            }
        });

        targetsInRange = targets.size();
        if (!targets.isEmpty()) {
            nearestTarget = targets.get(0);
            if (nearestTarget instanceof EntityLivingBase) {
                nearestLivingTarget = (EntityLivingBase) nearestTarget;
            }
            targetInfo = nearestTarget.getName() + " | "
                    + String.format("%.1f", mc.thePlayer.getDistance(nearestTarget)) + " blocks";
        }
    }

    @Override
    public void onDisable() {
        nearestLivingTarget = null;
        nearestTarget = null;
        targetsInRange = 0;
        targetInfo = "No target";
    }

    public Entity getNearestTarget() {
        return nearestTarget;
    }

    public EntityLivingBase getNearestLivingTarget() {
        return nearestLivingTarget;
    }

    public int getTargetsInRange() {
        return targetsInRange;
    }

    public String getTargetInfo() {
        return targetInfo;
    }
}
