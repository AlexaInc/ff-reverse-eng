package com.squareup.wire;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final o8.InterfaceC3067g f22738a;

    /* renamed from: b, reason: collision with root package name */
    private long f22739b = 0;

    /* renamed from: c, reason: collision with root package name */
    private long f22740c = Long.MAX_VALUE;

    /* renamed from: d, reason: collision with root package name */
    private int f22741d = 2;

    /* renamed from: e, reason: collision with root package name */
    private int f22742e = -1;

    /* renamed from: f, reason: collision with root package name */
    private long f22743f = -1;

    public f(o8.InterfaceC3067g interfaceC3067g) {
        this.f22738a = interfaceC3067g;
    }

    private void a(int i9) {
        if (this.f22741d == i9) {
            this.f22741d = 6;
            return;
        }
        long j9 = this.f22739b;
        long j10 = this.f22740c;
        if (j9 > j10) {
            throw new java.io.IOException("Expected to end at " + this.f22740c + " but was " + this.f22739b);
        }
        if (j9 != j10) {
            this.f22741d = 7;
            return;
        }
        this.f22740c = this.f22743f;
        this.f22743f = -1L;
        this.f22741d = 6;
    }

    private long b() {
        if (this.f22741d != 2) {
            throw new java.net.ProtocolException("Expected LENGTH_DELIMITED but was " + this.f22741d);
        }
        long j9 = this.f22740c - this.f22739b;
        this.f22738a.q2(j9);
        this.f22741d = 6;
        this.f22739b = this.f22740c;
        this.f22740c = this.f22743f;
        this.f22743f = -1L;
        return j9;
    }

    private int c() {
        int i9;
        this.f22739b++;
        byte readByte = this.f22738a.readByte();
        if (readByte >= 0) {
            return readByte;
        }
        int i10 = readByte & Byte.MAX_VALUE;
        this.f22739b++;
        byte readByte2 = this.f22738a.readByte();
        if (readByte2 >= 0) {
            i9 = readByte2 << 7;
        } else {
            i10 |= (readByte2 & Byte.MAX_VALUE) << 7;
            this.f22739b++;
            byte readByte3 = this.f22738a.readByte();
            if (readByte3 >= 0) {
                i9 = readByte3 << 14;
            } else {
                i10 |= (readByte3 & Byte.MAX_VALUE) << 14;
                this.f22739b++;
                byte readByte4 = this.f22738a.readByte();
                if (readByte4 < 0) {
                    int i11 = i10 | ((readByte4 & Byte.MAX_VALUE) << 21);
                    this.f22739b++;
                    byte readByte5 = this.f22738a.readByte();
                    int i12 = i11 | (readByte5 << 28);
                    if (readByte5 < 0) {
                        for (int i13 = 0; i13 < 5; i13++) {
                            this.f22739b++;
                            if (this.f22738a.readByte() < 0) {
                            }
                        }
                        throw new java.net.ProtocolException("Malformed VARINT");
                    }
                    return i12;
                }
                i9 = readByte4 << 21;
            }
        }
        return i10 | i9;
    }

    public o8.C3068h d() {
        return this.f22738a.I(b());
    }

    public int e() {
        int i9 = this.f22741d;
        if (i9 != 5 && i9 != 2) {
            throw new java.net.ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.f22741d);
        }
        this.f22738a.q2(4L);
        this.f22739b += 4;
        int D12 = this.f22738a.D1();
        a(5);
        return D12;
    }

    public long f() {
        int i9 = this.f22741d;
        if (i9 != 1 && i9 != 2) {
            throw new java.net.ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.f22741d);
        }
        this.f22738a.q2(8L);
        this.f22739b += 8;
        long b22 = this.f22738a.b2();
        a(1);
        return b22;
    }

    public java.lang.String g() {
        return this.f22738a.y(b());
    }

    public int h() {
        int i9 = this.f22741d;
        if (i9 == 0 || i9 == 2) {
            int c9 = c();
            a(0);
            return c9;
        }
        throw new java.net.ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.f22741d);
    }

    public long i() {
        int i9 = this.f22741d;
        if (i9 != 0 && i9 != 2) {
            throw new java.net.ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.f22741d);
        }
        long j9 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            this.f22739b++;
            j9 |= (r4 & Byte.MAX_VALUE) << i10;
            if ((this.f22738a.readByte() & 128) == 0) {
                a(0);
                return j9;
            }
        }
        throw new java.net.ProtocolException("WireInput encountered a malformed varint");
    }
}
