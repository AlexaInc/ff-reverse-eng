package com.appff.haptic.base;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class c extends Thread {

    /* renamed from: c, reason: collision with root package name */
    final Context f9874c;

    /* renamed from: f, reason: collision with root package name */
    private final String f9877f = "NonFFThread";

    /* renamed from: a, reason: collision with root package name */
    final Object f9872a = new Object();

    /* renamed from: b, reason: collision with root package name */
    final Object f9873b = new Object();

    /* renamed from: d, reason: collision with root package name */
    volatile boolean f9875d = false;

    /* renamed from: e, reason: collision with root package name */
    List<b> f9876e = new ArrayList();

    public c(Context context) {
        this.f9874c = context;
    }

    long a() {
        return SystemClock.elapsedRealtime();
    }

    public void b() {
        synchronized (this.f9872a) {
            try {
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            synchronized (this.f9873b) {
                if (this.f9876e.isEmpty()) {
                    return;
                }
                b bVar = this.f9876e.get(0);
                if (bVar.f9869g) {
                    bVar.f9869g = false;
                }
                this.f9872a.notify();
            }
        }
    }

    public void c() {
        this.f9875d = true;
        synchronized (this.f9872a) {
            try {
                synchronized (this.f9873b) {
                    this.f9876e.clear();
                    this.f9876e = null;
                }
                this.f9872a.notify();
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
    }

    boolean d() {
        synchronized (this.f9873b) {
            try {
                Iterator<b> it = this.f9876e.iterator();
                while (it.hasNext()) {
                    if (it.next().f9869g) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        b bVar;
        String str;
        String str2;
        String str3 = "NonFFThread";
        String str4 = "non FF thread start!!";
        while (true) {
            Log.d(str3, str4);
            while (!this.f9875d) {
                List<b> list = this.f9876e;
                if (list != null) {
                    if (list.isEmpty() || !d()) {
                        synchronized (this.f9872a) {
                            try {
                                synchronized (this.f9873b) {
                                    this.f9876e.clear();
                                }
                                Log.d("NonFFThread", "nothing is in list,just wait!!");
                                this.f9872a.wait();
                            } catch (Exception e5) {
                                e5.printStackTrace();
                            }
                        }
                    } else {
                        long a5 = a();
                        bVar = this.f9876e.get(0);
                        if (bVar.f9869g) {
                            long j5 = bVar.f9868f;
                            if (j5 > a5) {
                                long j6 = j5 - a5;
                                synchronized (this.f9872a) {
                                    try {
                                        Log.d("NonFFThread", "go to sleep :" + j6);
                                        this.f9872a.wait(j6);
                                    } catch (Exception e6) {
                                        e6.printStackTrace();
                                    }
                                }
                                if (bVar.f9871i > bVar.c()) {
                                    str = "NonFFThread";
                                    str2 = " looper finished,remove it!!";
                                }
                            } else {
                                d.a(this.f9874c).b(bVar.b(), bVar.c(), bVar.d(), bVar.e(), bVar.f());
                                bVar.f9871i++;
                                Log.d("NonFFThread", " vib mHasVibNum:" + bVar.f9871i);
                                if (bVar.f9871i >= bVar.c()) {
                                    str = "NonFFThread";
                                    str2 = " wake up vib looper is end ,remove it!!";
                                }
                            }
                            Log.d(str, str2);
                            bVar.f9869g = false;
                        } else {
                            continue;
                        }
                    }
                }
            }
            Log.d("NonFFThread", "non FF thread quit!");
            return;
            bVar.f9868f = a() + bVar.a();
            str3 = "NonFFThread";
            str4 = " vib now:" + a() + " mWhen:" + bVar.f9868f + " lastTime:" + bVar.a();
        }
    }

    public void a(int i5) {
        b bVar;
        long a5;
        synchronized (this.f9872a) {
            synchronized (this.f9873b) {
                try {
                    int size = this.f9876e.size();
                    if (size > 1) {
                        Log.d("NonFFThread", "vibrating ,so interrupt it,size > 1,remove one");
                        this.f9876e.get(1).f9869g = false;
                        bVar = this.f9876e.get(0);
                        a5 = a();
                    } else if (size > 0) {
                        Log.d("NonFFThread", "vibrating ,so interrupt it,size == 1,just set next time play");
                        bVar = this.f9876e.get(0);
                        a5 = a();
                    }
                    bVar.f9868f = a5 + i5 + 5;
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                this.f9872a.notify();
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
    }

    public void b(b bVar) {
        synchronized (this.f9872a) {
            synchronized (this.f9873b) {
                if (this.f9876e.isEmpty()) {
                    Log.d("NonFFThread", "vib list is empty,do nothing!!");
                } else {
                    int e5 = bVar.e();
                    b bVar2 = this.f9876e.get(0);
                    if (bVar2.f9869g) {
                        if (e5 != -1) {
                            bVar2.c(e5);
                        }
                        int d5 = bVar.d();
                        if (d5 != -1) {
                            int d6 = d5 - bVar2.d();
                            int a5 = bVar2.a() + d6;
                            Log.d("NonFFThread", "updateParam interval:" + d5 + " pre interval:" + bVar2.d() + " delta:" + d6 + " duration:" + a5);
                            bVar2.b(d5);
                            bVar2.a(a5);
                        }
                        int f5 = bVar.f();
                        if (f5 != -1) {
                            bVar2.d(f5);
                        }
                        try {
                            this.f9872a.notify();
                        } catch (Exception e6) {
                            e6.printStackTrace();
                        }
                    }
                }
            }
        }
    }

    public void a(b bVar) {
        synchronized (this.f9872a) {
            bVar.a(bVar.d() + d.a(this.f9874c).a(bVar.b()));
            bVar.f9868f = 0L;
            synchronized (this.f9873b) {
                try {
                    if (this.f9876e.size() > 0) {
                        Log.d("NonFFThread", "vibrating ,interrupt it");
                        this.f9876e.get(0).f9869g = false;
                    }
                    this.f9876e.add(0, bVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            try {
                this.f9872a.notify();
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
    }
}
