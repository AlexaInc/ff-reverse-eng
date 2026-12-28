package P0;

/* renamed from: P0.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC0574m {
    public abstract P0.AbstractC0573l a(java.lang.String str);

    public final P0.AbstractC0573l b(java.lang.String className) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(className, "className");
        P0.AbstractC0573l a9 = a(className);
        return a9 == null ? P0.AbstractC0575n.a(className) : a9;
    }
}
