package o6;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private boolean f29771a;

    public e(boolean z9) {
        this.f29771a = z9;
    }

    public boolean equals(java.lang.Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f29771a == ((o6.e) obj).f29771a;
    }

    public int hashCode() {
        return this.f29771a ? 1 : 0;
    }

    public java.lang.String toString() {
        return "LineFriendshipStatus{friendFlag=" + this.f29771a + '}';
    }
}
