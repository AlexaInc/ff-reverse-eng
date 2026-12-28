package P0;

import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Build;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: P0.d, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0283d {

    /* renamed from: j, reason: collision with root package name */
    public static final a f1847j = new a(null);

    /* renamed from: k, reason: collision with root package name */
    public static final C0283d f1848k = new C0283d(null, false, false, false, 15, null);

    /* renamed from: a, reason: collision with root package name */
    private final EnumC0300v f1849a;

    /* renamed from: b, reason: collision with root package name */
    private final Z0.x f1850b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f1851c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f1852d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f1853e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f1854f;

    /* renamed from: g, reason: collision with root package name */
    private final long f1855g;

    /* renamed from: h, reason: collision with root package name */
    private final long f1856h;

    /* renamed from: i, reason: collision with root package name */
    private final Set f1857i;

    /* renamed from: P0.d$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* renamed from: P0.d$b */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final Uri f1858a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f1859b;

        public b(Uri uri, boolean z5) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            this.f1858a = uri;
            this.f1859b = z5;
        }

        public final Uri a() {
            return this.f1858a;
        }

        public final boolean b() {
            return this.f1859b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!Intrinsics.a(b.class, obj != null ? obj.getClass() : null)) {
                return false;
            }
            Intrinsics.d(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
            b bVar = (b) obj;
            return Intrinsics.a(this.f1858a, bVar.f1858a) && this.f1859b == bVar.f1859b;
        }

        public int hashCode() {
            return (this.f1858a.hashCode() * 31) + AbstractC0284e.a(this.f1859b);
        }
    }

    public /* synthetic */ C0283d(EnumC0300v enumC0300v, boolean z5, boolean z6, boolean z7, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? EnumC0300v.NOT_REQUIRED : enumC0300v, (i5 & 2) != 0 ? false : z5, (i5 & 4) != 0 ? false : z6, (i5 & 8) != 0 ? false : z7);
    }

    public final long a() {
        return this.f1856h;
    }

    public final long b() {
        return this.f1855g;
    }

    public final Set c() {
        return this.f1857i;
    }

    public final NetworkRequest d() {
        return this.f1850b.b();
    }

    public final Z0.x e() {
        return this.f1850b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.a(C0283d.class, obj.getClass())) {
            return false;
        }
        C0283d c0283d = (C0283d) obj;
        if (this.f1851c == c0283d.f1851c && this.f1852d == c0283d.f1852d && this.f1853e == c0283d.f1853e && this.f1854f == c0283d.f1854f && this.f1855g == c0283d.f1855g && this.f1856h == c0283d.f1856h && Intrinsics.a(d(), c0283d.d()) && this.f1849a == c0283d.f1849a) {
            return Intrinsics.a(this.f1857i, c0283d.f1857i);
        }
        return false;
    }

    public final EnumC0300v f() {
        return this.f1849a;
    }

    public final boolean g() {
        return Build.VERSION.SDK_INT < 24 || !this.f1857i.isEmpty();
    }

    public final boolean h() {
        return this.f1853e;
    }

    public int hashCode() {
        int hashCode = ((((((((this.f1849a.hashCode() * 31) + (this.f1851c ? 1 : 0)) * 31) + (this.f1852d ? 1 : 0)) * 31) + (this.f1853e ? 1 : 0)) * 31) + (this.f1854f ? 1 : 0)) * 31;
        long j5 = this.f1855g;
        int i5 = (hashCode + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.f1856h;
        int hashCode2 = (((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + this.f1857i.hashCode()) * 31;
        NetworkRequest d5 = d();
        return hashCode2 + (d5 != null ? d5.hashCode() : 0);
    }

    public final boolean i() {
        return this.f1851c;
    }

    public final boolean j() {
        return this.f1852d;
    }

    public final boolean k() {
        return this.f1854f;
    }

    public String toString() {
        return "Constraints{requiredNetworkType=" + this.f1849a + ", requiresCharging=" + this.f1851c + ", requiresDeviceIdle=" + this.f1852d + ", requiresBatteryNotLow=" + this.f1853e + ", requiresStorageNotLow=" + this.f1854f + ", contentTriggerUpdateDelayMillis=" + this.f1855g + ", contentTriggerMaxDelayMillis=" + this.f1856h + ", contentUriTriggers=" + this.f1857i + ", }";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0283d(EnumC0300v enumC0300v, boolean z5, boolean z6, boolean z7) {
        this(enumC0300v, z5, false, z6, z7);
        Intrinsics.checkNotNullParameter(enumC0300v, "requiredNetworkType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0283d(EnumC0300v enumC0300v, boolean z5, boolean z6, boolean z7, boolean z8) {
        this(enumC0300v, z5, z6, z7, z8, -1L, 0L, null, 192, null);
        Intrinsics.checkNotNullParameter(enumC0300v, "requiredNetworkType");
    }

    public /* synthetic */ C0283d(EnumC0300v enumC0300v, boolean z5, boolean z6, boolean z7, boolean z8, long j5, long j6, Set set, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? EnumC0300v.NOT_REQUIRED : enumC0300v, (i5 & 2) != 0 ? false : z5, (i5 & 4) != 0 ? false : z6, (i5 & 8) != 0 ? false : z7, (i5 & 16) != 0 ? false : z8, (i5 & 32) != 0 ? -1L : j5, (i5 & 64) != 0 ? -1L : j6, (i5 & 128) != 0 ? kotlin.collections.L.e() : set);
    }

    public C0283d(EnumC0300v enumC0300v, boolean z5, boolean z6, boolean z7, boolean z8, long j5, long j6, Set set) {
        Intrinsics.checkNotNullParameter(enumC0300v, "requiredNetworkType");
        Intrinsics.checkNotNullParameter(set, "contentUriTriggers");
        this.f1850b = new Z0.x(null, 1, null);
        this.f1849a = enumC0300v;
        this.f1851c = z5;
        this.f1852d = z6;
        this.f1853e = z7;
        this.f1854f = z8;
        this.f1855g = j5;
        this.f1856h = j6;
        this.f1857i = set;
    }

    public C0283d(Z0.x xVar, EnumC0300v enumC0300v, boolean z5, boolean z6, boolean z7, boolean z8, long j5, long j6, Set set) {
        Intrinsics.checkNotNullParameter(xVar, "requiredNetworkRequestCompat");
        Intrinsics.checkNotNullParameter(enumC0300v, "requiredNetworkType");
        Intrinsics.checkNotNullParameter(set, "contentUriTriggers");
        this.f1850b = xVar;
        this.f1849a = enumC0300v;
        this.f1851c = z5;
        this.f1852d = z6;
        this.f1853e = z7;
        this.f1854f = z8;
        this.f1855g = j5;
        this.f1856h = j6;
        this.f1857i = set;
    }

    public C0283d(C0283d c0283d) {
        Intrinsics.checkNotNullParameter(c0283d, "other");
        this.f1851c = c0283d.f1851c;
        this.f1852d = c0283d.f1852d;
        this.f1850b = c0283d.f1850b;
        this.f1849a = c0283d.f1849a;
        this.f1853e = c0283d.f1853e;
        this.f1854f = c0283d.f1854f;
        this.f1857i = c0283d.f1857i;
        this.f1855g = c0283d.f1855g;
        this.f1856h = c0283d.f1856h;
    }
}
