package c1;

/* renamed from: c1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C0974a extends java.lang.Exception {
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private java.util.List f12253a;

    public C0974a(java.lang.String str, java.util.List list) {
        super(str, (list == null || list.size() <= 0) ? null : (java.lang.Throwable) list.get(0));
        this.f12253a = j$.util.DesugarCollections.unmodifiableList(list);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(java.io.PrintStream printStream) {
        super.printStackTrace(printStream);
        int i9 = -1;
        for (java.lang.Throwable th : this.f12253a) {
            printStream.append("\n");
            printStream.append("  Inner throwable #");
            i9++;
            printStream.append((java.lang.CharSequence) java.lang.Integer.toString(i9));
            printStream.append(": ");
            th.printStackTrace(printStream);
            printStream.append("\n");
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(java.io.PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        int i9 = -1;
        for (java.lang.Throwable th : this.f12253a) {
            printWriter.append("\n");
            printWriter.append("  Inner throwable #");
            i9++;
            printWriter.append((java.lang.CharSequence) java.lang.Integer.toString(i9));
            printWriter.append(": ");
            th.printStackTrace(printWriter);
            printWriter.append("\n");
        }
    }
}
