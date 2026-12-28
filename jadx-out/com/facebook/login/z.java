package com.facebook.login;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class z {

    /* renamed from: b, reason: collision with root package name */
    public static final com.facebook.login.z.a f14496b;

    /* renamed from: c, reason: collision with root package name */
    public static final com.facebook.login.z f14497c = new com.facebook.login.z("FACEBOOK", 0, "facebook");

    /* renamed from: d, reason: collision with root package name */
    public static final com.facebook.login.z f14498d = new com.facebook.login.z("INSTAGRAM", 1, "instagram");

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ com.facebook.login.z[] f14499e;

    /* renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ y7.InterfaceC3488a f14500f;

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f14501a;

    public static final class a {
        public /* synthetic */ a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final com.facebook.login.z a(java.lang.String str) {
            for (com.facebook.login.z zVar : com.facebook.login.z.values()) {
                if (kotlin.jvm.internal.Intrinsics.a(zVar.toString(), str)) {
                    return zVar;
                }
            }
            return com.facebook.login.z.f14497c;
        }

        private a() {
        }
    }

    static {
        com.facebook.login.z[] a9 = a();
        f14499e = a9;
        f14500f = y7.AbstractC3489b.a(a9);
        f14496b = new com.facebook.login.z.a(null);
    }

    private z(java.lang.String str, int i9, java.lang.String str2) {
        this.f14501a = str2;
    }

    private static final /* synthetic */ com.facebook.login.z[] a() {
        return new com.facebook.login.z[]{f14497c, f14498d};
    }

    public static com.facebook.login.z valueOf(java.lang.String str) {
        return (com.facebook.login.z) java.lang.Enum.valueOf(com.facebook.login.z.class, str);
    }

    public static com.facebook.login.z[] values() {
        return (com.facebook.login.z[]) f14499e.clone();
    }

    @Override // java.lang.Enum
    public java.lang.String toString() {
        return this.f14501a;
    }
}
