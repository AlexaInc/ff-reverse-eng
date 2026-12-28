package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.h, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1209h extends com.google.android.gms.internal.drive.T0 implements com.google.android.gms.internal.drive.InterfaceC1243s1 {
    private static final com.google.android.gms.internal.drive.C1209h zzhj;
    private static volatile com.google.android.gms.internal.drive.InterfaceC1264z1 zzhk;
    private int zzhd;
    private byte zzhi = 2;
    private int zzhe = 1;
    private long zzhf = -1;
    private long zzhg = -1;
    private long zzhh = -1;

    /* renamed from: com.google.android.gms.internal.drive.h$a */
    public static final class a extends com.google.android.gms.internal.drive.T0.a implements com.google.android.gms.internal.drive.InterfaceC1243s1 {
        private a() {
            super(com.google.android.gms.internal.drive.C1209h.zzhj);
        }

        public final com.google.android.gms.internal.drive.C1209h.a s(long j9) {
            j();
            ((com.google.android.gms.internal.drive.C1209h) this.f16977b).s(j9);
            return this;
        }

        public final com.google.android.gms.internal.drive.C1209h.a t(long j9) {
            j();
            ((com.google.android.gms.internal.drive.C1209h) this.f16977b).t(j9);
            return this;
        }

        public final com.google.android.gms.internal.drive.C1209h.a u(long j9) {
            j();
            ((com.google.android.gms.internal.drive.C1209h) this.f16977b).y(j9);
            return this;
        }

        public final com.google.android.gms.internal.drive.C1209h.a v(int i9) {
            j();
            ((com.google.android.gms.internal.drive.C1209h) this.f16977b).B(1);
            return this;
        }

        /* synthetic */ a(com.google.android.gms.internal.drive.AbstractC1212i abstractC1212i) {
            this();
        }
    }

    static {
        com.google.android.gms.internal.drive.C1209h c1209h = new com.google.android.gms.internal.drive.C1209h();
        zzhj = c1209h;
        com.google.android.gms.internal.drive.T0.l(com.google.android.gms.internal.drive.C1209h.class, c1209h);
    }

    private C1209h() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(int i9) {
        this.zzhd |= 1;
        this.zzhe = i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(long j9) {
        this.zzhd |= 2;
        this.zzhf = j9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void t(long j9) {
        this.zzhd |= 4;
        this.zzhg = j9;
    }

    public static com.google.android.gms.internal.drive.C1209h.a w() {
        return (com.google.android.gms.internal.drive.C1209h.a) zzhj.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void y(long j9) {
        this.zzhd |= 8;
        this.zzhh = j9;
    }

    /* JADX WARN: Type inference failed for: r3v13, types: [com.google.android.gms.internal.drive.T0$b, com.google.android.gms.internal.drive.z1] */
    @Override // com.google.android.gms.internal.drive.T0
    protected final java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2) {
        com.google.android.gms.internal.drive.InterfaceC1264z1 interfaceC1264z1;
        com.google.android.gms.internal.drive.AbstractC1212i abstractC1212i = null;
        switch (com.google.android.gms.internal.drive.AbstractC1212i.f17069a[i9 - 1]) {
            case 1:
                return new com.google.android.gms.internal.drive.C1209h();
            case 2:
                return new com.google.android.gms.internal.drive.C1209h.a(abstractC1212i);
            case 3:
                return com.google.android.gms.internal.drive.T0.j(zzhj, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0004\u0001Ԅ\u0000\u0002Ԑ\u0001\u0003Ԑ\u0002\u0004Ԑ\u0003", new java.lang.Object[]{"zzhd", "zzhe", "zzhf", "zzhg", "zzhh"});
            case 4:
                return zzhj;
            case 5:
                com.google.android.gms.internal.drive.InterfaceC1264z1 interfaceC1264z12 = zzhk;
                if (interfaceC1264z12 != null) {
                    return interfaceC1264z12;
                }
                synchronized (com.google.android.gms.internal.drive.C1209h.class) {
                    try {
                        com.google.android.gms.internal.drive.InterfaceC1264z1 interfaceC1264z13 = zzhk;
                        interfaceC1264z1 = interfaceC1264z13;
                        if (interfaceC1264z13 == null) {
                            ?? bVar = new com.google.android.gms.internal.drive.T0.b(zzhj);
                            zzhk = bVar;
                            interfaceC1264z1 = bVar;
                        }
                    } catch (java.lang.Throwable th) {
                        throw th;
                    }
                }
                return interfaceC1264z1;
            case 6:
                return java.lang.Byte.valueOf(this.zzhi);
            case 7:
                this.zzhi = (byte) (obj != null ? 1 : 0);
                return null;
            default:
                throw new java.lang.UnsupportedOperationException();
        }
    }
}
