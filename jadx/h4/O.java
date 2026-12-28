package h4;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import z3.AbstractC2544i;
import z3.AbstractC2546k;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class O {

    /* renamed from: a, reason: collision with root package name */
    private final String f19139a;

    /* renamed from: b, reason: collision with root package name */
    private final Status f19140b;

    private O(Status status, String str) {
        this.f19140b = status;
        this.f19139a = str;
    }

    public static O b(Status status) {
        AbstractC2546k.a(!status.N2());
        return new O(status, null);
    }

    public static O c(String str) {
        return new O(Status.f12719f, str);
    }

    public final PendingIntent a() {
        return this.f19140b.J2();
    }

    public final String d() {
        return this.f19139a;
    }

    public final boolean e() {
        return this.f19140b.N2();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O)) {
            return false;
        }
        O o5 = (O) obj;
        return AbstractC2544i.a(this.f19140b, o5.f19140b) && AbstractC2544i.a(this.f19139a, o5.f19139a);
    }

    public final int hashCode() {
        return AbstractC2544i.b(this.f19140b, this.f19139a);
    }

    public final String toString() {
        return AbstractC2544i.c(this).a("status", this.f19140b).a("gameRunToken", this.f19139a).toString();
    }
}
