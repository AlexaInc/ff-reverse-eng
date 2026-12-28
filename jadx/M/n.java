package M;

import L.e;
import S.l;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import com.appff.haptic.base.Utils;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.InputStream;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class n {

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap f1297a = new ConcurrentHashMap();

    class a implements b {
        a() {
        }

        @Override // M.n.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public int a(l.b bVar) {
            return bVar.e();
        }

        @Override // M.n.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean b(l.b bVar) {
            return bVar.f();
        }
    }

    private interface b {
        int a(Object obj);

        boolean b(Object obj);
    }

    n() {
    }

    private static Object f(Object[] objArr, int i5, b bVar) {
        return g(objArr, (i5 & 1) == 0 ? Utils.HE_DEFAULT_RELATIVE_TIME : 700, (i5 & 2) != 0, bVar);
    }

    private static Object g(Object[] objArr, int i5, boolean z5, b bVar) {
        Object obj = null;
        int i6 = Integer.MAX_VALUE;
        for (Object obj2 : objArr) {
            int abs = (Math.abs(bVar.a(obj2) - i5) * 2) + (bVar.b(obj2) == z5 ? 0 : 1);
            if (obj == null || i6 > abs) {
                obj = obj2;
                i6 = abs;
            }
        }
        return obj;
    }

    public abstract Typeface a(Context context, e.c cVar, Resources resources, int i5);

    public abstract Typeface b(Context context, CancellationSignal cancellationSignal, l.b[] bVarArr, int i5);

    public Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i5) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    protected Typeface d(Context context, InputStream inputStream) {
        File e5 = o.e(context);
        if (e5 == null) {
            return null;
        }
        try {
            if (o.d(e5, inputStream)) {
                return Typeface.createFromFile(e5.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e5.delete();
        }
    }

    public Typeface e(Context context, Resources resources, int i5, String str, int i6) {
        File e5 = o.e(context);
        if (e5 == null) {
            return null;
        }
        try {
            if (o.c(e5, resources, i5)) {
                return Typeface.createFromFile(e5.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            e5.delete();
        }
    }

    protected l.b h(l.b[] bVarArr, int i5) {
        return (l.b) f(bVarArr, i5, new a());
    }
}
