package com.gamesafe.ano;

import java.util.ArrayList;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class AnoInfoPublisher implements Runnable {
    public static final int ANO_INFO_TYPE_DETECT_RESULT = 1;
    public static final int ANO_INFO_TYPE_HEARTBEAT = 2;

    /* renamed from: a, reason: collision with root package name */
    private static volatile AnoInfoPublisher f11560a;

    /* renamed from: b, reason: collision with root package name */
    private static Thread f11561b;

    /* renamed from: c, reason: collision with root package name */
    private static volatile boolean f11562c;

    /* renamed from: d, reason: collision with root package name */
    private ArrayList f11563d = new ArrayList();

    public interface AnoInfoReceiver {
        void onReceive(int i5, String str);
    }

    private AnoInfoPublisher() {
    }

    private static int a() {
        try {
            return Integer.parseInt(b.c(a.a("dgx_jkzi_kdkz")));
        } catch (Exception unused) {
            return -1;
        }
    }

    private static void b() {
        try {
            b.c(a.a("dgx_xgjnz_kdkz"));
        } catch (Exception unused) {
        }
    }

    private static String c() {
        try {
            return b.c(a.a("dgx_mzxq_kdkz"));
        } catch (Exception unused) {
            return "-1";
        }
    }

    public static AnoInfoPublisher getInstance() {
        if (f11560a == null) {
            synchronized (AnoInfoPublisher.class) {
                try {
                    if (f11560a == null) {
                        f11560a = new AnoInfoPublisher();
                    }
                } finally {
                }
            }
        }
        return f11560a;
    }

    public void registAnoInfoReceiver(AnoInfoReceiver anoInfoReceiver) {
        if (anoInfoReceiver == null) {
            return;
        }
        synchronized (AnoInfoPublisher.class) {
            this.f11563d.add(anoInfoReceiver);
        }
        if (f11562c) {
            return;
        }
        synchronized (AnoSdk.class) {
            try {
                if (!f11562c) {
                    f11562c = true;
                    Thread thread = new Thread(getInstance());
                    f11561b = thread;
                    thread.start();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int indexOf;
        if (a() == -1) {
            f11562c = false;
            return;
        }
        while (true) {
            try {
                try {
                    String c5 = c();
                    if (c5 == null || c5.equals("-1") || (indexOf = c5.indexOf(124)) == -1) {
                        break;
                    }
                    int parseInt = Integer.parseInt(c5.substring(0, indexOf));
                    if (parseInt > 0) {
                        a(parseInt, c5.substring(indexOf + 1));
                    } else {
                        try {
                            Thread.sleep(1000L);
                        } catch (Exception unused) {
                        }
                    }
                } catch (Exception unused2) {
                }
            } finally {
                b();
                f11562c = false;
            }
        }
    }

    private void a(int i5, String str) {
        if (str == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (AnoInfoPublisher.class) {
            arrayList.addAll(this.f11563d);
        }
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((AnoInfoReceiver) obj).onReceive(i5, str);
        }
    }
}
