package com.appff.haptic.base;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c extends java.lang.Thread {

    /* renamed from: c, reason: collision with root package name */
    final android.content.Context f12957c;

    /* renamed from: f, reason: collision with root package name */
    private final java.lang.String f12960f = "NonFFThread";

    /* renamed from: a, reason: collision with root package name */
    final java.lang.Object f12955a = new java.lang.Object();

    /* renamed from: b, reason: collision with root package name */
    final java.lang.Object f12956b = new java.lang.Object();

    /* renamed from: d, reason: collision with root package name */
    volatile boolean f12958d = false;

    /* renamed from: e, reason: collision with root package name */
    java.util.List<com.appff.haptic.base.b> f12959e = new java.util.ArrayList();

    public c(android.content.Context context) {
        this.f12957c = context;
    }

    long a() {
        return android.os.SystemClock.elapsedRealtime();
    }

    public void b() {
        synchronized (this.f12955a) {
            try {
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
            }
            synchronized (this.f12956b) {
                if (this.f12959e.isEmpty()) {
                    return;
                }
                com.appff.haptic.base.b bVar = this.f12959e.get(0);
                if (bVar.f12952g) {
                    bVar.f12952g = false;
                }
                this.f12955a.notify();
            }
        }
    }

    public void c() {
        this.f12958d = true;
        synchronized (this.f12955a) {
            try {
                synchronized (this.f12956b) {
                    this.f12959e.clear();
                    this.f12959e = null;
                }
                this.f12955a.notify();
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    boolean d() {
        synchronized (this.f12956b) {
            try {
                java.util.Iterator<com.appff.haptic.base.b> it = this.f12959e.iterator();
                while (it.hasNext()) {
                    if (it.next().f12952g) {
                        return true;
                    }
                }
                return false;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        com.appff.haptic.base.b bVar;
        java.lang.String str;
        java.lang.String str2;
        java.lang.String str3 = "NonFFThread";
        java.lang.String str4 = "non FF thread start!!";
        while (true) {
            android.util.Log.d(str3, str4);
            while (!this.f12958d) {
                java.util.List<com.appff.haptic.base.b> list = this.f12959e;
                if (list != null) {
                    if (list.isEmpty() || !d()) {
                        synchronized (this.f12955a) {
                            try {
                                synchronized (this.f12956b) {
                                    this.f12959e.clear();
                                }
                                android.util.Log.d("NonFFThread", "nothing is in list,just wait!!");
                                this.f12955a.wait();
                            } catch (java.lang.Exception e9) {
                                e9.printStackTrace();
                            }
                        }
                    } else {
                        long a9 = a();
                        bVar = this.f12959e.get(0);
                        if (bVar.f12952g) {
                            long j9 = bVar.f12951f;
                            if (j9 > a9) {
                                long j10 = j9 - a9;
                                synchronized (this.f12955a) {
                                    try {
                                        android.util.Log.d("NonFFThread", "go to sleep :" + j10);
                                        this.f12955a.wait(j10);
                                    } catch (java.lang.Exception e10) {
                                        e10.printStackTrace();
                                    }
                                }
                                if (bVar.f12954i > bVar.c()) {
                                    str = "NonFFThread";
                                    str2 = " looper finished,remove it!!";
                                }
                            } else {
                                com.appff.haptic.base.d.a(this.f12957c).b(bVar.b(), bVar.c(), bVar.d(), bVar.e(), bVar.f());
                                bVar.f12954i++;
                                android.util.Log.d("NonFFThread", " vib mHasVibNum:" + bVar.f12954i);
                                if (bVar.f12954i >= bVar.c()) {
                                    str = "NonFFThread";
                                    str2 = " wake up vib looper is end ,remove it!!";
                                }
                            }
                            android.util.Log.d(str, str2);
                            bVar.f12952g = false;
                        } else {
                            continue;
                        }
                    }
                }
            }
            android.util.Log.d("NonFFThread", "non FF thread quit!");
            return;
            bVar.f12951f = a() + bVar.a();
            str3 = "NonFFThread";
            str4 = " vib now:" + a() + " mWhen:" + bVar.f12951f + " lastTime:" + bVar.a();
        }
    }

    public void a(int i9) {
        com.appff.haptic.base.b bVar;
        long a9;
        synchronized (this.f12955a) {
            synchronized (this.f12956b) {
                try {
                    int size = this.f12959e.size();
                    if (size > 1) {
                        android.util.Log.d("NonFFThread", "vibrating ,so interrupt it,size > 1,remove one");
                        this.f12959e.get(1).f12952g = false;
                        bVar = this.f12959e.get(0);
                        a9 = a();
                    } else if (size > 0) {
                        android.util.Log.d("NonFFThread", "vibrating ,so interrupt it,size == 1,just set next time play");
                        bVar = this.f12959e.get(0);
                        a9 = a();
                    }
                    bVar.f12951f = a9 + i9 + 5;
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            try {
                this.f12955a.notify();
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
            }
        }
    }

    public void b(com.appff.haptic.base.b bVar) {
        synchronized (this.f12955a) {
            synchronized (this.f12956b) {
                if (this.f12959e.isEmpty()) {
                    android.util.Log.d("NonFFThread", "vib list is empty,do nothing!!");
                } else {
                    int e9 = bVar.e();
                    com.appff.haptic.base.b bVar2 = this.f12959e.get(0);
                    if (bVar2.f12952g) {
                        if (e9 != -1) {
                            bVar2.c(e9);
                        }
                        int d9 = bVar.d();
                        if (d9 != -1) {
                            int d10 = d9 - bVar2.d();
                            int a9 = bVar2.a() + d10;
                            android.util.Log.d("NonFFThread", "updateParam interval:" + d9 + " pre interval:" + bVar2.d() + " delta:" + d10 + " duration:" + a9);
                            bVar2.b(d9);
                            bVar2.a(a9);
                        }
                        int f9 = bVar.f();
                        if (f9 != -1) {
                            bVar2.d(f9);
                        }
                        try {
                            this.f12955a.notify();
                        } catch (java.lang.Exception e10) {
                            e10.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    public void a(com.appff.haptic.base.b bVar) {
        synchronized (this.f12955a) {
            bVar.a(bVar.d() + com.appff.haptic.base.d.a(this.f12957c).a(bVar.b()));
            bVar.f12951f = 0L;
            synchronized (this.f12956b) {
                try {
                    if (this.f12959e.size() > 0) {
                        android.util.Log.d("NonFFThread", "vibrating ,interrupt it");
                        this.f12959e.get(0).f12952g = false;
                    }
                    this.f12959e.add(0, bVar);
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            try {
                this.f12955a.notify();
            } catch (java.lang.Exception e9) {
                e9.printStackTrace();
            }
        }
    }
}
