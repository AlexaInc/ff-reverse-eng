package g4;

import java.util.Arrays;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class G extends H {

    /* renamed from: a, reason: collision with root package name */
    private final String f18922a;

    G(String str) {
        this.f18922a = str;
    }

    @Override // g4.H
    protected final int a() {
        return 3;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        H h5 = (H) obj;
        h5.a();
        String str = this.f18922a;
        int length = str.length();
        String str2 = ((G) h5).f18922a;
        return length != str2.length() ? str.length() - str2.length() : str.compareTo(str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && G.class == obj.getClass()) {
            return this.f18922a.equals(((G) obj).f18922a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{3, this.f18922a});
    }

    public final String toString() {
        return "\"" + this.f18922a + "\"";
    }
}
