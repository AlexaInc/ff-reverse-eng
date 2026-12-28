package S;

import S.l;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import com.FF.voiceengine.FFVoiceConst;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
abstract class k {

    /* renamed from: a, reason: collision with root package name */
    static final y.h f2319a = new y.h(16);

    /* renamed from: b, reason: collision with root package name */
    private static final ExecutorService f2320b = m.a("fonts-androidx", 10, FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);

    /* renamed from: c, reason: collision with root package name */
    static final Object f2321c = new Object();

    /* renamed from: d, reason: collision with root package name */
    static final y.i f2322d = new y.i();

    class a implements Callable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2323a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f2324b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f2325c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f2326d;

        a(String str, Context context, j jVar, int i5) {
            this.f2323a = str;
            this.f2324b = context;
            this.f2325c = jVar;
            this.f2326d = i5;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            List a5;
            String str = this.f2323a;
            Context context = this.f2324b;
            a5 = M.g.a(new Object[]{this.f2325c});
            return k.c(str, context, a5, this.f2326d);
        }
    }

    class b implements V.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ S.a f2327a;

        b(S.a aVar) {
            this.f2327a = aVar;
        }

        @Override // V.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            if (eVar == null) {
                eVar = new e(-3);
            }
            this.f2327a.b(eVar);
        }
    }

    class c implements Callable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2328a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f2329b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ List f2330c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f2331d;

        c(String str, Context context, List list, int i5) {
            this.f2328a = str;
            this.f2329b = context;
            this.f2330c = list;
            this.f2331d = i5;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e call() {
            try {
                return k.c(this.f2328a, this.f2329b, this.f2330c, this.f2331d);
            } catch (Throwable unused) {
                return new e(-3);
            }
        }
    }

    class d implements V.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f2332a;

        d(String str) {
            this.f2332a = str;
        }

        @Override // V.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(e eVar) {
            synchronized (k.f2321c) {
                try {
                    y.i iVar = k.f2322d;
                    ArrayList arrayList = (ArrayList) iVar.get(this.f2332a);
                    if (arrayList == null) {
                        return;
                    }
                    iVar.remove(this.f2332a);
                    for (int i5 = 0; i5 < arrayList.size(); i5++) {
                        ((V.a) arrayList.get(i5)).accept(eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static String a(List list, int i5) {
        StringBuilder sb = new StringBuilder();
        for (int i6 = 0; i6 < list.size(); i6++) {
            sb.append(((j) list.get(i6)).d());
            sb.append("-");
            sb.append(i5);
            if (i6 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    private static int b(l.a aVar) {
        int i5 = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        l.b[] c5 = aVar.c();
        if (c5 != null && c5.length != 0) {
            i5 = 0;
            for (l.b bVar : c5) {
                int b5 = bVar.b();
                if (b5 != 0) {
                    if (b5 < 0) {
                        return -3;
                    }
                    return b5;
                }
            }
        }
        return i5;
    }

    static e c(String str, Context context, List list, int i5) {
        K0.a.c("getFontSync");
        try {
            y.h hVar = f2319a;
            Typeface typeface = (Typeface) hVar.c(str);
            if (typeface != null) {
                return new e(typeface);
            }
            l.a e5 = f.e(context, list, null);
            int b5 = b(e5);
            if (b5 != 0) {
                return new e(b5);
            }
            Typeface b6 = (!e5.f() || Build.VERSION.SDK_INT < 29) ? M.h.b(context, null, e5.c(), i5) : M.h.c(context, null, e5.d(), i5);
            if (b6 == null) {
                return new e(-3);
            }
            hVar.d(str, b6);
            return new e(b6);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        } finally {
            K0.a.f();
        }
    }

    static Typeface d(Context context, List list, int i5, Executor executor, S.a aVar) {
        String a5 = a(list, i5);
        Typeface typeface = (Typeface) f2319a.c(a5);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        b bVar = new b(aVar);
        synchronized (f2321c) {
            try {
                y.i iVar = f2322d;
                ArrayList arrayList = (ArrayList) iVar.get(a5);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(bVar);
                iVar.put(a5, arrayList2);
                c cVar = new c(a5, context, list, i5);
                if (executor == null) {
                    executor = f2320b;
                }
                m.c(executor, cVar, new d(a5));
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static Typeface e(Context context, j jVar, S.a aVar, int i5, int i6) {
        List a5;
        List a6;
        a5 = M.g.a(new Object[]{jVar});
        String a7 = a(a5, i5);
        Typeface typeface = (Typeface) f2319a.c(a7);
        if (typeface != null) {
            aVar.b(new e(typeface));
            return typeface;
        }
        if (i6 == -1) {
            a6 = M.g.a(new Object[]{jVar});
            e c5 = c(a7, context, a6, i5);
            aVar.b(c5);
            return c5.f2333a;
        }
        try {
            e eVar = (e) m.d(f2320b, new a(a7, context, jVar, i5), i6);
            aVar.b(eVar);
            return eVar.f2333a;
        } catch (InterruptedException unused) {
            aVar.b(new e(-3));
            return null;
        }
    }

    static final class e {

        /* renamed from: a, reason: collision with root package name */
        final Typeface f2333a;

        /* renamed from: b, reason: collision with root package name */
        final int f2334b;

        e(int i5) {
            this.f2333a = null;
            this.f2334b = i5;
        }

        boolean a() {
            return this.f2334b == 0;
        }

        e(Typeface typeface) {
            this.f2333a = typeface;
            this.f2334b = 0;
        }
    }
}
