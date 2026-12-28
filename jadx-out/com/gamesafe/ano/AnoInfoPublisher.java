package com.gamesafe.ano;

/* loaded from: /home/user/ff_apk/classes.dex */
public class AnoInfoPublisher implements java.lang.Runnable {
    public static final int ANO_INFO_TYPE_DETECT_RESULT = 1;
    public static final int ANO_INFO_TYPE_HEARTBEAT = 2;

    /* renamed from: a, reason: collision with root package name */
    private static volatile com.gamesafe.ano.AnoInfoPublisher f14643a;

    /* renamed from: b, reason: collision with root package name */
    private static java.lang.Thread f14644b;

    /* renamed from: c, reason: collision with root package name */
    private static volatile boolean f14645c;

    /* renamed from: d, reason: collision with root package name */
    private java.util.ArrayList f14646d = new java.util.ArrayList();

    public interface AnoInfoReceiver {
        void onReceive(int i9, java.lang.String str);
    }

    private AnoInfoPublisher() {
    }

    private static int a() {
        try {
            return java.lang.Integer.parseInt(com.gamesafe.ano.b.c(com.gamesafe.ano.a.a("dgx_jkzi_kdkz")));
        } catch (java.lang.Exception unused) {
            return -1;
        }
    }

    private static void b() {
        try {
            com.gamesafe.ano.b.c(com.gamesafe.ano.a.a("dgx_xgjnz_kdkz"));
        } catch (java.lang.Exception unused) {
        }
    }

    private static java.lang.String c() {
        try {
            return com.gamesafe.ano.b.c(com.gamesafe.ano.a.a("dgx_mzxq_kdkz"));
        } catch (java.lang.Exception unused) {
            return "-1";
        }
    }

    public static com.gamesafe.ano.AnoInfoPublisher getInstance() {
        if (f14643a == null) {
            synchronized (com.gamesafe.ano.AnoInfoPublisher.class) {
                try {
                    if (f14643a == null) {
                        f14643a = new com.gamesafe.ano.AnoInfoPublisher();
                    }
                } finally {
                }
            }
        }
        return f14643a;
    }

    public void registAnoInfoReceiver(com.gamesafe.ano.AnoInfoPublisher.AnoInfoReceiver anoInfoReceiver) {
        if (anoInfoReceiver == null) {
            return;
        }
        synchronized (com.gamesafe.ano.AnoInfoPublisher.class) {
            this.f14646d.add(anoInfoReceiver);
        }
        if (f14645c) {
            return;
        }
        synchronized (com.gamesafe.ano.AnoSdk.class) {
            try {
                if (!f14645c) {
                    f14645c = true;
                    java.lang.Thread thread = new java.lang.Thread(getInstance());
                    f14644b = thread;
                    thread.start();
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int indexOf;
        if (a() == -1) {
            f14645c = false;
            return;
        }
        while (true) {
            try {
                try {
                    java.lang.String c9 = c();
                    if (c9 == null || c9.equals("-1") || (indexOf = c9.indexOf(124)) == -1) {
                        break;
                    }
                    int parseInt = java.lang.Integer.parseInt(c9.substring(0, indexOf));
                    if (parseInt > 0) {
                        a(parseInt, c9.substring(indexOf + 1));
                    } else {
                        try {
                            java.lang.Thread.sleep(1000L);
                        } catch (java.lang.Exception unused) {
                        }
                    }
                } catch (java.lang.Exception unused2) {
                }
            } finally {
                b();
                f14645c = false;
            }
        }
    }

    private void a(int i9, java.lang.String str) {
        if (str == null) {
            return;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList();
        synchronized (com.gamesafe.ano.AnoInfoPublisher.class) {
            arrayList.addAll(this.f14646d);
        }
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            java.lang.Object obj = arrayList.get(i10);
            i10++;
            ((com.gamesafe.ano.AnoInfoPublisher.AnoInfoReceiver) obj).onReceive(i9, str);
        }
    }
}
