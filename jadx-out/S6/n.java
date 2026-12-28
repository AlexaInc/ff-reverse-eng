package S6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final S6.n f4195a = new S6.n();

    public static final class a {

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ L7.i[] f4197b = {G7.D.f(new G7.v(S6.n.a.class, "tmpBuilder", "getTmpBuilder()Ljava/lang/StringBuilder;", 0))};

        /* renamed from: a, reason: collision with root package name */
        public static final S6.n.a f4196a = new S6.n.a();

        /* renamed from: c, reason: collision with root package name */
        private static final char[] f4198c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

        /* renamed from: d, reason: collision with root package name */
        private static final S6.f f4199d = S6.h.a(S6.n.a.C0084a.f4200b);

        /* renamed from: S6.n$a$a, reason: collision with other inner class name */
        static final class C0084a extends G7.n implements kotlin.jvm.functions.Function0 {

            /* renamed from: b, reason: collision with root package name */
            public static final S6.n.a.C0084a f4200b = new S6.n.a.C0084a();

            C0084a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public final java.lang.StringBuilder invoke() {
                return new java.lang.StringBuilder();
            }
        }

        private a() {
        }

        public static final java.lang.String a(java.lang.String h9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(h9, "h");
            try {
                java.security.MessageDigest messageDigest = java.security.MessageDigest.getInstance("MD5");
                java.nio.charset.Charset forName = java.nio.charset.Charset.forName("UTF-8");
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(forName, "forName(charsetName)");
                byte[] bytes = h9.getBytes(forName);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                byte[] md5 = messageDigest.digest(bytes);
                S6.n.a aVar = f4196a;
                aVar.b().setLength(0);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(md5, "md5");
                c(md5);
                java.lang.String sb = aVar.b().toString();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(sb, "tmpBuilder.toString()");
                return sb;
            } catch (java.lang.Exception unused) {
                return "";
            }
        }

        private final java.lang.StringBuilder b() {
            return (java.lang.StringBuilder) f4199d.a(this, f4197b[0]);
        }

        private static final void c(byte[] bArr) {
            for (byte b9 : bArr) {
                S6.n.a aVar = f4196a;
                java.lang.StringBuilder b10 = aVar.b();
                char[] cArr = f4198c;
                b10.append(cArr[(b9 & 240) >> 4]);
                aVar.b().append(cArr[b9 & 15]);
            }
        }
    }

    private n() {
    }

    public static final java.util.Map d(java.lang.String str) {
        if (str == null) {
            return null;
        }
        java.util.List split$default = kotlin.text.StringsKt.split$default(str, new java.lang.String[]{"&"}, false, 0, 6, null);
        java.util.HashMap hashMap = new java.util.HashMap(split$default.size());
        java.util.Iterator it = split$default.iterator();
        while (it.hasNext()) {
            java.util.List split$default2 = kotlin.text.StringsKt.split$default((java.lang.String) it.next(), new java.lang.String[]{"="}, false, 0, 6, null);
            if (split$default2.size() > 1) {
                hashMap.put(split$default2.get(0), split$default2.get(1));
            }
        }
        return hashMap;
    }

    private final void f(android.view.Display display, android.graphics.Point point) {
        if (display != null) {
            display.getRealSize(point);
        }
    }

    private final void g(android.view.Display display, android.graphics.Point point) {
        android.view.Display.Mode mode = display != null ? display.getMode() : null;
        point.x = mode != null ? mode.getPhysicalWidth() : 0;
        point.y = mode != null ? mode.getPhysicalHeight() : 0;
    }

    public static final java.lang.String i(java.lang.String str) {
        if (str == null) {
            return "";
        }
        int i9 = 0;
        while (i9 < str.length()) {
            int codePointAt = str.codePointAt(i9);
            if (32 > codePointAt || codePointAt >= 127) {
                o8.C3065e c3065e = new o8.C3065e();
                c3065e.s0(str, 0, i9);
                while (i9 < str.length()) {
                    int codePointAt2 = str.codePointAt(i9);
                    c3065e.t0((32 > codePointAt2 || codePointAt2 >= 127) ? 63 : codePointAt2);
                    i9 += java.lang.Character.charCount(codePointAt2);
                }
                return c3065e.L1();
            }
            i9 += java.lang.Character.charCount(codePointAt);
        }
        return str;
    }

    public final void a() {
        android.webkit.CookieManager.getInstance().removeAllCookies(null);
    }

    public final float b() {
        return e().density;
    }

    public final int c(int i9) {
        return (int) java.lang.Math.ceil(i9 * b());
    }

    public final android.util.DisplayMetrics e() {
        android.util.DisplayMetrics displayMetrics = android.content.res.Resources.getSystem().getDisplayMetrics();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(displayMetrics, "getSystem().displayMetrics");
        return displayMetrics;
    }

    public final android.graphics.Point h(android.content.Context context) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(context, "context");
        android.graphics.Point point = new android.graphics.Point();
        java.lang.Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.Intrinsics.d(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        android.view.Display defaultDisplay = ((android.view.WindowManager) systemService).getDefaultDisplay();
        if (android.os.Build.VERSION.SDK_INT >= 23) {
            g(defaultDisplay, point);
            return point;
        }
        f(defaultDisplay, point);
        return point;
    }
}
