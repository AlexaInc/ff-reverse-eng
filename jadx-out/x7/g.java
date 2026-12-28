package x7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class g {
    private static final void a(int i9, int i10) {
        if (i10 <= i9) {
            return;
        }
        throw new java.lang.IllegalStateException(("Debug metadata version mismatch. Expected: " + i9 + ", got " + i10 + ". Please update the Kotlin standard library.").toString());
    }

    private static final x7.InterfaceC3464f b(x7.AbstractC3459a abstractC3459a) {
        return (x7.InterfaceC3464f) abstractC3459a.getClass().getAnnotation(x7.InterfaceC3464f.class);
    }

    private static final int c(x7.AbstractC3459a abstractC3459a) {
        try {
            java.lang.reflect.Field declaredField = abstractC3459a.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            java.lang.Object obj = declaredField.get(abstractC3459a);
            java.lang.Integer num = obj instanceof java.lang.Integer ? (java.lang.Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (java.lang.Exception unused) {
            return -1;
        }
    }

    public static final java.lang.StackTraceElement d(x7.AbstractC3459a abstractC3459a) {
        java.lang.String str;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(abstractC3459a, "<this>");
        x7.InterfaceC3464f b9 = b(abstractC3459a);
        if (b9 == null) {
            return null;
        }
        a(1, b9.v());
        int c9 = c(abstractC3459a);
        int i9 = c9 < 0 ? -1 : b9.l()[c9];
        java.lang.String b10 = x7.i.f32766a.b(abstractC3459a);
        if (b10 == null) {
            str = b9.c();
        } else {
            str = b10 + '/' + b9.c();
        }
        return new java.lang.StackTraceElement(str, b9.m(), b9.f(), i9);
    }
}
