
package merit.persian.fix.mixin;

import net.minecraft.client.resources.language.FormattedBidiReorder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import merit.persian.fix.PersianShaper;

@Mixin(FormattedBidiReorder.class)
public class FormattedBidiReorderMixin {

    @Inject(
        method = "shape(Ljava/lang/String;)Ljava/lang/String;",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void persianFix$shape(
        String text,
        CallbackInfoReturnable<String> cir
    ) {
        cir.setReturnValue(PersianShaper.shape(text));
    }
}
