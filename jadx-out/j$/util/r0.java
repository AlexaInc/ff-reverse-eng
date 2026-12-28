package j$.util;

/* loaded from: /home/user/ff_apk/classes2.dex */
public final /* synthetic */ class r0 implements java.security.PrivilegedAction {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25474a;

    @Override // java.security.PrivilegedAction
    public final java.lang.Object run() {
        switch (this.f25474a) {
            case 0:
                return java.lang.Boolean.valueOf(java.lang.Boolean.getBoolean("org.openjdk.java.util.stream.tripwire"));
            case 1:
                return java.lang.Boolean.valueOf(java.lang.Boolean.getBoolean("java.util.secureRandomSeed"));
            default:
                return java.lang.Boolean.valueOf(java.lang.Boolean.getBoolean("org.openjdk.java.util.stream.tripwire"));
        }
    }
}
