package androidx.datastore.preferences.protobuf;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class W implements H {

    /* renamed from: a, reason: collision with root package name */
    private final J f6468a;

    /* renamed from: b, reason: collision with root package name */
    private final String f6469b;

    /* renamed from: c, reason: collision with root package name */
    private final Object[] f6470c;

    /* renamed from: d, reason: collision with root package name */
    private final int f6471d;

    W(J j5, String str, Object[] objArr) {
        this.f6468a = j5;
        this.f6469b = str;
        this.f6470c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f6471d = charAt;
            return;
        }
        int i5 = charAt & 8191;
        int i6 = 13;
        int i7 = 1;
        while (true) {
            int i8 = i7 + 1;
            char charAt2 = str.charAt(i7);
            if (charAt2 < 55296) {
                this.f6471d = i5 | (charAt2 << i6);
                return;
            } else {
                i5 |= (charAt2 & 8191) << i6;
                i6 += 13;
                i7 = i8;
            }
        }
    }

    Object[] a() {
        return this.f6470c;
    }

    String b() {
        return this.f6469b;
    }

    @Override // androidx.datastore.preferences.protobuf.H
    public J getDefaultInstance() {
        return this.f6468a;
    }

    @Override // androidx.datastore.preferences.protobuf.H
    public T getSyntax() {
        int i5 = this.f6471d;
        return (i5 & 1) != 0 ? T.PROTO2 : (i5 & 4) == 4 ? T.EDITIONS : T.PROTO3;
    }

    @Override // androidx.datastore.preferences.protobuf.H
    public boolean isMessageSetWireFormat() {
        return (this.f6471d & 2) == 2;
    }
}
