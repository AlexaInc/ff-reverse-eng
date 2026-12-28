package w0;

/* renamed from: w0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C3355a {

    /* renamed from: f, reason: collision with root package name */
    private static final java.lang.Object f31161f = new java.lang.Object();

    /* renamed from: g, reason: collision with root package name */
    private static w0.C3355a f31162g;

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f31163a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.HashMap f31164b = new java.util.HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final java.util.HashMap f31165c = new java.util.HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final java.util.ArrayList f31166d = new java.util.ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final android.os.Handler f31167e;

    /* renamed from: w0.a$a, reason: collision with other inner class name */
    class HandlerC0396a extends android.os.Handler {
        HandlerC0396a(android.os.Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(android.os.Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                w0.C3355a.this.a();
            }
        }
    }

    /* renamed from: w0.a$b */
    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        final android.content.Intent f31169a;

        /* renamed from: b, reason: collision with root package name */
        final java.util.ArrayList f31170b;

        b(android.content.Intent intent, java.util.ArrayList arrayList) {
            this.f31169a = intent;
            this.f31170b = arrayList;
        }
    }

    /* renamed from: w0.a$c */
    private static final class c {

        /* renamed from: a, reason: collision with root package name */
        final android.content.IntentFilter f31171a;

        /* renamed from: b, reason: collision with root package name */
        final android.content.BroadcastReceiver f31172b;

        /* renamed from: c, reason: collision with root package name */
        boolean f31173c;

        /* renamed from: d, reason: collision with root package name */
        boolean f31174d;

        c(android.content.IntentFilter intentFilter, android.content.BroadcastReceiver broadcastReceiver) {
            this.f31171a = intentFilter;
            this.f31172b = broadcastReceiver;
        }

        public java.lang.String toString() {
            java.lang.StringBuilder sb = new java.lang.StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f31172b);
            sb.append(" filter=");
            sb.append(this.f31171a);
            if (this.f31174d) {
                sb.append(" DEAD");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    private C3355a(android.content.Context context) {
        this.f31163a = context;
        this.f31167e = new w0.C3355a.HandlerC0396a(context.getMainLooper());
    }

    public static w0.C3355a b(android.content.Context context) {
        w0.C3355a c3355a;
        synchronized (f31161f) {
            try {
                if (f31162g == null) {
                    f31162g = new w0.C3355a(context.getApplicationContext());
                }
                c3355a = f31162g;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
        return c3355a;
    }

    void a() {
        int size;
        w0.C3355a.b[] bVarArr;
        while (true) {
            synchronized (this.f31164b) {
                try {
                    size = this.f31166d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new w0.C3355a.b[size];
                    this.f31166d.toArray(bVarArr);
                    this.f31166d.clear();
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            for (int i9 = 0; i9 < size; i9++) {
                w0.C3355a.b bVar = bVarArr[i9];
                int size2 = bVar.f31170b.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    w0.C3355a.c cVar = (w0.C3355a.c) bVar.f31170b.get(i10);
                    if (!cVar.f31174d) {
                        cVar.f31172b.onReceive(this.f31163a, bVar.f31169a);
                    }
                }
            }
        }
    }

    public void c(android.content.BroadcastReceiver broadcastReceiver, android.content.IntentFilter intentFilter) {
        synchronized (this.f31164b) {
            try {
                w0.C3355a.c cVar = new w0.C3355a.c(intentFilter, broadcastReceiver);
                java.util.ArrayList arrayList = (java.util.ArrayList) this.f31164b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new java.util.ArrayList(1);
                    this.f31164b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i9 = 0; i9 < intentFilter.countActions(); i9++) {
                    java.lang.String action = intentFilter.getAction(i9);
                    java.util.ArrayList arrayList2 = (java.util.ArrayList) this.f31165c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new java.util.ArrayList(1);
                        this.f31165c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public boolean d(android.content.Intent intent) {
        java.lang.String str;
        synchronized (this.f31164b) {
            try {
                java.lang.String action = intent.getAction();
                java.lang.String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f31163a.getContentResolver());
                android.net.Uri data = intent.getData();
                java.lang.String scheme = intent.getScheme();
                java.util.Set<java.lang.String> categories = intent.getCategories();
                boolean z9 = (intent.getFlags() & 8) != 0;
                if (z9) {
                    android.util.Log.v("LocalBroadcastManager", "Resolving type " + resolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                java.util.ArrayList arrayList = (java.util.ArrayList) this.f31165c.get(intent.getAction());
                if (arrayList != null) {
                    if (z9) {
                        android.util.Log.v("LocalBroadcastManager", "Action list: " + arrayList);
                    }
                    java.util.ArrayList arrayList2 = null;
                    int i9 = 0;
                    while (i9 < arrayList.size()) {
                        w0.C3355a.c cVar = (w0.C3355a.c) arrayList.get(i9);
                        if (z9) {
                            android.util.Log.v("LocalBroadcastManager", "Matching against filter " + cVar.f31171a);
                        }
                        if (cVar.f31173c) {
                            if (z9) {
                                android.util.Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            str = action;
                        } else {
                            int match = cVar.f31171a.match(action, resolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (match >= 0) {
                                if (z9) {
                                    java.lang.StringBuilder sb = new java.lang.StringBuilder();
                                    str = action;
                                    sb.append("  Filter matched!  match=0x");
                                    sb.append(java.lang.Integer.toHexString(match));
                                    android.util.Log.v("LocalBroadcastManager", sb.toString());
                                } else {
                                    str = action;
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = new java.util.ArrayList();
                                }
                                arrayList2.add(cVar);
                                cVar.f31173c = true;
                            } else {
                                str = action;
                                if (z9) {
                                    android.util.Log.v("LocalBroadcastManager", "  Filter did not match: " + (match != -4 ? match != -3 ? match != -2 ? match != -1 ? "unknown reason" : "type" : "data" : "action" : "category"));
                                }
                            }
                        }
                        i9++;
                        action = str;
                    }
                    if (arrayList2 != null) {
                        for (int i10 = 0; i10 < arrayList2.size(); i10++) {
                            ((w0.C3355a.c) arrayList2.get(i10)).f31173c = false;
                        }
                        this.f31166d.add(new w0.C3355a.b(intent, arrayList2));
                        if (!this.f31167e.hasMessages(1)) {
                            this.f31167e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }

    public void e(android.content.BroadcastReceiver broadcastReceiver) {
        synchronized (this.f31164b) {
            try {
                java.util.ArrayList arrayList = (java.util.ArrayList) this.f31164b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    w0.C3355a.c cVar = (w0.C3355a.c) arrayList.get(size);
                    cVar.f31174d = true;
                    for (int i9 = 0; i9 < cVar.f31171a.countActions(); i9++) {
                        java.lang.String action = cVar.f31171a.getAction(i9);
                        java.util.ArrayList arrayList2 = (java.util.ArrayList) this.f31165c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                w0.C3355a.c cVar2 = (w0.C3355a.c) arrayList2.get(size2);
                                if (cVar2.f31172b == broadcastReceiver) {
                                    cVar2.f31174d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f31165c.remove(action);
                            }
                        }
                    }
                }
            } catch (java.lang.Throwable th) {
                throw th;
            }
        }
    }
}
