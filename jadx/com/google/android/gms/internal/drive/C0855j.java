package com.google.android.gms.internal.drive;

import com.google.android.gms.internal.drive.T0;

/* renamed from: com.google.android.gms.internal.drive.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C0855j extends T0 implements InterfaceC0883s1 {
    private static volatile InterfaceC0904z1 zzhk;
    private static final C0855j zzhp;
    private int zzhd;
    private byte zzhi = 2;
    private int zzhe = 1;
    private String zzhm = "";
    private long zzhn = -1;
    private long zzhg = -1;
    private int zzho = -1;

    /* renamed from: com.google.android.gms.internal.drive.j$a */
    public static final class a extends T0.a implements InterfaceC0883s1 {
        private a() {
            super(C0855j.zzhp);
        }

        public final a s(String str) {
            j();
            ((C0855j) this.f13894b).A(str);
            return this;
        }

        public final a t(long j5) {
            j();
            ((C0855j) this.f13894b).B(j5);
            return this;
        }

        public final a u(long j5) {
            j();
            ((C0855j) this.f13894b).s(j5);
            return this;
        }

        public final a v(int i5) {
            j();
            ((C0855j) this.f13894b).C(1);
            return this;
        }

        public final a w(int i5) {
            j();
            ((C0855j) this.f13894b).D(i5);
            return this;
        }

        /* synthetic */ a(AbstractC0858k abstractC0858k) {
            this();
        }
    }

    static {
        C0855j c0855j = new C0855j();
        zzhp = c0855j;
        T0.l(C0855j.class, c0855j);
    }

    private C0855j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(String str) {
        str.getClass();
        this.zzhd |= 2;
        this.zzhm = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(long j5) {
        this.zzhd |= 4;
        this.zzhn = j5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(int i5) {
        this.zzhd |= 1;
        this.zzhe = i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(int i5) {
        this.zzhd |= 16;
        this.zzho = i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(long j5) {
        this.zzhd |= 8;
        this.zzhg = j5;
    }

    public static a w() {
        return (a) zzhp.q();
    }

    /* JADX WARN: Type inference failed for: r3v13, types: [com.google.android.gms.internal.drive.T0$b, com.google.android.gms.internal.drive.z1] */
    @Override // com.google.android.gms.internal.drive.T0
    protected final Object i(int i5, Object obj, Object obj2) {
        InterfaceC0904z1 interfaceC0904z1;
        AbstractC0858k abstractC0858k = null;
        switch (AbstractC0858k.f14011a[i5 - 1]) {
            case 1:
                return new C0855j();
            case 2:
                return new a(abstractC0858k);
            case 3:
                return T0.j(zzhp, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0004\u0001Ԅ\u0000\u0002Ԉ\u0001\u0003Ԑ\u0002\u0004Ԑ\u0003\u0005\u0004\u0004", new Object[]{"zzhd", "zzhe", "zzhm", "zzhn", "zzhg", "zzho"});
            case 4:
                return zzhp;
            case 5:
                InterfaceC0904z1 interfaceC0904z12 = zzhk;
                if (interfaceC0904z12 != null) {
                    return interfaceC0904z12;
                }
                synchronized (C0855j.class) {
                    try {
                        InterfaceC0904z1 interfaceC0904z13 = zzhk;
                        interfaceC0904z1 = interfaceC0904z13;
                        if (interfaceC0904z13 == null) {
                            ?? bVar = new T0.b(zzhp);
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
