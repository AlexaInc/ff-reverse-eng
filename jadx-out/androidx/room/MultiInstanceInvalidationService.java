package androidx.room;

@kotlin.Metadata
/* loaded from: /home/user/ff_apk/classes.dex */
public final class MultiInstanceInvalidationService extends android.app.Service {

    /* renamed from: a, reason: collision with root package name */
    private int f11151a;

    /* renamed from: b, reason: collision with root package name */
    private final java.util.Map f11152b = new java.util.LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    private final android.os.RemoteCallbackList f11153c = new androidx.room.MultiInstanceInvalidationService.b();

    /* renamed from: d, reason: collision with root package name */
    private final androidx.room.c.a f11154d = new androidx.room.MultiInstanceInvalidationService.a();

    public static final class a extends androidx.room.c.a {
        a() {
        }

        @Override // androidx.room.c
        public void D1(androidx.room.b callback, int i9) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
            android.os.RemoteCallbackList a9 = androidx.room.MultiInstanceInvalidationService.this.a();
            androidx.room.MultiInstanceInvalidationService multiInstanceInvalidationService = androidx.room.MultiInstanceInvalidationService.this;
            synchronized (a9) {
                multiInstanceInvalidationService.a().unregister(callback);
            }
        }

        @Override // androidx.room.c
        public int U(androidx.room.b callback, java.lang.String str) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
            int i9 = 0;
            if (str == null) {
                return 0;
            }
            android.os.RemoteCallbackList a9 = androidx.room.MultiInstanceInvalidationService.this.a();
            androidx.room.MultiInstanceInvalidationService multiInstanceInvalidationService = androidx.room.MultiInstanceInvalidationService.this;
            synchronized (a9) {
                try {
                    multiInstanceInvalidationService.d(multiInstanceInvalidationService.c() + 1);
                    int c9 = multiInstanceInvalidationService.c();
                    if (multiInstanceInvalidationService.a().register(callback, java.lang.Integer.valueOf(c9))) {
                        multiInstanceInvalidationService.b().put(java.lang.Integer.valueOf(c9), str);
                        i9 = c9;
                    } else {
                        multiInstanceInvalidationService.d(multiInstanceInvalidationService.c() - 1);
                        multiInstanceInvalidationService.c();
                    }
                } catch (java.lang.Throwable th) {
                    throw th;
                }
            }
            return i9;
        }

        @Override // androidx.room.c
        public void q1(int i9, java.lang.String[] tables) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(tables, "tables");
            android.os.RemoteCallbackList a9 = androidx.room.MultiInstanceInvalidationService.this.a();
            androidx.room.MultiInstanceInvalidationService multiInstanceInvalidationService = androidx.room.MultiInstanceInvalidationService.this;
            synchronized (a9) {
                java.lang.String str = (java.lang.String) multiInstanceInvalidationService.b().get(java.lang.Integer.valueOf(i9));
                if (str == null) {
                    android.util.Log.w("ROOM", "Remote invalidation client ID not registered");
                    return;
                }
                int beginBroadcast = multiInstanceInvalidationService.a().beginBroadcast();
                for (int i10 = 0; i10 < beginBroadcast; i10++) {
                    try {
                        java.lang.Object broadcastCookie = multiInstanceInvalidationService.a().getBroadcastCookie(i10);
                        kotlin.jvm.internal.Intrinsics.d(broadcastCookie, "null cannot be cast to non-null type kotlin.Int");
                        java.lang.Integer num = (java.lang.Integer) broadcastCookie;
                        int intValue = num.intValue();
                        java.lang.String str2 = (java.lang.String) multiInstanceInvalidationService.b().get(num);
                        if (i9 != intValue && kotlin.jvm.internal.Intrinsics.a(str, str2)) {
                            try {
                                ((androidx.room.b) multiInstanceInvalidationService.a().getBroadcastItem(i10)).G(tables);
                            } catch (android.os.RemoteException e9) {
                                android.util.Log.w("ROOM", "Error invoking a remote callback", e9);
                            }
                        }
                    } catch (java.lang.Throwable th) {
                        multiInstanceInvalidationService.a().finishBroadcast();
                        throw th;
                    }
                }
                multiInstanceInvalidationService.a().finishBroadcast();
                kotlin.Unit unit = kotlin.Unit.f27331a;
            }
        }
    }

    public static final class b extends android.os.RemoteCallbackList {
        b() {
        }

        @Override // android.os.RemoteCallbackList
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onCallbackDied(androidx.room.b callback, java.lang.Object cookie) {
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(callback, "callback");
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(cookie, "cookie");
            androidx.room.MultiInstanceInvalidationService.this.b().remove((java.lang.Integer) cookie);
        }
    }

    public final android.os.RemoteCallbackList a() {
        return this.f11153c;
    }

    public final java.util.Map b() {
        return this.f11152b;
    }

    public final int c() {
        return this.f11151a;
    }

    public final void d(int i9) {
        this.f11151a = i9;
    }

    @Override // android.app.Service
    public android.os.IBinder onBind(android.content.Intent intent) {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(intent, "intent");
        return this.f11154d;
    }
}
