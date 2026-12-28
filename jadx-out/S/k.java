package S;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class k {

    /* renamed from: a, reason: collision with root package name */
    static final y.h f3992a = new y.h(16);

    /* renamed from: b, reason: collision with root package name */
    private static final java.util.concurrent.ExecutorService f3993b = S.m.a("fonts-androidx", 10, com.FF.voiceengine.FFVoiceConst.FFVoice_RTC_SERVER_REGION.RTC_EXT_SERVER);

    /* renamed from: c, reason: collision with root package name */
    static final java.lang.Object f3994c = new java.lang.Object();

    /* renamed from: d, reason: collision with root package name */
    static final y.i f3995d = new y.i();

    class a implements java.util.concurrent.Callable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.String f3996a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.content.Context f3997b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ S.j f3998c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f3999d;

        a(java.lang.String str, android.content.Context context, S.j jVar, int i9) {
            this.f3996a = str;
            this.f3997b = context;
            this.f3998c = jVar;
            this.f3999d = i9;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public S.k.e call() {
            java.util.List a9;
            java.lang.String str = this.f3996a;
            android.content.Context context = this.f3997b;
            a9 = M.g.a(new java.lang.Object[]{this.f3998c});
            return S.k.c(str, context, a9, this.f3999d);
        }
    }

    class b implements V.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ S.a f4000a;

        b(S.a aVar) {
            this.f4000a = aVar;
        }

        @Override // V.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(S.k.e eVar) {
            if (eVar == null) {
                eVar = new S.k.e(-3);
            }
            this.f4000a.b(eVar);
        }
    }

    class c implements java.util.concurrent.Callable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.String f4001a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ android.content.Context f4002b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ java.util.List f4003c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f4004d;

        c(java.lang.String str, android.content.Context context, java.util.List list, int i9) {
            this.f4001a = str;
            this.f4002b = context;
            this.f4003c = list;
            this.f4004d = i9;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public S.k.e call() {
            try {
                return S.k.c(this.f4001a, this.f4002b, this.f4003c, this.f4004d);
            } catch (java.lang.Throwable unused) {
                return new S.k.e(-3);
            }
        }
    }

    class d implements V.a {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ java.lang.String f4005a;

        d(java.lang.String str) {
            this.f4005a = str;
        }

        @Override // V.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(S.k.e eVar) {
            synchronized (S.k.f3994c) {
                try {
                    y.i iVar = S.k.f3995d;
                    java.util.ArrayList arrayList = (java.util.ArrayList) iVar.get(this.f4005a);
                    if (arrayList == null) {
                        return;
                    }
                    iVar.remove(this.f4005a);
                    for (int i9 = 0; i9 < arrayList.size(); i9++) {
                        ((V.a) arrayList.get(i9)).accept(eVar);
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
        }
    }

    private static java.lang.String a(java.util.List list, int i9) {
        java.lang.StringBuilder sb = new java.lang.StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            sb.append(((S.j) list.get(i10)).d());
            sb.append("-");
            sb.append(i9);
            if (i10 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    private static int b(S.l.a aVar) {
        int i9 = 1;
        if (aVar.e() != 0) {
            return aVar.e() != 1 ? -3 : -2;
        }
        S.l.b[] c9 = aVar.c();
        if (c9 != null && c9.length != 0) {
            i9 = 0;
            for (S.l.b bVar : c9) {
                int b9 = bVar.b();
                if (b9 != 0) {
                    if (b9 < 0) {
                        return -3;
                    }
                    return b9;
                }
            }
        }
        return i9;
    }

    static S.k.e c(java.lang.String str, android.content.Context context, java.util.List list, int i9) {
        K0.a.c("getFontSync");
        try {
            y.h hVar = f3992a;
            android.graphics.Typeface typeface = (android.graphics.Typeface) hVar.c(str);
            if (typeface != null) {
                return new S.k.e(typeface);
            }
            S.l.a e9 = S.f.e(context, list, null);
            int b9 = b(e9);
            if (b9 != 0) {
                return new S.k.e(b9);
            }
            android.graphics.Typeface b10 = (!e9.f() || android.os.Build.VERSION.SDK_INT < 29) ? M.h.b(context, null, e9.c(), i9) : M.h.c(context, null, e9.d(), i9);
            if (b10 == null) {
                return new S.k.e(-3);
            }
            hVar.d(str, b10);
            return new S.k.e(b10);
        } catch (android.content.pm.PackageManager.NameNotFoundException unused) {
            return new S.k.e(-1);
        } finally {
            K0.a.f();
        }
    }

    static android.graphics.Typeface d(android.content.Context context, java.util.List list, int i9, java.util.concurrent.Executor executor, S.a aVar) {
        java.lang.String a9 = a(list, i9);
        android.graphics.Typeface typeface = (android.graphics.Typeface) f3992a.c(a9);
        if (typeface != null) {
            aVar.b(new S.k.e(typeface));
            return typeface;
        }
        S.k.b bVar = new S.k.b(aVar);
        synchronized (f3994c) {
            try {
                y.i iVar = f3995d;
                java.util.ArrayList arrayList = (java.util.ArrayList) iVar.get(a9);
                if (arrayList != null) {
                    arrayList.add(bVar);
                    return null;
                }
                java.util.ArrayList arrayList2 = new java.util.ArrayList();
                arrayList2.add(bVar);
                iVar.put(a9, arrayList2);
                S.k.c cVar = new S.k.c(a9, context, list, i9);
                if (executor == null) {
                    executor = f3993b;
                }
                S.m.c(executor, cVar, new S.k.d(a9));
                return null;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    static android.graphics.Typeface e(android.content.Context context, S.j jVar, S.a aVar, int i9, int i10) {
        java.util.List a9;
        java.util.List a10;
        a9 = M.g.a(new java.lang.Object[]{jVar});
        java.lang.String a11 = a(a9, i9);
        android.graphics.Typeface typeface = (android.graphics.Typeface) f3992a.c(a11);
        if (typeface != null) {
            aVar.b(new S.k.e(typeface));
            return typeface;
        }
        if (i10 == -1) {
            a10 = M.g.a(new java.lang.Object[]{jVar});
            S.k.e c9 = c(a11, context, a10, i9);
            aVar.b(c9);
            return c9.f4006a;
        }
        try {
            S.k.e eVar = (S.k.e) S.m.d(f3993b, new S.k.a(a11, context, jVar, i9), i10);
            aVar.b(eVar);
            return eVar.f4006a;
        } catch (java.lang.InterruptedException unused) {
            aVar.b(new S.k.e(-3));
            return null;
        }
    }

    static final class e {

        /* renamed from: a, reason: collision with root package name */
        final android.graphics.Typeface f4006a;

        /* renamed from: b, reason: collision with root package name */
        final int f4007b;

        e(int i9) {
            this.f4006a = null;
            this.f4007b = i9;
        }

        boolean a() {
            return this.f4007b == 0;
        }

        e(android.graphics.Typeface typeface) {
            this.f4006a = typeface;
            this.f4007b = 0;
        }
    }
}
