package n2;

import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import com.facebook.FacebookContentProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: n2.I, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2208I {

    /* renamed from: a, reason: collision with root package name */
    public static final C2208I f22403a = new C2208I();

    /* renamed from: b, reason: collision with root package name */
    private static final String f22404b = C2208I.class.getName();

    /* renamed from: c, reason: collision with root package name */
    private static File f22405c;

    /* renamed from: n2.I$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final UUID f22406a;

        /* renamed from: b, reason: collision with root package name */
        private final Bitmap f22407b;

        /* renamed from: c, reason: collision with root package name */
        private final Uri f22408c;

        /* renamed from: d, reason: collision with root package name */
        private final String f22409d;

        /* renamed from: e, reason: collision with root package name */
        private final String f22410e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f22411f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f22412g;

        public a(UUID uuid, Bitmap bitmap, Uri uri) {
            Intrinsics.checkNotNullParameter(uuid, "callId");
            this.f22406a = uuid;
            this.f22407b = bitmap;
            this.f22408c = uri;
            if (uri != null) {
                String scheme = uri.getScheme();
                if (StringsKt.y("content", scheme, true)) {
                    this.f22411f = true;
                    String authority = uri.getAuthority();
                    this.f22412g = (authority == null || StringsKt.J(authority, "media", false, 2, (Object) null)) ? false : true;
                } else if (StringsKt.y("file", uri.getScheme(), true)) {
                    this.f22412g = true;
                } else if (!W.f0(uri)) {
                    throw new R1.j("Unsupported scheme for media Uri : " + scheme);
                }
            } else {
                if (bitmap == null) {
                    throw new R1.j("Cannot share media without a bitmap or Uri set");
                }
                this.f22412g = true;
            }
            String uuid2 = this.f22412g ? UUID.randomUUID().toString() : null;
            this.f22410e = uuid2;
            this.f22409d = !this.f22412g ? String.valueOf(uri) : FacebookContentProvider.f11020a.a(com.facebook.e.m(), uuid, uuid2);
        }

        public final String a() {
            return this.f22410e;
        }

        public final String b() {
            return this.f22409d;
        }

        public final Bitmap c() {
            return this.f22407b;
        }

        public final UUID d() {
            return this.f22406a;
        }

        public final Uri e() {
            return this.f22408c;
        }

        public final boolean f() {
            return this.f22412g;
        }

        public final boolean g() {
            return this.f22411f;
        }
    }

    private C2208I() {
    }

    public static final void a(Collection collection) {
        File g5;
        if (collection == null || collection.isEmpty()) {
            return;
        }
        if (f22405c == null) {
            b();
        }
        f();
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                a aVar = (a) it.next();
                if (aVar.f() && (g5 = g(aVar.d(), aVar.a(), true)) != null) {
                    arrayList.add(g5);
                    if (aVar.c() != null) {
                        f22403a.k(aVar.c(), g5);
                    } else if (aVar.e() != null) {
                        f22403a.l(aVar.e(), aVar.g(), g5);
                    }
                }
            }
        } catch (IOException e5) {
            Log.e(f22404b, "Got unexpected exception:" + e5);
            int size = arrayList.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList.get(i5);
                i5++;
                File file = (File) obj;
                if (file != null) {
                    try {
                        file.delete();
                    } catch (Exception unused) {
                    }
                }
            }
            throw new R1.j(e5);
        }
    }

    public static final void b() {
        File h5 = h();
        if (h5 != null) {
            C7.f.j(h5);
        }
    }

    public static final void c(UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "callId");
        File i5 = i(uuid, false);
        if (i5 != null) {
            C7.f.j(i5);
        }
    }

    public static final a d(UUID uuid, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(uuid, "callId");
        Intrinsics.checkNotNullParameter(bitmap, "attachmentBitmap");
        return new a(uuid, bitmap, null);
    }

    public static final a e(UUID uuid, Uri uri) {
        Intrinsics.checkNotNullParameter(uuid, "callId");
        Intrinsics.checkNotNullParameter(uri, "attachmentUri");
        return new a(uuid, null, uri);
    }

    public static final File f() {
        File h5 = h();
        if (h5 != null) {
            h5.mkdirs();
        }
        return h5;
    }

    public static final File g(UUID uuid, String str, boolean z5) {
        Intrinsics.checkNotNullParameter(uuid, "callId");
        File i5 = i(uuid, z5);
        if (i5 == null) {
            return null;
        }
        try {
            return new File(i5, URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    public static final synchronized File h() {
        File file;
        synchronized (C2208I.class) {
            try {
                if (f22405c == null) {
                    f22405c = new File(com.facebook.e.l().getCacheDir(), "com.facebook.NativeAppCallAttachmentStore.files");
                }
                file = f22405c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public static final File i(UUID uuid, boolean z5) {
        Intrinsics.checkNotNullParameter(uuid, "callId");
        if (f22405c == null) {
            return null;
        }
        File file = new File(f22405c, uuid.toString());
        if (z5 && !file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static final File j(UUID uuid, String str) {
        if (W.d0(str) || uuid == null) {
            throw new FileNotFoundException();
        }
        try {
            return g(uuid, str, false);
        } catch (IOException unused) {
            throw new FileNotFoundException();
        }
    }

    private final void k(Bitmap bitmap, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        } finally {
            W.j(fileOutputStream);
        }
    }

    private final void l(Uri uri, boolean z5, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            W.p(!z5 ? new FileInputStream(uri.getPath()) : com.facebook.e.l().getContentResolver().openInputStream(uri), fileOutputStream);
            W.j(fileOutputStream);
        } catch (Throwable th) {
            W.j(fileOutputStream);
            throw th;
        }
    }
}
