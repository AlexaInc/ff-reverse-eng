package N7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private static final boolean f2905a = false;

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.ThreadLocal[] f2906b;

    static {
        java.lang.ThreadLocal[] threadLocalArr = new java.lang.ThreadLocal[4];
        for (int i9 = 0; i9 < 4; i9++) {
            threadLocalArr[i9] = new java.lang.ThreadLocal();
        }
        f2906b = threadLocalArr;
    }

    public static final boolean a() {
        return f2905a;
    }
}
