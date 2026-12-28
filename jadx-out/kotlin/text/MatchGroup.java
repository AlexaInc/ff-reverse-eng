package kotlin.text;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes3.dex */
public final class MatchGroup {

    /* renamed from: a, reason: collision with root package name */
    private final java.lang.String f27400a;

    /* renamed from: b, reason: collision with root package name */
    private final kotlin.ranges.IntRange f27401b;

    public MatchGroup(java.lang.String value, kotlin.ranges.IntRange range) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(value, "value");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(range, "range");
        this.f27400a = value;
        this.f27401b = range;
    }

    public final java.lang.String a() {
        return this.f27400a;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kotlin.text.MatchGroup)) {
            return false;
        }
        kotlin.text.MatchGroup matchGroup = (kotlin.text.MatchGroup) obj;
        return kotlin.jvm.internal.Intrinsics.a(this.f27400a, matchGroup.f27400a) && kotlin.jvm.internal.Intrinsics.a(this.f27401b, matchGroup.f27401b);
    }

    public int hashCode() {
        return (this.f27400a.hashCode() * 31) + this.f27401b.hashCode();
    }

    public java.lang.String toString() {
        return "MatchGroup(value=" + this.f27400a + ", range=" + this.f27401b + ')';
    }
}
