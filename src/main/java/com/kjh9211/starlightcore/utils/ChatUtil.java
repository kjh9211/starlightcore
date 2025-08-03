package com.kjh9211.starlightcore.utils;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

public class ChatUtil {
    public static Component format(String message) {
        // 레거시 & 코드와 Hex 코드를 모두 지원하는 시리얼라이저 사용
        return LegacyComponentSerializer.legacyAmpersand().deserialize(message)
                .decoration(TextDecoration.ITALIC, false); // 모든 텍스트의 이탤릭체 기본 비활성화
    }
}