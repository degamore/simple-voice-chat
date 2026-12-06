package de.maxhenkel.voicechat.gui.tooltips;

import de.maxhenkel.voicechat.gui.widgets.ImageButton;
import de.maxhenkel.voicechat.voice.client.GroupMute;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;

import javax.annotation.Nullable;

public class MuteGroupTooltipSupplier implements ImageButton.TooltipSupplier {

    public static final Component GROUP_MUTED = Component.translatable("message.voicechat.mute_group.enabled");
    public static final Component GROUP_UNMUTED = Component.translatable("message.voicechat.mute_group.disabled");

    @Nullable
    private Boolean lastState;

    @Override
    public void updateTooltip(ImageButton button) {
        boolean muted = GroupMute.isMuted();
        if (lastState == null || lastState != muted) {
            lastState = muted;
            button.setTooltip(Tooltip.create(muted ? GROUP_MUTED : GROUP_UNMUTED));
        }
    }

}
