package androidx.core.app;

/* loaded from: /home/user/ff_apk/classes.dex */
class r implements androidx.core.app.p {

    /* renamed from: a, reason: collision with root package name */
    private final android.content.Context f9177a;

    /* renamed from: b, reason: collision with root package name */
    private final android.app.Notification.Builder f9178b;

    /* renamed from: c, reason: collision with root package name */
    private final androidx.core.app.q.e f9179c;

    /* renamed from: d, reason: collision with root package name */
    private android.widget.RemoteViews f9180d;

    /* renamed from: e, reason: collision with root package name */
    private android.widget.RemoteViews f9181e;

    /* renamed from: f, reason: collision with root package name */
    private final java.util.List f9182f = new java.util.ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private final android.os.Bundle f9183g = new android.os.Bundle();

    /* renamed from: h, reason: collision with root package name */
    private int f9184h;

    /* renamed from: i, reason: collision with root package name */
    private android.widget.RemoteViews f9185i;

    static class a {
        static android.app.Notification.Builder a(android.app.Notification.Builder builder, android.app.Notification.Action action) {
            return builder.addAction(action);
        }

        static android.app.Notification.Action.Builder b(android.app.Notification.Action.Builder builder, android.os.Bundle bundle) {
            return builder.addExtras(bundle);
        }

        static android.app.Notification.Action.Builder c(android.app.Notification.Action.Builder builder, android.app.RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        static android.app.Notification.Action d(android.app.Notification.Action.Builder builder) {
            return builder.build();
        }

        static android.app.Notification.Action.Builder e(int i9, java.lang.CharSequence charSequence, android.app.PendingIntent pendingIntent) {
            return new android.app.Notification.Action.Builder(i9, charSequence, pendingIntent);
        }

        static java.lang.String f(android.app.Notification notification) {
            return notification.getGroup();
        }

        static android.app.Notification.Builder g(android.app.Notification.Builder builder, java.lang.String str) {
            return builder.setGroup(str);
        }

        static android.app.Notification.Builder h(android.app.Notification.Builder builder, boolean z9) {
            return builder.setGroupSummary(z9);
        }

        static android.app.Notification.Builder i(android.app.Notification.Builder builder, boolean z9) {
            return builder.setLocalOnly(z9);
        }

        static android.app.Notification.Builder j(android.app.Notification.Builder builder, java.lang.String str) {
            return builder.setSortKey(str);
        }
    }

    static class b {
        static android.app.Notification.Builder a(android.app.Notification.Builder builder, java.lang.String str) {
            return builder.addPerson(str);
        }

        static android.app.Notification.Builder b(android.app.Notification.Builder builder, java.lang.String str) {
            return builder.setCategory(str);
        }

        static android.app.Notification.Builder c(android.app.Notification.Builder builder, int i9) {
            return builder.setColor(i9);
        }

        static android.app.Notification.Builder d(android.app.Notification.Builder builder, android.app.Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static android.app.Notification.Builder e(android.app.Notification.Builder builder, android.net.Uri uri, java.lang.Object obj) {
            return builder.setSound(uri, (android.media.AudioAttributes) obj);
        }

        static android.app.Notification.Builder f(android.app.Notification.Builder builder, int i9) {
            return builder.setVisibility(i9);
        }
    }

    static class c {
        static android.app.Notification.Action.Builder a(android.graphics.drawable.Icon icon, java.lang.CharSequence charSequence, android.app.PendingIntent pendingIntent) {
            return new android.app.Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        static android.app.Notification.Builder b(android.app.Notification.Builder builder, android.graphics.drawable.Icon icon) {
            return builder.setLargeIcon(icon);
        }

        static android.app.Notification.Builder c(android.app.Notification.Builder builder, java.lang.Object obj) {
            return builder.setSmallIcon((android.graphics.drawable.Icon) obj);
        }
    }

    static class d {
        static android.app.Notification.Action.Builder a(android.app.Notification.Action.Builder builder, boolean z9) {
            return builder.setAllowGeneratedReplies(z9);
        }

        static android.app.Notification.Builder b(android.app.Notification.Builder builder, android.widget.RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        static android.app.Notification.Builder c(android.app.Notification.Builder builder, android.widget.RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        static android.app.Notification.Builder d(android.app.Notification.Builder builder, android.widget.RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        static android.app.Notification.Builder e(android.app.Notification.Builder builder, java.lang.CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    static class e {
        static android.app.Notification.Builder a(android.content.Context context, java.lang.String str) {
            return new android.app.Notification.Builder(context, str);
        }

        static android.app.Notification.Builder b(android.app.Notification.Builder builder, int i9) {
            return builder.setBadgeIconType(i9);
        }

        static android.app.Notification.Builder c(android.app.Notification.Builder builder, boolean z9) {
            return builder.setColorized(z9);
        }

        static android.app.Notification.Builder d(android.app.Notification.Builder builder, int i9) {
            return builder.setGroupAlertBehavior(i9);
        }

        static android.app.Notification.Builder e(android.app.Notification.Builder builder, java.lang.CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static android.app.Notification.Builder f(android.app.Notification.Builder builder, java.lang.String str) {
            return builder.setShortcutId(str);
        }

        static android.app.Notification.Builder g(android.app.Notification.Builder builder, long j9) {
            return builder.setTimeoutAfter(j9);
        }
    }

    static class f {
        static android.app.Notification.Action.Builder a(android.app.Notification.Action.Builder builder, int i9) {
            return builder.setSemanticAction(i9);
        }
    }

    static class g {
        static android.app.Notification.Builder a(android.app.Notification.Builder builder, boolean z9) {
            return builder.setAllowSystemGeneratedContextualActions(z9);
        }

        static android.app.Notification.Builder b(android.app.Notification.Builder builder, android.app.Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static android.app.Notification.Action.Builder c(android.app.Notification.Action.Builder builder, boolean z9) {
            return builder.setContextual(z9);
        }
    }

    static class h {
        static android.app.Notification.Action.Builder a(android.app.Notification.Action.Builder builder, boolean z9) {
            return builder.setAuthenticationRequired(z9);
        }

        static android.app.Notification.Builder b(android.app.Notification.Builder builder, int i9) {
            return builder.setForegroundServiceBehavior(i9);
        }
    }

    r(androidx.core.app.q.e eVar) {
        int i9;
        java.lang.Object obj;
        this.f9179c = eVar;
        android.content.Context context = eVar.f9147a;
        this.f9177a = context;
        int i10 = android.os.Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            this.f9178b = androidx.core.app.r.e.a(context, eVar.f9136K);
        } else {
            this.f9178b = new android.app.Notification.Builder(eVar.f9147a);
        }
        android.app.Notification notification = eVar.f9143R;
        this.f9178b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f9155i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f9151e).setContentText(eVar.f9152f).setContentInfo(eVar.f9157k).setContentIntent(eVar.f9153g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f9154h, (notification.flags & 128) != 0).setNumber(eVar.f9158l).setProgress(eVar.f9166t, eVar.f9167u, eVar.f9168v);
        if (i10 < 23) {
            android.app.Notification.Builder builder = this.f9178b;
            androidx.core.graphics.drawable.IconCompat iconCompat = eVar.f9156j;
            builder.setLargeIcon(iconCompat == null ? null : iconCompat.d());
        } else {
            android.app.Notification.Builder builder2 = this.f9178b;
            androidx.core.graphics.drawable.IconCompat iconCompat2 = eVar.f9156j;
            androidx.core.app.r.c.b(builder2, iconCompat2 == null ? null : iconCompat2.m(context));
        }
        this.f9178b.setSubText(eVar.f9163q).setUsesChronometer(eVar.f9161o).setPriority(eVar.f9159m);
        java.util.ArrayList arrayList = eVar.f9148b;
        int size = arrayList.size();
        int i11 = 0;
        while (i11 < size) {
            java.lang.Object obj2 = arrayList.get(i11);
            i11++;
            b((androidx.core.app.q.a) obj2);
        }
        android.os.Bundle bundle = eVar.f9129D;
        if (bundle != null) {
            this.f9183g.putAll(bundle);
        }
        int i12 = android.os.Build.VERSION.SDK_INT;
        this.f9180d = eVar.f9133H;
        this.f9181e = eVar.f9134I;
        this.f9178b.setShowWhen(eVar.f9160n);
        androidx.core.app.r.a.i(this.f9178b, eVar.f9172z);
        androidx.core.app.r.a.g(this.f9178b, eVar.f9169w);
        androidx.core.app.r.a.j(this.f9178b, eVar.f9171y);
        androidx.core.app.r.a.h(this.f9178b, eVar.f9170x);
        this.f9184h = eVar.f9140O;
        androidx.core.app.r.b.b(this.f9178b, eVar.f9128C);
        androidx.core.app.r.b.c(this.f9178b, eVar.f9130E);
        androidx.core.app.r.b.f(this.f9178b, eVar.f9131F);
        androidx.core.app.r.b.d(this.f9178b, eVar.f9132G);
        androidx.core.app.r.b.e(this.f9178b, notification.sound, notification.audioAttributes);
        java.util.List e9 = i12 < 28 ? e(g(eVar.f9149c), eVar.f9146U) : eVar.f9146U;
        if (e9 != null && !e9.isEmpty()) {
            java.util.Iterator it = e9.iterator();
            while (it.hasNext()) {
                androidx.core.app.r.b.a(this.f9178b, (java.lang.String) it.next());
            }
        }
        this.f9185i = eVar.f9135J;
        if (eVar.f9150d.size() > 0) {
            android.os.Bundle bundle2 = eVar.c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new android.os.Bundle() : bundle2;
            android.os.Bundle bundle3 = new android.os.Bundle(bundle2);
            android.os.Bundle bundle4 = new android.os.Bundle();
            for (int i13 = 0; i13 < eVar.f9150d.size(); i13++) {
                bundle4.putBundle(java.lang.Integer.toString(i13), androidx.core.app.s.a((androidx.core.app.q.a) eVar.f9150d.get(i13)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.c().putBundle("android.car.EXTENSIONS", bundle2);
            this.f9183g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i14 = android.os.Build.VERSION.SDK_INT;
        if (i14 >= 23 && (obj = eVar.f9145T) != null) {
            androidx.core.app.r.c.c(this.f9178b, obj);
        }
        if (i14 >= 24) {
            this.f9178b.setExtras(eVar.f9129D);
            androidx.core.app.r.d.e(this.f9178b, eVar.f9165s);
            android.widget.RemoteViews remoteViews = eVar.f9133H;
            if (remoteViews != null) {
                androidx.core.app.r.d.c(this.f9178b, remoteViews);
            }
            android.widget.RemoteViews remoteViews2 = eVar.f9134I;
            if (remoteViews2 != null) {
                androidx.core.app.r.d.b(this.f9178b, remoteViews2);
            }
            android.widget.RemoteViews remoteViews3 = eVar.f9135J;
            if (remoteViews3 != null) {
                androidx.core.app.r.d.d(this.f9178b, remoteViews3);
            }
        }
        if (i14 >= 26) {
            androidx.core.app.r.e.b(this.f9178b, eVar.f9137L);
            androidx.core.app.r.e.e(this.f9178b, eVar.f9164r);
            androidx.core.app.r.e.f(this.f9178b, eVar.f9138M);
            androidx.core.app.r.e.g(this.f9178b, eVar.f9139N);
            androidx.core.app.r.e.d(this.f9178b, eVar.f9140O);
            if (eVar.f9127B) {
                androidx.core.app.r.e.c(this.f9178b, eVar.f9126A);
            }
            if (!android.text.TextUtils.isEmpty(eVar.f9136K)) {
                this.f9178b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i14 >= 28) {
            java.util.Iterator it2 = eVar.f9149c.iterator();
            if (it2.hasNext()) {
                android.support.v4.media.session.b.a(it2.next());
                throw null;
            }
        }
        if (i14 >= 29) {
            androidx.core.app.r.g.a(this.f9178b, eVar.f9142Q);
            androidx.core.app.r.g.b(this.f9178b, androidx.core.app.q.d.a(null));
        }
        if (i14 >= 31 && (i9 = eVar.f9141P) != 0) {
            androidx.core.app.r.h.b(this.f9178b, i9);
        }
        if (eVar.f9144S) {
            if (this.f9179c.f9170x) {
                this.f9184h = 2;
            } else {
                this.f9184h = 1;
            }
            this.f9178b.setVibrate(null);
            this.f9178b.setSound(null);
            int i15 = notification.defaults & (-4);
            notification.defaults = i15;
            this.f9178b.setDefaults(i15);
            if (i14 >= 26) {
                if (android.text.TextUtils.isEmpty(this.f9179c.f9169w)) {
                    androidx.core.app.r.a.g(this.f9178b, "silent");
                }
                androidx.core.app.r.e.d(this.f9178b, this.f9184h);
            }
        }
    }

    private void b(androidx.core.app.q.a aVar) {
        int i9 = android.os.Build.VERSION.SDK_INT;
        androidx.core.graphics.drawable.IconCompat d9 = aVar.d();
        android.app.Notification.Action.Builder a9 = i9 >= 23 ? androidx.core.app.r.c.a(d9 != null ? d9.l() : null, aVar.h(), aVar.a()) : androidx.core.app.r.a.e(d9 != null ? d9.e() : 0, aVar.h(), aVar.a());
        if (aVar.e() != null) {
            for (android.app.RemoteInput remoteInput : androidx.core.app.z.b(aVar.e())) {
                androidx.core.app.r.a.c(a9, remoteInput);
            }
        }
        android.os.Bundle bundle = aVar.c() != null ? new android.os.Bundle(aVar.c()) : new android.os.Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i10 = android.os.Build.VERSION.SDK_INT;
        if (i10 >= 24) {
            androidx.core.app.r.d.a(a9, aVar.b());
        }
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        if (i10 >= 28) {
            androidx.core.app.r.f.a(a9, aVar.f());
        }
        if (i10 >= 29) {
            androidx.core.app.r.g.c(a9, aVar.j());
        }
        if (i10 >= 31) {
            androidx.core.app.r.h.a(a9, aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        androidx.core.app.r.a.b(a9, bundle);
        androidx.core.app.r.a.a(this.f9178b, androidx.core.app.r.a.d(a9));
    }

    private static java.util.List e(java.util.List list, java.util.List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        y.b bVar = new y.b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new java.util.ArrayList(bVar);
    }

    private static java.util.List g(java.util.List list) {
        if (list == null) {
            return null;
        }
        java.util.ArrayList arrayList = new java.util.ArrayList(list.size());
        java.util.Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    private void h(android.app.Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // androidx.core.app.p
    public android.app.Notification.Builder a() {
        return this.f9178b;
    }

    public android.app.Notification c() {
        android.os.Bundle a9;
        android.widget.RemoteViews f9;
        android.widget.RemoteViews d9;
        androidx.core.app.q.f fVar = this.f9179c.f9162p;
        if (fVar != null) {
            fVar.b(this);
        }
        android.widget.RemoteViews e9 = fVar != null ? fVar.e(this) : null;
        android.app.Notification d10 = d();
        if (e9 != null) {
            d10.contentView = e9;
        } else {
            android.widget.RemoteViews remoteViews = this.f9179c.f9133H;
            if (remoteViews != null) {
                d10.contentView = remoteViews;
            }
        }
        if (fVar != null && (d9 = fVar.d(this)) != null) {
            d10.bigContentView = d9;
        }
        if (fVar != null && (f9 = this.f9179c.f9162p.f(this)) != null) {
            d10.headsUpContentView = f9;
        }
        if (fVar != null && (a9 = androidx.core.app.q.a(d10)) != null) {
            fVar.a(a9);
        }
        return d10;
    }

    protected android.app.Notification d() {
        int i9 = android.os.Build.VERSION.SDK_INT;
        if (i9 >= 26) {
            return this.f9178b.build();
        }
        if (i9 >= 24) {
            android.app.Notification build = this.f9178b.build();
            if (this.f9184h != 0) {
                if (androidx.core.app.r.a.f(build) != null && (build.flags & 512) != 0 && this.f9184h == 2) {
                    h(build);
                }
                if (androidx.core.app.r.a.f(build) != null && (build.flags & 512) == 0 && this.f9184h == 1) {
                    h(build);
                }
            }
            return build;
        }
        this.f9178b.setExtras(this.f9183g);
        android.app.Notification build2 = this.f9178b.build();
        android.widget.RemoteViews remoteViews = this.f9180d;
        if (remoteViews != null) {
            build2.contentView = remoteViews;
        }
        android.widget.RemoteViews remoteViews2 = this.f9181e;
        if (remoteViews2 != null) {
            build2.bigContentView = remoteViews2;
        }
        android.widget.RemoteViews remoteViews3 = this.f9185i;
        if (remoteViews3 != null) {
            build2.headsUpContentView = remoteViews3;
        }
        if (this.f9184h != 0) {
            if (androidx.core.app.r.a.f(build2) != null && (build2.flags & 512) != 0 && this.f9184h == 2) {
                h(build2);
            }
            if (androidx.core.app.r.a.f(build2) != null && (build2.flags & 512) == 0 && this.f9184h == 1) {
                h(build2);
            }
        }
        return build2;
    }

    android.content.Context f() {
        return this.f9177a;
    }
}
