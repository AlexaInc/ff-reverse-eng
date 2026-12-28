package C7;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class m {
    public static final long b(java.io.Reader reader, java.io.Writer out, int i9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reader, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(out, "out");
        char[] cArr = new char[i9];
        int read = reader.read(cArr);
        long j9 = 0;
        while (read >= 0) {
            out.write(cArr, 0, read);
            j9 += read;
            read = reader.read(cArr);
        }
        return j9;
    }

    public static /* synthetic */ long c(java.io.Reader reader, java.io.Writer writer, int i9, int i10, java.lang.Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 8192;
        }
        return b(reader, writer, i9);
    }

    public static final void d(java.io.Reader reader, kotlin.jvm.functions.Function1 action) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reader, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(action, "action");
        java.io.BufferedReader bufferedReader = reader instanceof java.io.BufferedReader ? (java.io.BufferedReader) reader : new java.io.BufferedReader(reader, 8192);
        try {
            java.util.Iterator it = e(bufferedReader).iterator();
            while (it.hasNext()) {
                action.invoke(it.next());
            }
            kotlin.Unit unit = kotlin.Unit.f27331a;
            C7.b.a(bufferedReader, null);
        } finally {
        }
    }

    public static final kotlin.sequences.Sequence e(java.io.BufferedReader bufferedReader) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(bufferedReader, "<this>");
        return M7.i.e(new C7.k(bufferedReader));
    }

    public static final java.util.List f(java.io.Reader reader) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reader, "<this>");
        final java.util.ArrayList arrayList = new java.util.ArrayList();
        d(reader, new kotlin.jvm.functions.Function1() { // from class: C7.l
            @Override // kotlin.jvm.functions.Function1
            public final java.lang.Object invoke(java.lang.Object obj) {
                kotlin.Unit g9;
                g9 = C7.m.g(arrayList, (java.lang.String) obj);
                return g9;
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.Unit g(java.util.ArrayList arrayList, java.lang.String it) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(it, "it");
        arrayList.add(it);
        return kotlin.Unit.f27331a;
    }

    public static final java.lang.String h(java.io.Reader reader) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(reader, "<this>");
        java.io.StringWriter stringWriter = new java.io.StringWriter();
        c(reader, stringWriter, 0, 2, null);
        java.lang.String stringWriter2 = stringWriter.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(stringWriter2, "toString(...)");
        return stringWriter2;
    }
}
