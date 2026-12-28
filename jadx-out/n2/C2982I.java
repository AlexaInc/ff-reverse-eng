package n2;

/* renamed from: n2.I, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C2982I {

    /* renamed from: a, reason: collision with root package name */
    public static final n2.C2982I f29411a = new n2.C2982I();

    /* renamed from: b, reason: collision with root package name */
    private static final java.lang.String f29412b = n2.C2982I.class.getName();

    /* renamed from: c, reason: collision with root package name */
    private static java.io.File f29413c;

    /* renamed from: n2.I$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final java.util.UUID f29414a;

        /* renamed from: b, reason: collision with root package name */
        private final android.graphics.Bitmap f29415b;

        /* renamed from: c, reason: collision with root package name */
        private final android.net.Uri f29416c;

        /* renamed from: d, reason: collision with root package name */
        private final java.lang.String f29417d;

        /* renamed from: e, reason: collision with root package name */
        private final java.lang.String f29418e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f29419f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f29420g;

        public a(java.util.UUID callId, android.graphics.Bitmap bitmap, android.net.Uri uri) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callId, "callId");
            this.f29414a = callId;
            this.f29415b = bitmap;
            this.f29416c = uri;
            if (uri != null) {
                java.lang.String scheme = uri.getScheme();
                if (kotlin.text.StringsKt.y("content", scheme, true)) {
                    this.f29419f = true;
                    java.lang.String authority = uri.getAuthority();
                    this.f29420g = (authority == null || kotlin.text.StringsKt.J(authority, "media", false, 2, null)) ? false : true;
                } else if (kotlin.text.StringsKt.y("file", uri.getScheme(), true)) {
                    this.f29420g = true;
                } else if (!n2.W.f0(uri)) {
                    throw new R1.j("Unsupported scheme for media Uri : " + scheme);
                }
            } else {
                if (bitmap == null) {
                    throw new R1.j("Cannot share media without a bitmap or Uri set");
                }
                this.f29420g = true;
            }
            java.lang.String uuid = this.f29420g ? java.util.UUID.randomUUID().toString() : null;
            this.f29418e = uuid;
            this.f29417d = !this.f29420g ? java.lang.String.valueOf(uri) : com.facebook.FacebookContentProvider.f14103a.a(com.facebook.e.m(), callId, uuid);
        }

        public final java.lang.String a() {
            return this.f29418e;
        }

        public final java.lang.String b() {
            return this.f29417d;
        }

        public final android.graphics.Bitmap c() {
            return this.f29415b;
        }

        public final java.util.UUID d() {
            return this.f29414a;
        }

        public final android.net.Uri e() {
            return this.f29416c;
        }

        public final boolean f() {
            return this.f29420g;
        }

        public final boolean g() {
            return this.f29419f;
        }
    }

    private C2982I() {
    }

    public static final void a(java.util.Collection collection) {
        java.io.File g9;
        if (collection == null || collection.isEmpty()) {
            return;
        }
        if (f29413c == null) {
            b();
        }
        f();
        java.util.ArrayList arrayList = new java.util.ArrayList();
        try {
            java.util.Iterator it = collection.iterator();
            while (it.hasNext()) {
                n2.C2982I.a aVar = (n2.C2982I.a) it.next();
                if (aVar.f() && (g9 = g(aVar.d(), aVar.a(), true)) != null) {
                    arrayList.add(g9);
                    if (aVar.c() != null) {
                        f29411a.k(aVar.c(), g9);
                    } else if (aVar.e() != null) {
                        f29411a.l(aVar.e(), aVar.g(), g9);
                    }
                }
            }
        } catch (java.io.IOException e9) {
            android.util.Log.e(f29412b, "Got unexpected exception:" + e9);
            int size = arrayList.size();
            int i9 = 0;
            while (i9 < size) {
                java.lang.Object obj = arrayList.get(i9);
                i9++;
                java.io.File file = (java.io.File) obj;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (java.lang.Exception unused) {
                    }
                }
            }
            throw new R1.j(e9);
        }
    }

    public static final void b() {
        java.io.File h9 = h();
        if (h9 != null) {
            C7.f.j(h9);
        }
    }

    public static final void c(java.util.UUID callId) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callId, "callId");
        java.io.File i9 = i(callId, false);
        if (i9 != null) {
            C7.f.j(i9);
        }
    }

    public static final n2.C2982I.a d(java.util.UUID callId, android.graphics.Bitmap attachmentBitmap) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callId, "callId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(attachmentBitmap, "attachmentBitmap");
        return new n2.C2982I.a(callId, attachmentBitmap, null);
    }

    public static final n2.C2982I.a e(java.util.UUID callId, android.net.Uri attachmentUri) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callId, "callId");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(attachmentUri, "attachmentUri");
        return new n2.C2982I.a(callId, null, attachmentUri);
    }

    public static final java.io.File f() {
        java.io.File h9 = h();
        if (h9 != null) {
            h9.mkdirs();
        }
        return h9;
    }

    public static final java.io.File g(java.util.UUID callId, java.lang.String str, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callId, "callId");
        java.io.File i9 = i(callId, z9);
        if (i9 == null) {
            return null;
        }
        try {
            return new java.io.File(i9, java.net.URLEncoder.encode(str, "UTF-8"));
        } catch (java.io.UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static final synchronized java.io.File h() {
        java.io.File file;
        synchronized (n2.C2982I.class) {
            try {
                if (f29413c == null) {
                    f29413c = new java.io.File(com.facebook.e.l().getCacheDir(), "com.facebook.NativeAppCallAttachmentStore.files");
                }
                file = f29413c;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public static final java.io.File i(java.util.UUID callId, boolean z9) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callId, "callId");
        if (f29413c == null) {
            return null;
        }
        java.io.File file = new java.io.File(f29413c, callId.toString());
        if (z9 && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static final java.io.File j(java.util.UUID uuid, java.lang.String str) {
        if (n2.W.d0(str) || uuid == null) {
            throw new java.io.FileNotFoundException();
        }
        try {
            return g(uuid, str, false);
        } catch (java.io.IOException unused) {
            throw new java.io.FileNotFoundException();
        }
    }

    private final void k(android.graphics.Bitmap bitmap, java.io.File file) {
        java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file);
        try {
            bitmap.compress(android.graphics.Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        } finally {
            n2.W.j(fileOutputStream);
        }
    }

    private final void l(android.net.Uri uri, boolean z9, java.io.File file) {
        java.io.FileOutputStream fileOutputStream = new java.io.FileOutputStream(file);
        try {
            n2.W.p(!z9 ? new java.io.FileInputStream(uri.getPath()) : com.facebook.e.l().getContentResolver().openInputStream(uri), fileOutputStream);
            n2.W.j(fileOutputStream);
        } catch (java.lang.Throwable th) {
            n2.W.j(fileOutputStream);
            throw th;
        }
    }
}
