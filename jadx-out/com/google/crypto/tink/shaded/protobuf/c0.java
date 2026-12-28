package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class c0 implements com.google.crypto.tink.shaded.protobuf.M {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.crypto.tink.shaded.protobuf.O f21567a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.String f21568b;

    /* renamed from: c, reason: collision with root package name */
    private final java.lang.Object[] f21569c;

    /* renamed from: d, reason: collision with root package name */
    private final int f21570d;

    c0(com.google.crypto.tink.shaded.protobuf.O o9, java.lang.String str, java.lang.Object[] objArr) {
        this.f21567a = o9;
        this.f21568b = str;
        this.f21569c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f21570d = charAt;
            return;
        }
        int i9 = charAt & 8191;
        int i10 = 13;
        int i11 = 1;
        while (true) {
            int i12 = i11 + 1;
            char charAt2 = str.charAt(i11);
            if (charAt2 < 55296) {
                this.f21570d = i9 | (charAt2 << i10);
                return;
            } else {
                i9 |= (charAt2 & 8191) << i10;
                i10 += 13;
                i11 = i12;
            }
        }
    }

    java.lang.Object[] a() {
        return this.f21569c;
    }

    java.lang.String b() {
        return this.f21568b;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.M
    public com.google.crypto.tink.shaded.protobuf.O getDefaultInstance() {
        return this.f21567a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.M
    public com.google.crypto.tink.shaded.protobuf.Z getSyntax() {
        return (this.f21570d & 1) == 1 ? com.google.crypto.tink.shaded.protobuf.Z.PROTO2 : com.google.crypto.tink.shaded.protobuf.Z.PROTO3;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.M
    public boolean isMessageSetWireFormat() {
        return (this.f21570d & 2) == 2;
    }
}
