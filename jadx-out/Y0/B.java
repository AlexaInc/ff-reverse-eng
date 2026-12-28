package Y0;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract /* synthetic */ class B {
    public static void a(Y0.C c9, java.lang.String id, java.util.Set tags) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(id, "id");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tags, "tags");
        java.util.Iterator it = tags.iterator();
        while (it.hasNext()) {
            c9.b(new Y0.A((java.lang.String) it.next(), id));
        }
    }
}
