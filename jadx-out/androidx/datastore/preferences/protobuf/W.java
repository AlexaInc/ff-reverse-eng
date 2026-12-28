package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_apk/classes.dex */
final class W implements androidx.datastore.preferences.protobuf.H {

    /* renamed from: a, reason: collision with root package name */
    private final androidx.datastore.preferences.protobuf.J f9434a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f9435b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object[] f9436c;

    /* renamed from: d, reason: collision with root package name */
    private final int f9437d;

    W(androidx.datastore.preferences.protobuf.J j9, java.lang.String str, java.lang.Object[] objArr) {
        this.f9434a = j9;
        this.f9435b = str;
        this.f9436c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f9437d = charAt;
            return;
        }
        int i9 = charAt & 8191;
        int i10 = 13;
        int i11 = 1;
        while (true) {
            int i12 = i11 + 1;
            char charAt2 = str.charAt(i11);
            if (charAt2 < 55296) {
                this.f9437d = i9 | (charAt2 << i10);
                return;
            } else {
                i9 |= (charAt2 & 8191) << i10;
                i10 += 13;
                i11 = i12;
            }
        }
    }

    java.lang.Object[] a() {
        return this.f9436c;
    }

    java.lang.String b() {
        return this.f9435b;
    }

    @Override // androidx.datastore.preferences.protobuf.H
    public androidx.datastore.preferences.protobuf.J getDefaultInstance() {
        return this.f9434a;
    }

    @Override // androidx.datastore.preferences.protobuf.H
    public androidx.datastore.preferences.protobuf.T getSyntax() {
        int i9 = this.f9437d;
        return (i9 & 1) != 0 ? androidx.datastore.preferences.protobuf.T.PROTO2 : (i9 & 4) == 4 ? androidx.datastore.preferences.protobuf.T.EDITIONS : androidx.datastore.preferences.protobuf.T.PROTO3;
    }

    @Override // androidx.datastore.preferences.protobuf.H
    public boolean isMessageSetWireFormat() {
        return (this.f9437d & 2) == 2;
    }
}
