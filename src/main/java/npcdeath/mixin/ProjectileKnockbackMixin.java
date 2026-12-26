package npcdeath.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

// поднимает предел отдачи в окне самого Custom NPCs
@Pseudo
@Mixin(targets = "noppes.npcs.client.gui.SubGuiNpcProjectiles", remap = false)
public class ProjectileKnockbackMixin {
    @ModifyArg(method = "init", index = 1, require = 0, remap = false,
            at = @At(value = "INVOKE", ordinal = 1, remap = false,
                    target = "Lnoppes/npcs/shared/client/gui/components/GuiTextFieldNop;setMinMaxDefault(III)Lnoppes/npcs/shared/client/gui/components/GuiTextFieldNop;"))
    private int npcdeath$maxKnockback(int max) {
        return 100;
    }
}
