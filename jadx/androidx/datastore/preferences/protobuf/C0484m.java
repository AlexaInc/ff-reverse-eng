package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0490t;
import java.util.Collections;
import java.util.Map;

/* renamed from: androidx.datastore.preferences.protobuf.m, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C0484m {

    /* renamed from: b, reason: collision with root package name */
    private static volatile C0484m f6621b;

    /* renamed from: c, reason: collision with root package name */
    static final C0484m f6622c = new C0484m(true);

    /* renamed from: a, reason: collision with root package name */
    private final Map f6623a = Collections.EMPTY_MAP;

    /* renamed from: androidx.datastore.preferences.protobuf.m$a */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Object f6624a;

        /* renamed from: b, reason: collision with root package name */
        private final int f6625b;

        a(Object obj, int i5) {
            this.f6624a = obj;
            this.f6625b = i5;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f6624a == aVar.f6624a && this.f6625b == aVar.f6625b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f6624a) * 65535) + this.f6625b;
        }
    }

    C0484m(boolean z5) {
    }

    public static C0484m b() {
        C0484m c0484m;
        if (U.f6462d) {
            return f6622c;
        }
        C0484m c0484m2 = f6621b;
        if (c0484m2 != null) {
            return c0484m2;
        }
        synchronized (C0484m.class) {
            try {
                c0484m = f6621b;
                if (c0484m == null) {
                    c0484m = AbstractC0483l.a();
                    f6621b = c0484m;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0484m;
    }

    public AbstractC0490t.c a(J j5, int i5) {
        android.support.v4.media.session.b.a(this.f6623a.get(new a(j5, i5)));
        return null;
    }
}
