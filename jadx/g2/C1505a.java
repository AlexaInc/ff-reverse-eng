package g2;

import j$.util.DesugarCollections;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: g2.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1505a extends Exception {

    /* renamed from: b, reason: collision with root package name */
    public static final C0215a f18846b = new C0215a(null);
    private static final long serialVersionUID = 1;

    /* renamed from: a, reason: collision with root package name */
    private final List f18847a;

    /* renamed from: g2.a$a, reason: collision with other inner class name */
    public static final class C0215a {
        public /* synthetic */ C0215a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C0215a() {
        }
    }

    public C1505a(String str, List list) {
        super(str, (list == null || list.isEmpty()) ? null : (Throwable) list.get(0));
        List unmodifiableList = DesugarCollections.unmodifiableList(list == null ? CollectionsKt.k() : list);
        Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(innerThrowables ?: emptyList())");
        this.f18847a = unmodifiableList;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        Intrinsics.checkNotNullParameter(printStream, "err");
        super.printStackTrace(printStream);
        int i5 = -1;
        for (Throwable th : this.f18847a) {
            printStream.append("\n");
            printStream.append("  Inner throwable #");
            i5++;
            printStream.append((CharSequence) String.valueOf(i5));
            printStream.append(": ");
            if (th != null) {
                th.printStackTrace(printStream);
            }
            printStream.append("\n");
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        Intrinsics.checkNotNullParameter(printWriter, "err");
        super.printStackTrace(printWriter);
        int i5 = -1;
        for (Throwable th : this.f18847a) {
            printWriter.append("\n");
            printWriter.append("  Inner throwable #");
            i5++;
            printWriter.append((CharSequence) String.valueOf(i5));
            printWriter.append(": ");
            if (th != null) {
                th.printStackTrace(printWriter);
            }
            printWriter.append("\n");
        }
    }
}
