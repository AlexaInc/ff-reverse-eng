package a3;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class w {

    public static abstract class a {
        public abstract a3.w a();

        public abstract a3.w.a b(a3.w.b bVar);

        public abstract a3.w.a c(a3.w.c cVar);
    }

    public enum b {
        UNKNOWN_MOBILE_SUBTYPE(0),
        GPRS(1),
        EDGE(2),
        UMTS(3),
        CDMA(4),
        EVDO_0(5),
        EVDO_A(6),
        RTT(7),
        HSDPA(8),
        HSUPA(9),
        HSPA(10),
        IDEN(11),
        EVDO_B(12),
        LTE(13),
        EHRPD(14),
        HSPAP(15),
        GSM(16),
        TD_SCDMA(17),
        IWLAN(18),
        LTE_CA(19),
        COMBINED(100);


        /* renamed from: Z0, reason: collision with root package name */
        private static final android.util.SparseArray f6732Z0;

        /* renamed from: a, reason: collision with root package name */
        private final int f6749a;

        static {
            a3.w.b bVar = UNKNOWN_MOBILE_SUBTYPE;
            a3.w.b bVar2 = GPRS;
            a3.w.b bVar3 = EDGE;
            a3.w.b bVar4 = UMTS;
            a3.w.b bVar5 = CDMA;
            a3.w.b bVar6 = EVDO_0;
            a3.w.b bVar7 = EVDO_A;
            a3.w.b bVar8 = RTT;
            a3.w.b bVar9 = HSDPA;
            a3.w.b bVar10 = HSUPA;
            a3.w.b bVar11 = HSPA;
            a3.w.b bVar12 = IDEN;
            a3.w.b bVar13 = EVDO_B;
            a3.w.b bVar14 = LTE;
            a3.w.b bVar15 = EHRPD;
            a3.w.b bVar16 = HSPAP;
            a3.w.b bVar17 = GSM;
            a3.w.b bVar18 = TD_SCDMA;
            a3.w.b bVar19 = IWLAN;
            a3.w.b bVar20 = LTE_CA;
            android.util.SparseArray sparseArray = new android.util.SparseArray();
            f6732Z0 = sparseArray;
            sparseArray.put(0, bVar);
            sparseArray.put(1, bVar2);
            sparseArray.put(2, bVar3);
            sparseArray.put(3, bVar4);
            sparseArray.put(4, bVar5);
            sparseArray.put(5, bVar6);
            sparseArray.put(6, bVar7);
            sparseArray.put(7, bVar8);
            sparseArray.put(8, bVar9);
            sparseArray.put(9, bVar10);
            sparseArray.put(10, bVar11);
            sparseArray.put(11, bVar12);
            sparseArray.put(12, bVar13);
            sparseArray.put(13, bVar14);
            sparseArray.put(14, bVar15);
            sparseArray.put(15, bVar16);
            sparseArray.put(16, bVar17);
            sparseArray.put(17, bVar18);
            sparseArray.put(18, bVar19);
            sparseArray.put(19, bVar20);
        }

        b(int i9) {
            this.f6749a = i9;
        }

        public static a3.w.b a(int i9) {
            return (a3.w.b) f6732Z0.get(i9);
        }

        public int b() {
            return this.f6749a;
        }
    }

    public enum c {
        MOBILE(0),
        WIFI(1),
        MOBILE_MMS(2),
        MOBILE_SUPL(3),
        MOBILE_DUN(4),
        MOBILE_HIPRI(5),
        WIMAX(6),
        BLUETOOTH(7),
        DUMMY(8),
        ETHERNET(9),
        MOBILE_FOTA(10),
        MOBILE_IMS(11),
        MOBILE_CBS(12),
        WIFI_P2P(13),
        MOBILE_IA(14),
        MOBILE_EMERGENCY(15),
        PROXY(16),
        VPN(17),
        NONE(-1);


        /* renamed from: X0, reason: collision with root package name */
        private static final android.util.SparseArray f6752X0;

        /* renamed from: a, reason: collision with root package name */
        private final int f6771a;

        static {
            a3.w.c cVar = MOBILE;
            a3.w.c cVar2 = WIFI;
            a3.w.c cVar3 = MOBILE_MMS;
            a3.w.c cVar4 = MOBILE_SUPL;
            a3.w.c cVar5 = MOBILE_DUN;
            a3.w.c cVar6 = MOBILE_HIPRI;
            a3.w.c cVar7 = WIMAX;
            a3.w.c cVar8 = BLUETOOTH;
            a3.w.c cVar9 = DUMMY;
            a3.w.c cVar10 = ETHERNET;
            a3.w.c cVar11 = MOBILE_FOTA;
            a3.w.c cVar12 = MOBILE_IMS;
            a3.w.c cVar13 = MOBILE_CBS;
            a3.w.c cVar14 = WIFI_P2P;
            a3.w.c cVar15 = MOBILE_IA;
            a3.w.c cVar16 = MOBILE_EMERGENCY;
            a3.w.c cVar17 = PROXY;
            a3.w.c cVar18 = VPN;
            a3.w.c cVar19 = NONE;
            android.util.SparseArray sparseArray = new android.util.SparseArray();
            f6752X0 = sparseArray;
            sparseArray.put(0, cVar);
            sparseArray.put(1, cVar2);
            sparseArray.put(2, cVar3);
            sparseArray.put(3, cVar4);
            sparseArray.put(4, cVar5);
            sparseArray.put(5, cVar6);
            sparseArray.put(6, cVar7);
            sparseArray.put(7, cVar8);
            sparseArray.put(8, cVar9);
            sparseArray.put(9, cVar10);
            sparseArray.put(10, cVar11);
            sparseArray.put(11, cVar12);
            sparseArray.put(12, cVar13);
            sparseArray.put(13, cVar14);
            sparseArray.put(14, cVar15);
            sparseArray.put(15, cVar16);
            sparseArray.put(16, cVar17);
            sparseArray.put(17, cVar18);
            sparseArray.put(-1, cVar19);
        }

        c(int i9) {
            this.f6771a = i9;
        }

        public static a3.w.c a(int i9) {
            return (a3.w.c) f6752X0.get(i9);
        }

        public int b() {
            return this.f6771a;
        }
    }

    public static a3.w.a a() {
        return new a3.m.b();
    }

    public abstract a3.w.b b();

    public abstract a3.w.c c();
}
