package com.maxwell.cyber_ware_port.common.risk;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;

public record SurgeryAlert(Component message, int color) {
    public static SurgeryAlert create(String key, ChatFormatting colorFormat) {
        TextColor textColor = TextColor.fromLegacyFormat(colorFormat);
        int colorHex = textColor != null ? textColor.getValue() : 0xFFFFFF;
        Component text = Component.translatable(key).withStyle(colorFormat);
        return new SurgeryAlert(text, colorHex);

    }
}