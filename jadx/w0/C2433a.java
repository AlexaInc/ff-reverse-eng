package w0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* renamed from: w0.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C2433a {

    /* renamed from: f, reason: collision with root package name */
    private static final Object f23249f = new Object();

    /* renamed from: g, reason: collision with root package name */
    private static C2433a f23250g;

    /* renamed from: a, reason: collision with root package name */
    private final Context f23251a;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f23252b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f23253c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final ArrayList f23254d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    private final Handler f23255e;

    /* renamed from: w0.a$a, reason: collision with other inner class name */
    class HandlerC0258a extends Handler {
        HandlerC0258a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                C2433a.this.a();
            }
        }
    }

    /* renamed from: w0.a$b */
    private static final class b {

        /* renamed from: a, reason: collision with root package name */
        final Intent f23257a;

        /* renamed from: b, reason: collision with root package name */
        final ArrayList f23258b;

        b(Intent intent, ArrayList arrayList) {
            this.f23257a = intent;
            this.f23258b = arrayList;
        }
    }

    /* renamed from: w0.a$c */
    private static final class c {

        /* renamed from: a, reason: collision with root package name */
        final IntentFilter f23259a;

        /* renamed from: b, reason: collision with root package name */
        final BroadcastReceiver f23260b;

        /* renamed from: c, reason: collision with root package name */
        boolean f23261c;

        /* renamed from: d, reason: collision with root package name */
        boolean f23262d;

        c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f23259a = intentFilter;
            this.f23260b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Receiver{");
            sb.append(this.f23260b);
            sb.append(" filter=");
            sb.append(this.f23259a);
            if (this.f23262d) {
                sb.append(" DEAD");
            }
            sb.append("}");
            return sb.toString();
        }
    }

    private C2433a(Context context) {
        this.f23251a = context;
        this.f23255e = new HandlerC0258a(context.getMainLooper());
    }

    public static C2433a b(Context context) {
        C2433a c2433a;
        synchronized (f23249f) {
            try {
                if (f23250g == null) {
                    f23250g = new C2433a(context.getApplicationContext());
                }
                c2433a = f23250g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c2433a;
    }

    void a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f23252b) {
                try {
                    size = this.f23254d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f23254d.toArray(bVarArr);
                    this.f23254d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i5 = 0; i5 < size; i5++) {
                b bVar = bVarArr[i5];
                int size2 = bVar.f23258b.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    c cVar = (c) bVar.f23258b.get(i6);
                    if (!cVar.f23262d) {
                        cVar.f23260b.onReceive(this.f23251a, bVar.f23257a);
                    }
                }
            }
        }
    }

    public void c(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f23252b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList arrayList = (ArrayList) this.f23252b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.f23252b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i5 = 0; i5 < intentFilter.countActions(); i5++) {
                    String action = intentFilter.getAction(i5);
                    ArrayList arrayList2 = (ArrayList) this.f23253c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.f23253c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean d(Intent intent) {
        String str;
        synchronized (this.f23252b) {
            try {
                String action = intent.getAction();
                String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f23251a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z5 = (intent.getFlags() & 8) != 0;
                if (z5) {
                    Log.v("LocalBroadcastManager", "Resolving type " + resolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList arrayList = (ArrayList) this.f23253c.get(intent.getAction());
                if (arrayList != null) {
                    if (z5) {
                        Log.v("LocalBroadcastManager", "Action list: " + arrayList);
                    }
                    ArrayList arrayList2 = null;
                    int i5 = 0;
                    while (i5 < arrayList.size()) {
                        c cVar = (c) arrayList.get(i5);
                        if (z5) {
                            Log.v("LocalBroadcastManager", "Matching against filter " + cVar.f23259a);
                        }
                        if (cVar.f23261c) {
                            if (z5) {
                                Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            str = action;
                        } else {
                            int match = cVar.f23259a.match(action, resolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (match >= 0) {
                                if (z5) {
                                    StringBuilder sb = new StringBuilder();
                                    str = action;
                                    sb.append("  Filter matched!  match=0x");
                                    sb.append(Integer.toHexString(match));
                                    Log.v("LocalBroadcastManager", sb.toString());
                                } else {
                                    str = action;
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(cVar);
                                cVar.f23261c = true;
                            } else {
                                str = action;
                                if (z5) {
                                    Log.v("LocalBroadcastManager", "  Filter did not match: " + (match != -4 ? match != -3 ? match != -2 ? match != -1 ? "unknown reason" : "type" : "data" : "action" : "category"));
                                }
                            }
                        }
                        i5++;
                        action = str;
                    }
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            ((c) arrayList2.get(i6)).f23261c = false;
                        }
                        this.f23254d.add(new b(intent, arrayList2));
                        if (!this.f23255e.hasMessages(1)) {
                            this.f23255e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f23252b) {
            try {
                ArrayList arrayList = (ArrayList) this.f23252b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    c cVar = (c) arrayList.get(size);
                    cVar.f23262d = true;
                    for (int i5 = 0; i5 < cVar.f23259a.countActions(); i5++) {
                        String action = cVar.f23259a.getAction(i5);
                        ArrayList arrayList2 = (ArrayList) this.f23253c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = (c) arrayList2.get(size2);
                                if (cVar2.f23260b == broadcastReceiver) {
                                    cVar2.f23262d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f23253c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
