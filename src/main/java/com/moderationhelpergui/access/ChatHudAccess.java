package com.moderationhelpergui.access;

import java.util.Optional;

/**
 * Нельзя держать этот интерфейс внутри пакета com.moderationhelpergui.mixin,
 * потому что Mixin запрещает напрямую загружать классы из mixin-пакета.
 */
public interface ChatHudAccess {
    Optional<String> mhg$getLineTextAt(double mouseX, double mouseY);
}
