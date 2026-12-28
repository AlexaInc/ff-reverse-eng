package j$.time.format;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes2.dex */
public final class p implements j$.time.format.InterfaceC2132e {
    public static final j$.time.format.p INSENSITIVE;
    public static final j$.time.format.p LENIENT;
    public static final j$.time.format.p SENSITIVE;
    public static final j$.time.format.p STRICT;

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ j$.time.format.p[] f25120a;

    @Override // j$.time.format.InterfaceC2132e
    public final boolean m(j$.time.format.y yVar, java.lang.StringBuilder sb) {
        return true;
    }

    public static j$.time.format.p valueOf(java.lang.String str) {
        return (j$.time.format.p) java.lang.Enum.valueOf(j$.time.format.p.class, str);
    }

    public static j$.time.format.p[] values() {
        return (j$.time.format.p[]) f25120a.clone();
    }

    static {
        j$.time.format.p pVar = new j$.time.format.p("SENSITIVE", 0);
        SENSITIVE = pVar;
        j$.time.format.p pVar2 = new j$.time.format.p("INSENSITIVE", 1);
        INSENSITIVE = pVar2;
        j$.time.format.p pVar3 = new j$.time.format.p("STRICT", 2);
        STRICT = pVar3;
        j$.time.format.p pVar4 = new j$.time.format.p("LENIENT", 3);
        LENIENT = pVar4;
        f25120a = new j$.time.format.p[]{pVar, pVar2, pVar3, pVar4};
    }

    @Override // j$.time.format.InterfaceC2132e
    public final int o(j$.time.format.v vVar, java.lang.CharSequence charSequence, int i9) {
        int ordinal = ordinal();
        if (ordinal == 0) {
            vVar.f25146b = true;
            return i9;
        }
        if (ordinal == 1) {
            vVar.f25146b = false;
            return i9;
        }
        if (ordinal == 2) {
            vVar.f25147c = true;
            return i9;
        }
        if (ordinal != 3) {
            return i9;
        }
        vVar.f25147c = false;
        return i9;
    }

    @Override // java.lang.Enum
    public final java.lang.String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "ParseCaseSensitive(true)";
        }
        if (ordinal == 1) {
            return "ParseCaseSensitive(false)";
        }
        if (ordinal == 2) {
            return "ParseStrict(true)";
        }
        if (ordinal == 3) {
            return "ParseStrict(false)";
        }
        throw new java.lang.IllegalStateException("Unreachable");
    }
}
