package z3;

/* renamed from: z3.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C3521m {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.res.Resources f33080a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f33081b;

    public C3521m(android.content.Context context) {
        z3.AbstractC3519k.l(context);
        android.content.res.Resources resources = context.getResources();
        this.f33080a = resources;
        this.f33081b = resources.getResourcePackageName(com.google.android.gms.common.AbstractC1184n.f16056a);
    }

    public java.lang.String a(java.lang.String str) {
        java.lang.String str2 = this.f33081b;
        android.content.res.Resources resources = this.f33080a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
