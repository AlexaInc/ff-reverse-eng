package androidx.transition;

/* renamed from: androidx.transition.f, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
abstract class AbstractC0875f {

    /* renamed from: androidx.transition.f$a */
    static class a {
        static <T, V> android.animation.ObjectAnimator a(T t9, android.util.Property<T, V> property, android.graphics.Path path) {
            return android.animation.ObjectAnimator.ofObject(t9, property, (android.animation.TypeConverter) null, path);
        }
    }

    static android.animation.ObjectAnimator a(java.lang.Object obj, android.util.Property property, android.graphics.Path path) {
        return androidx.transition.AbstractC0875f.a.a(obj, property, path);
    }
}
