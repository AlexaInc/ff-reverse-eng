package com.google.android.gms.internal.drive;

/* renamed from: com.google.android.gms.internal.drive.j, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1215j extends com.google.android.gms.internal.drive.T0 implements com.google.android.gms.internal.drive.InterfaceC1243s1 {
    private static volatile com.google.android.gms.internal.drive.InterfaceC1264z1 zzhk;
    private static final com.google.android.gms.internal.drive.C1215j zzhp;
    private int zzhd;
    private byte zzhi = 2;
    private int zzhe = 1;
    private java.lang.String zzhm = "";
    private long zzhn = -1;
    private long zzhg = -1;
    private int zzho = -1;

    /* renamed from: com.google.android.gms.internal.drive.j$a */
    public static final class a extends com.google.android.gms.internal.drive.T0.a implements com.google.android.gms.internal.drive.InterfaceC1243s1 {
        private a() {
            super(com.google.android.gms.internal.drive.C1215j.zzhp);
        }

        public final com.google.android.gms.internal.drive.C1215j.a s(java.lang.String str) {
            j();
            ((com.google.android.gms.internal.drive.C1215j) this.f16977b).A(str);
            return this;
        }

        public final com.google.android.gms.internal.drive.C1215j.a t(long j9) {
            j();
            ((com.google.android.gms.internal.drive.C1215j) this.f16977b).B(j9);
            return this;
        }

        public final com.google.android.gms.internal.drive.C1215j.a u(long j9) {
            j();
            ((com.google.android.gms.internal.drive.C1215j) this.f16977b).s(j9);
            return this;
        }

        public final com.google.android.gms.internal.drive.C1215j.a v(int i9) {
            j();
            ((com.google.android.gms.internal.drive.C1215j) this.f16977b).C(1);
            return this;
        }

        public final com.google.android.gms.internal.drive.C1215j.a w(int i9) {
            j();
            ((com.google.android.gms.internal.drive.C1215j) this.f16977b).D(i9);
            return this;
        }

        /* synthetic */ a(com.google.android.gms.internal.drive.AbstractC1218k abstractC1218k) {
            this();
        }
    }

    static {
        com.google.android.gms.internal.drive.C1215j c1215j = new com.google.android.gms.internal.drive.C1215j();
        zzhp = c1215j;
        com.google.android.gms.internal.drive.T0.l(com.google.android.gms.internal.drive.C1215j.class, c1215j);
    }

    private C1215j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(java.lang.String str) {
        str.getClass();
        this.zzhd |= 2;
        this.zzhm = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void B(long j9) {
        this.zzhd |= 4;
        this.zzhn = j9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void C(int i9) {
        this.zzhd |= 1;
        this.zzhe = i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(int i9) {
        this.zzhd |= 16;
        this.zzho = i9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(long j9) {
        this.zzhd |= 8;
        this.zzhg = j9;
    }

    public static com.google.android.gms.internal.drive.C1215j.a w() {
        return (com.google.android.gms.internal.drive.C1215j.a) zzhp.q();
    }

    /* JADX WARN: Type inference failed for: r3v13, types: [com.google.android.gms.internal.drive.T0$b, com.google.android.gms.internal.drive.z1] */
    @Override // com.google.android.gms.internal.drive.T0
    protected final java.lang.Object i(int i9, java.lang.Object obj, java.lang.Object obj2) {
        com.google.android.gms.internal.drive.InterfaceC1264z1 interfaceC1264z1;
        com.google.android.gms.internal.drive.AbstractC1218k abstractC1218k = null;
        switch (com.google.android.gms.internal.drive.AbstractC1218k.f17094a[i9 - 1]) {
            case 1:
                return new com.google.android.gms.internal.drive.C1215j();
            case 2:
                return new com.google.android.gms.internal.drive.C1215j.a(abstractC1218k);
            case 3:
                return com.google.android.gms.internal.drive.T0.j(zzhp, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0004\u0001Ԅ\u0000\u0002Ԉ\u0001\u0003Ԑ\u0002\u0004Ԑ\u0003\u0005\u0004\u0004", new java.lang.Object[]{"zzhd", "zzhe", "zzhm", "zzhn", "zzhg", "zzho"});
            case 4:
                return zzhp;
            case 5:
                com.google.android.gms.internal.drive.InterfaceC1264z1 interfaceC1264z12 = zzhk;
                if (interfaceC1264z12 != null) {
                    return interfaceC1264z12;
                }
                synchronized (com.google.android.gms.internal.drive.C1215j.class) {
                    try {
                        com.google.android.gms.internal.drive.InterfaceC1264z1 interfaceC1264z13 = zzhk;
                        interfaceC1264z1 = interfaceC1264z13;
                        if (interfaceC1264z13 == null) {
                            ?? bVar = new com.google.android.gms.internal.drive.T0.b(zzhp);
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
