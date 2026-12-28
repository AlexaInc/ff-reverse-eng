package com.vk.id.auth;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class Prompt {
    private static final /* synthetic */ y7.InterfaceC3488a $ENTRIES;
    private static final /* synthetic */ com.vk.id.auth.Prompt[] $VALUES;
    public static final com.vk.id.auth.Prompt BLANK = new com.vk.id.auth.Prompt("BLANK", 0);
    public static final com.vk.id.auth.Prompt LOGIN = new com.vk.id.auth.Prompt("LOGIN", 1);
    public static final com.vk.id.auth.Prompt CONSENT = new com.vk.id.auth.Prompt("CONSENT", 2);

    private static final /* synthetic */ com.vk.id.auth.Prompt[] $values() {
        return new com.vk.id.auth.Prompt[]{BLANK, LOGIN, CONSENT};
    }

    static {
        com.vk.id.auth.Prompt[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y7.AbstractC3489b.a($values);
    }

    private Prompt(java.lang.String str, int i9) {
    }

    public static com.vk.id.auth.Prompt valueOf(java.lang.String str) {
        return (com.vk.id.auth.Prompt) java.lang.Enum.valueOf(com.vk.id.auth.Prompt.class, str);
    }

    public static com.vk.id.auth.Prompt[] values() {
        return (com.vk.id.auth.Prompt[]) $VALUES.clone();
    }
}
