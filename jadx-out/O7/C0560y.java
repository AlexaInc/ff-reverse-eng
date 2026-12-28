package O7;

/* renamed from: O7.y, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
final class C0560y {

    /* renamed from: a, reason: collision with root package name */
    public final java.lang.Object f3162a;

    /* renamed from: b, reason: collision with root package name */
    public final O7.InterfaceC0536k f3163b;

    /* renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3164c;

    /* renamed from: d, reason: collision with root package name */
    public final java.lang.Object f3165d;

    /* renamed from: e, reason: collision with root package name */
    public final java.lang.Throwable f3166e;

    public C0560y(java.lang.Object obj, O7.InterfaceC0536k interfaceC0536k, kotlin.jvm.functions.Function1 function1, java.lang.Object obj2, java.lang.Throwable th) {
        this.f3162a = obj;
        this.f3163b = interfaceC0536k;
        this.f3164c = function1;
        this.f3165d = obj2;
        this.f3166e = th;
    }

    public static /* synthetic */ O7.C0560y b(O7.C0560y c0560y, java.lang.Object obj, O7.InterfaceC0536k interfaceC0536k, kotlin.jvm.functions.Function1 function1, java.lang.Object obj2, java.lang.Throwable th, int i9, java.lang.Object obj3) {
        if ((i9 & 1) != 0) {
            obj = c0560y.f3162a;
        }
        if ((i9 & 2) != 0) {
            interfaceC0536k = c0560y.f3163b;
        }
        if ((i9 & 4) != 0) {
            function1 = c0560y.f3164c;
        }
        if ((i9 & 8) != 0) {
            obj2 = c0560y.f3165d;
        }
        if ((i9 & 16) != 0) {
            th = c0560y.f3166e;
        }
        java.lang.Throwable th2 = th;
        kotlin.jvm.functions.Function1 function12 = function1;
        return c0560y.a(obj, interfaceC0536k, function12, obj2, th2);
    }

    public final O7.C0560y a(java.lang.Object obj, O7.InterfaceC0536k interfaceC0536k, kotlin.jvm.functions.Function1 function1, java.lang.Object obj2, java.lang.Throwable th) {
        return new O7.C0560y(obj, interfaceC0536k, function1, obj2, th);
    }

    public final boolean c() {
        return this.f3166e != null;
    }

    public final void d(O7.C0540m c0540m, java.lang.Throwable th) {
        O7.InterfaceC0536k interfaceC0536k = this.f3163b;
        if (interfaceC0536k != null) {
            c0540m.j(interfaceC0536k, th);
        }
        kotlin.jvm.functions.Function1 function1 = this.f3164c;
        if (function1 != null) {
            c0540m.k(function1, th);
        }
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O7.C0560y)) {
            return false;
        }
        O7.C0560y c0560y = (O7.C0560y) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f3162a, c0560y.f3162a) && kotlin.jvm.internal.Intrinsics.a(this.f3163b, c0560y.f3163b) && kotlin.jvm.internal.Intrinsics.a(this.f3164c, c0560y.f3164c) && kotlin.jvm.internal.Intrinsics.a(this.f3165d, c0560y.f3165d) && kotlin.jvm.internal.Intrinsics.a(this.f3166e, c0560y.f3166e);
    }

    public int hashCode() {
        java.lang.Object obj = this.f3162a;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        O7.InterfaceC0536k interfaceC0536k = this.f3163b;
        int hashCode2 = (hashCode + (interfaceC0536k == null ? 0 : interfaceC0536k.hashCode())) * 31;
        kotlin.jvm.functions.Function1 function1 = this.f3164c;
        int hashCode3 = (hashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        java.lang.Object obj2 = this.f3165d;
        int hashCode4 = (hashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        java.lang.Throwable th = this.f3166e;
        return hashCode4 + (th != null ? th.hashCode() : 0);
    }

    public java.lang.String toString() {
        return "CompletedContinuation(result=" + this.f3162a + ", cancelHandler=" + this.f3163b + ", onCancellation=" + this.f3164c + ", idempotentResume=" + this.f3165d + ", cancelCause=" + this.f3166e + ')';
    }

    public /* synthetic */ C0560y(java.lang.Object obj, O7.InterfaceC0536k interfaceC0536k, kotlin.jvm.functions.Function1 function1, java.lang.Object obj2, java.lang.Throwable th, int i9, kotlin.jvm.internal.DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i9 & 2) != 0 ? null : interfaceC0536k, (i9 & 4) != 0 ? null : function1, (i9 & 8) != 0 ? null : obj2, (i9 & 16) != 0 ? null : th);
    }
}
