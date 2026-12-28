package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.T0;

/* renamed from: com.google.android.gms.internal.drive.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0849h extends T0 implements InterfaceC0883s1 {
    private static final C0849h zzhj;
    private static volatile InterfaceC0904z1 zzhk;
    private int zzhd;
    private byte zzhi = 2;
    private int zzhe = 1;
    private long zzhf = -1;
    private long zzhg = -1;
    private long zzhh = -1;

    /* renamed from: com.google.android.gms.internal.drive.h$a */
    public static final class a extends T0.a implements InterfaceC0883s1 {
        private a() {
            super(C0849h.zzhj);
        }

        public final a s(long j5) {
            j();
            ((C0849h) this.f13894b).s(j5);
            return this;
        }

        public final a t(long j5) {
            j();
            ((C0849h) this.f13894b).t(j5);
            return this;
        }

        public final a u(long j5) {
            j();
            ((C0849h) this.f13894b).y(j5);
            return this;
        }

        public final a v(int i5) {
            j();
            ((C0849h) this.f13894b).B(1);
            return this;
        }

        /* synthetic */ a(AbstractC0852i abstractC0852i) {
            this();
        }
    }

    static {
        C0849h c0849h = new C0849h();
        zzhj = c0849h;
        T0.l(C0849h.class, c0849h);
    }

    private C0849h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(int i5) {
        this.zzhd |= 1;
        this.zzhe = i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(long j5) {
        this.zzhd |= 2;
        this.zzhf = j5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(long j5) {
        this.zzhd |= 4;
        this.zzhg = j5;
    }

    public static a w() {
        return (a) zzhj.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(long j5) {
        this.zzhd |= 8;
        this.zzhh = j5;
    }

    /* JADX WARN: Type inference failed for: r3v13, types: [com.google.android.gms.internal.drive.T0$b, com.google.android.gms.internal.drive.z1] */
    @Override // com.google.android.gms.internal.drive.T0
    protected final Object i(int i5, Object obj, Object obj2) {
        InterfaceC0904z1 interfaceC0904z1;
        AbstractC0852i abstractC0852i = null;
        switch (AbstractC0852i.f13986a[i5 - 1]) {
            case 1:
                return new C0849h();
            case 2:
                return new a(abstractC0852i);
            case 3:
                return T0.j(zzhj, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0004\u0001Ԅ\u0000\u0002Ԑ\u0001\u0003Ԑ\u0002\u0004Ԑ\u0003", new Object[]{"zzhd", "zzhe", "zzhf", "zzhg", "zzhh"});
            case 4:
                return zzhj;
            case 5:
                InterfaceC0904z1 interfaceC0904z12 = zzhk;
                if (interfaceC0904z12 != null) {
                    return interfaceC0904z12;
                }
                synchronized (C0849h.class) {
                    try {
                        InterfaceC0904z1 interfaceC0904z13 = zzhk;
                        interfaceC0904z1 = interfaceC0904z13;
                        if (interfaceC0904z13 == null) {
                            ?? bVar = new T0.b(zzhj);
                            zzhk = bVar;
                            interfaceC0904z1 = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return interfaceC0904z1;
            case 6:
                return Byte.valueOf(this.zzhi);
            case 7:
                this.zzhi = (byte) (obj != null ? 1 : 0);
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
