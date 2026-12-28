package S;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.Collections;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class l {

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f2337a;

        /* renamed from: b, reason: collision with root package name */
        private final int f2338b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2339c;

        /* renamed from: d, reason: collision with root package name */
        private final boolean f2340d;

        /* renamed from: e, reason: collision with root package name */
        private final int f2341e;

        public b(Uri uri, int i5, int i6, boolean z5, int i7) {
            this.f2337a = (Uri) V.g.g(uri);
            this.f2338b = i5;
            this.f2339c = i6;
            this.f2340d = z5;
            this.f2341e = i7;
        }

        static b a(Uri uri, int i5, int i6, boolean z5, int i7) {
            return new b(uri, i5, i6, z5, i7);
        }

        public int b() {
            return this.f2341e;
        }

        public int c() {
            return this.f2338b;
        }

        public Uri d() {
            return this.f2337a;
        }

        public int e() {
            return this.f2339c;
        }

        public boolean f() {
            return this.f2340d;
        }
    }

    public static class c {
        public abstract void a(int i5);

        public abstract void b(Typeface typeface);
    }

    public static Typeface a(Context context, CancellationSignal cancellationSignal, b[] bVarArr) {
        return M.h.b(context, cancellationSignal, bVarArr, 0);
    }

    public static a b(Context context, CancellationSignal cancellationSignal, j jVar) {
        List a5;
        a5 = M.g.a(new Object[]{jVar});
        return f.e(context, a5, cancellationSignal);
    }

    public static Typeface c(Context context, List list, int i5, boolean z5, int i6, Handler handler, c cVar) {
        S.a aVar = new S.a(cVar, m.b(handler));
        if (!z5) {
            return k.d(context, list, i5, null, aVar);
        }
        if (list.size() <= 1) {
            return k.e(context, (j) list.get(0), aVar, i5, i6);
        }
        throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
    }

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final int f2335a;

        /* renamed from: b, reason: collision with root package name */
        private final List f2336b;

        public a(int i5, b[] bVarArr) {
            this.f2335a = i5;
            this.f2336b = Collections.singletonList(bVarArr);
        }

        static a a(int i5, List list) {
            return new a(i5, list);
        }

        static a b(int i5, b[] bVarArr) {
            return new a(i5, bVarArr);
        }

        public b[] c() {
            return (b[]) this.f2336b.get(0);
        }

        public List d() {
            return this.f2336b;
        }

        public int e() {
            return this.f2335a;
        }

        boolean f() {
            return this.f2336b.size() > 1;
        }

        a(int i5, List list) {
            this.f2335a = i5;
            this.f2336b = list;
        }
    }
}
