package com.vk.id;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class OAuth {
    private static final /* synthetic */ y7.InterfaceC3488a $ENTRIES;
    private static final /* synthetic */ com.vk.id.OAuth[] $VALUES;

    @org.jetbrains.annotations.NotNull
    private final java.lang.String serverName;
    public static final com.vk.id.OAuth VK = new com.vk.id.OAuth("VK", 0, "vkid");
    public static final com.vk.id.OAuth MAIL = new com.vk.id.OAuth("MAIL", 1, "mail_ru");
    public static final com.vk.id.OAuth OK = new com.vk.id.OAuth("OK", 2, "ok_ru");

    private static final /* synthetic */ com.vk.id.OAuth[] $values() {
        return new com.vk.id.OAuth[]{VK, MAIL, OK};
    }

    static {
        com.vk.id.OAuth[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y7.AbstractC3489b.a($values);
    }

    private OAuth(java.lang.String str, int i9, java.lang.String str2) {
        this.serverName = str2;
    }

    public static com.vk.id.OAuth valueOf(java.lang.String str) {
        return (com.vk.id.OAuth) java.lang.Enum.valueOf(com.vk.id.OAuth.class, str);
    }

    public static com.vk.id.OAuth[] values() {
        return (com.vk.id.OAuth[]) $VALUES.clone();
    }

    @org.jetbrains.annotations.NotNull
    public final java.lang.String getServerName$vkid_release() {
        return this.serverName;
    }
}
