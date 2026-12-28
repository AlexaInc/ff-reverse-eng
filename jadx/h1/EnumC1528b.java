package h1;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata
/* renamed from: h1.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class EnumC1528b {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1528b f19042b = new EnumC1528b("BIND", 0, "bind");

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1528b f19043c = new EnumC1528b("REBIND", 1, "rebind");

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1528b f19044d = new EnumC1528b("VERIFY", 2, "verify");

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1528b f19045e = new EnumC1528b("UNBIND", 3, "unbind");

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ EnumC1528b[] f19046f;

    /* renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ y7.a f19047g;

    /* renamed from: a, reason: collision with root package name */
    private final String f19048a;

    static {
        EnumC1528b[] a5 = a();
        f19046f = a5;
        f19047g = y7.b.a(a5);
    }

    private EnumC1528b(String str, int i5, String str2) {
        this.f19048a = str2;
    }

    private static final /* synthetic */ EnumC1528b[] a() {
        return new EnumC1528b[]{f19042b, f19043c, f19044d, f19045e};
    }

    public static EnumC1528b valueOf(String str) {
        return (EnumC1528b) Enum.valueOf(EnumC1528b.class, str);
    }

    public static EnumC1528b[] values() {
        return (EnumC1528b[]) f19046f.clone();
    }

    public final String b() {
        return this.f19048a;
    }
}
