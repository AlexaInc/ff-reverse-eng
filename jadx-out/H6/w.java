package H6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface w {

    public static final class a {
        public static void a(H6.w wVar, java.lang.String key, java.lang.String str) {
            kotlin.Unit unit;
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(key, "key");
            if (str != null) {
                wVar.b(key, str);
                unit = kotlin.Unit.f27331a;
            } else {
                unit = null;
            }
            if (unit == null) {
                wVar.remove(key);
            }
        }
    }

    java.lang.String a(java.lang.String str);

    void b(java.lang.String str, java.lang.String str2);

    void c(java.lang.String str, java.lang.String str2);

    void remove(java.lang.String str);
}
