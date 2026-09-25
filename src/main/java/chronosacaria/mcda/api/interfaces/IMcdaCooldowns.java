package chronosacaria.mcda.api.interfaces;

/**
 * TRAVELCORE: перезарядки эффектов брони, привязанные к игроку.
 * <p>
 * Реализуется миксином {@code PlayerEntityMixin}. Значение — сколько тиков
 * осталось до конца перезарядки; счётчик уменьшается в тике игрока, пишется в
 * NBT игрока (переживает перезаход и рестарт сервера) и переносится на новую
 * сущность при возрождении и выходе из Энда ({@code ServerPlayerEntityMixin#copyFrom}).
 */
public interface IMcdaCooldowns {

    int getMcdaNimbleTurtleCooldown();

    void setMcdaNimbleTurtleCooldown(int ticks);

    int getMcdaFalseIdolCooldown();

    void setMcdaFalseIdolCooldown(int ticks);
}
