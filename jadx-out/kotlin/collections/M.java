package kotlin.collections;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class M {
    public static java.util.Set a(java.util.Set builder) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(builder, "builder");
        return ((t7.C3307j) builder).c();
    }

    public static java.util.Set b() {
        return new t7.C3307j();
    }

    public static java.util.Set c(int i9) {
        return new t7.C3307j(i9);
    }

    public static java.util.Set d(java.lang.Object obj) {
        java.util.Set singleton = java.util.Collections.singleton(obj);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(singleton, "singleton(...)");
        return singleton;
    }
}
