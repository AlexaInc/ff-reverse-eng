package T5;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    private final T5.EnumC0634j f4597a;

    /* renamed from: b, reason: collision with root package name */
    private final T5.C f4598b;

    /* renamed from: c, reason: collision with root package name */
    private final T5.C0626b f4599c;

    public y(T5.EnumC0634j eventType, T5.C sessionData, T5.C0626b applicationInfo) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(eventType, "eventType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(sessionData, "sessionData");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(applicationInfo, "applicationInfo");
        this.f4597a = eventType;
        this.f4598b = sessionData;
        this.f4599c = applicationInfo;
    }

    public final T5.C0626b a() {
        return this.f4599c;
    }

    public final T5.EnumC0634j b() {
        return this.f4597a;
    }

    public final T5.C c() {
        return this.f4598b;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof T5.y)) {
            return false;
        }
        T5.y yVar = (T5.y) obj;
        return this.f4597a == yVar.f4597a && kotlin.jvm.internal.Intrinsics.a(this.f4598b, yVar.f4598b) && kotlin.jvm.internal.Intrinsics.a(this.f4599c, yVar.f4599c);
    }

    public int hashCode() {
        return (((this.f4597a.hashCode() * 31) + this.f4598b.hashCode()) * 31) + this.f4599c.hashCode();
    }

    public java.lang.String toString() {
        return "SessionEvent(eventType=" + this.f4597a + ", sessionData=" + this.f4598b + ", applicationInfo=" + this.f4599c + ')';
    }
}
