package c1;

import j$.util.DesugarCollections;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.List;

/* renamed from: c1.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0628a extends Exception {
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private List f9261a;

    public C0628a(String str, List list) {
        super(str, (list == null || list.size() <= 0) ? null : (Throwable) list.get(0));
        this.f9261a = DesugarCollections.unmodifiableList(list);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        int i5 = -1;
        for (Throwable th : this.f9261a) {
            printStream.append("\n");
            printStream.append("  Inner throwable #");
            i5++;
            printStream.append((CharSequence) Integer.toString(i5));
            printStream.append(": ");
            th.printStackTrace(printStream);
            printStream.append("\n");
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        int i5 = -1;
        for (Throwable th : this.f9261a) {
            printWriter.append("\n");
            printWriter.append("  Inner throwable #");
            i5++;
            printWriter.append((CharSequence) Integer.toString(i5));
            printWriter.append(": ");
            th.printStackTrace(printWriter);
            printWriter.append("\n");
        }
    }
}
