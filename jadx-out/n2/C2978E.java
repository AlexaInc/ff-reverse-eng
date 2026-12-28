package n2;

/* renamed from: n2.E, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2978E {

    /* renamed from: a, reason: collision with root package name */
    public static final n2.C2978E f29399a = new n2.C2978E();

    /* renamed from: b, reason: collision with root package name */
    private static volatile java.lang.String f29400b;

    private C2978E() {
    }

    public static final java.lang.String a() {
        return f29400b;
    }

    public static final boolean b() {
        java.lang.String str = f29400b;
        return str != null && kotlin.text.StringsKt.J(str, "Unity.", false, 2, null);
    }
}
