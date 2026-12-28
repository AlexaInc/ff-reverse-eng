package g2;

/* renamed from: g2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1989a extends java.lang.Exception {

    /* renamed from: b, reason: collision with root package name */
    public static final g2.C1989a.C0314a f24046b = new g2.C1989a.C0314a(null);
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f24047a;

    /* renamed from: g2.a$a, reason: collision with other inner class name */
    public static final class C0314a {
        public /* synthetic */ C0314a(kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0314a() {
        }
    }

    public C1989a(java.lang.String str, java.util.List list) {
        super(str, (list == null || list.isEmpty()) ? null : (java.lang.Throwable) list.get(0));
        java.util.List unmodifiableList = j$.util.DesugarCollections.unmodifiableList(list == null ? kotlin.collections.CollectionsKt.k() : list);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(innerThrowables ?: emptyList())");
        this.f24047a = unmodifiableList;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(java.io.PrintStream err) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(err, "err");
        super.printStackTrace(err);
        int i9 = -1;
        for (java.lang.Throwable th : this.f24047a) {
            err.append("\n");
            err.append("  Inner throwable #");
            i9++;
            err.append((java.lang.CharSequence) java.lang.String.valueOf(i9));
            err.append(": ");
            if (th != null) {
                th.printStackTrace(err);
            }
            err.append("\n");
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(java.io.PrintWriter err) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(err, "err");
        super.printStackTrace(err);
        int i9 = -1;
        for (java.lang.Throwable th : this.f24047a) {
            err.append("\n");
            err.append("  Inner throwable #");
            i9++;
            err.append((java.lang.CharSequence) java.lang.String.valueOf(i9));
            err.append(": ");
            if (th != null) {
                th.printStackTrace(err);
            }
            err.append("\n");
        }
    }
}
