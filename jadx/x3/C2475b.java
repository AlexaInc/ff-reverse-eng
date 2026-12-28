package x3;

import com.google.android.gms.common.api.a;
import z3.AbstractC2544i;

/* renamed from: x3.b, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2475b {

    /* renamed from: a, reason: collision with root package name */
    private final int f23934a;

    /* renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.api.a f23935b;

    /* renamed from: c, reason: collision with root package name */
    private final a.d f23936c;

    /* renamed from: d, reason: collision with root package name */
    private final String f23937d;

    private C2475b(com.google.android.gms.common.api.a aVar, a.d dVar, String str) {
        this.f23935b = aVar;
        this.f23936c = dVar;
        this.f23937d = str;
        this.f23934a = AbstractC2544i.b(aVar, dVar, str);
    }

    public static C2475b a(com.google.android.gms.common.api.a aVar, a.d dVar, String str) {
        return new C2475b(aVar, dVar, str);
    }

    public final String b() {
        return this.f23935b.c();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2475b)) {
            return false;
        }
        C2475b c2475b = (C2475b) obj;
        return AbstractC2544i.a(this.f23935b, c2475b.f23935b) && AbstractC2544i.a(this.f23936c, c2475b.f23936c) && AbstractC2544i.a(this.f23937d, c2475b.f23937d);
    }

    public final int hashCode() {
        return this.f23934a;
    }
}
