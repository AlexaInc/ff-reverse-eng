package s8;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private java.lang.String f30760a;

    /* renamed from: b, reason: collision with root package name */
    private int f30761b = 0;

    public p(java.lang.String str) {
        this.f30760a = str;
    }

    public boolean a() {
        return this.f30761b != -1;
    }

    public java.lang.String b() {
        int i9 = this.f30761b;
        if (i9 == -1) {
            return null;
        }
        int indexOf = this.f30760a.indexOf(46, i9);
        if (indexOf == -1) {
            java.lang.String substring = this.f30760a.substring(this.f30761b);
            this.f30761b = -1;
            return substring;
        }
        java.lang.String substring2 = this.f30760a.substring(this.f30761b, indexOf);
        this.f30761b = indexOf + 1;
        return substring2;
    }
}
