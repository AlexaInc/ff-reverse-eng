package androidx.core.app;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.q;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
class r implements p {

    /* renamed from: a, reason: collision with root package name */
    private final Context f6211a;

    /* renamed from: b, reason: collision with root package name */
    private final Notification.Builder f6212b;

    /* renamed from: c, reason: collision with root package name */
    private final q.e f6213c;

    /* renamed from: d, reason: collision with root package name */
    private RemoteViews f6214d;

    /* renamed from: e, reason: collision with root package name */
    private RemoteViews f6215e;

    /* renamed from: f, reason: collision with root package name */
    private final List f6216f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private final Bundle f6217g = new Bundle();

    /* renamed from: h, reason: collision with root package name */
    private int f6218h;

    /* renamed from: i, reason: collision with root package name */
    private RemoteViews f6219i;

    static class a {
        static Notification.Builder a(Notification.Builder builder, Notification.Action action) {
            return builder.addAction(action);
        }

        static Notification.Action.Builder b(Notification.Action.Builder builder, Bundle bundle) {
            return builder.addExtras(bundle);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, RemoteInput remoteInput) {
            return builder.addRemoteInput(remoteInput);
        }

        static Notification.Action d(Notification.Action.Builder builder) {
            return builder.build();
        }

        static Notification.Action.Builder e(int i5, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(i5, charSequence, pendingIntent);
        }

        static String f(Notification notification) {
            return notification.getGroup();
        }

        static Notification.Builder g(Notification.Builder builder, String str) {
            return builder.setGroup(str);
        }

        static Notification.Builder h(Notification.Builder builder, boolean z5) {
            return builder.setGroupSummary(z5);
        }

        static Notification.Builder i(Notification.Builder builder, boolean z5) {
            return builder.setLocalOnly(z5);
        }

        static Notification.Builder j(Notification.Builder builder, String str) {
            return builder.setSortKey(str);
        }
    }

    static class b {
        static Notification.Builder a(Notification.Builder builder, String str) {
            return builder.addPerson(str);
        }

        static Notification.Builder b(Notification.Builder builder, String str) {
            return builder.setCategory(str);
        }

        static Notification.Builder c(Notification.Builder builder, int i5) {
            return builder.setColor(i5);
        }

        static Notification.Builder d(Notification.Builder builder, Notification notification) {
            return builder.setPublicVersion(notification);
        }

        static Notification.Builder e(Notification.Builder builder, Uri uri, Object obj) {
            return builder.setSound(uri, (AudioAttributes) obj);
        }

        static Notification.Builder f(Notification.Builder builder, int i5) {
            return builder.setVisibility(i5);
        }
    }

    static class c {
        static Notification.Action.Builder a(Icon icon, CharSequence charSequence, PendingIntent pendingIntent) {
            return new Notification.Action.Builder(icon, charSequence, pendingIntent);
        }

        static Notification.Builder b(Notification.Builder builder, Icon icon) {
            return builder.setLargeIcon(icon);
        }

        static Notification.Builder c(Notification.Builder builder, Object obj) {
            return builder.setSmallIcon((Icon) obj);
        }
    }

    static class d {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z5) {
            return builder.setAllowGeneratedReplies(z5);
        }

        static Notification.Builder b(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomBigContentView(remoteViews);
        }

        static Notification.Builder c(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomContentView(remoteViews);
        }

        static Notification.Builder d(Notification.Builder builder, RemoteViews remoteViews) {
            return builder.setCustomHeadsUpContentView(remoteViews);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence[] charSequenceArr) {
            return builder.setRemoteInputHistory(charSequenceArr);
        }
    }

    static class e {
        static Notification.Builder a(Context context, String str) {
            return new Notification.Builder(context, str);
        }

        static Notification.Builder b(Notification.Builder builder, int i5) {
            return builder.setBadgeIconType(i5);
        }

        static Notification.Builder c(Notification.Builder builder, boolean z5) {
            return builder.setColorized(z5);
        }

        static Notification.Builder d(Notification.Builder builder, int i5) {
            return builder.setGroupAlertBehavior(i5);
        }

        static Notification.Builder e(Notification.Builder builder, CharSequence charSequence) {
            return builder.setSettingsText(charSequence);
        }

        static Notification.Builder f(Notification.Builder builder, String str) {
            return builder.setShortcutId(str);
        }

        static Notification.Builder g(Notification.Builder builder, long j5) {
            return builder.setTimeoutAfter(j5);
        }
    }

    static class f {
        static Notification.Action.Builder a(Notification.Action.Builder builder, int i5) {
            return builder.setSemanticAction(i5);
        }
    }

    static class g {
        static Notification.Builder a(Notification.Builder builder, boolean z5) {
            return builder.setAllowSystemGeneratedContextualActions(z5);
        }

        static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
            return builder.setBubbleMetadata(bubbleMetadata);
        }

        static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z5) {
            return builder.setContextual(z5);
        }
    }

    static class h {
        static Notification.Action.Builder a(Notification.Action.Builder builder, boolean z5) {
            return builder.setAuthenticationRequired(z5);
        }

        static Notification.Builder b(Notification.Builder builder, int i5) {
            return builder.setForegroundServiceBehavior(i5);
        }
    }

    r(q.e eVar) {
        int i5;
        Object obj;
        this.f6213c = eVar;
        Context context = eVar.f6181a;
        this.f6211a = context;
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            this.f6212b = e.a(context, eVar.f6170K);
        } else {
            this.f6212b = new Notification.Builder(eVar.f6181a);
        }
        Notification notification = eVar.f6177R;
        this.f6212b.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.f6189i).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f6185e).setContentText(eVar.f6186f).setContentInfo(eVar.f6191k).setContentIntent(eVar.f6187g).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.f6188h, (notification.flags & 128) != 0).setNumber(eVar.f6192l).setProgress(eVar.f6200t, eVar.f6201u, eVar.f6202v);
        if (i6 < 23) {
            Notification.Builder builder = this.f6212b;
            IconCompat iconCompat = eVar.f6190j;
            builder.setLargeIcon(iconCompat == null ? null : iconCompat.d());
        } else {
            Notification.Builder builder2 = this.f6212b;
            IconCompat iconCompat2 = eVar.f6190j;
            c.b(builder2, iconCompat2 == null ? null : iconCompat2.m(context));
        }
        this.f6212b.setSubText(eVar.f6197q).setUsesChronometer(eVar.f6195o).setPriority(eVar.f6193m);
        ArrayList arrayList = eVar.f6182b;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj2 = arrayList.get(i7);
            i7++;
            b((q.a) obj2);
        }
        Bundle bundle = eVar.f6163D;
        if (bundle != null) {
            this.f6217g.putAll(bundle);
        }
        int i8 = Build.VERSION.SDK_INT;
        this.f6214d = eVar.f6167H;
        this.f6215e = eVar.f6168I;
        this.f6212b.setShowWhen(eVar.f6194n);
        a.i(this.f6212b, eVar.f6206z);
        a.g(this.f6212b, eVar.f6203w);
        a.j(this.f6212b, eVar.f6205y);
        a.h(this.f6212b, eVar.f6204x);
        this.f6218h = eVar.f6174O;
        b.b(this.f6212b, eVar.f6162C);
        b.c(this.f6212b, eVar.f6164E);
        b.f(this.f6212b, eVar.f6165F);
        b.d(this.f6212b, eVar.f6166G);
        b.e(this.f6212b, notification.sound, notification.audioAttributes);
        List e5 = i8 < 28 ? e(g(eVar.f6183c), eVar.f6180U) : eVar.f6180U;
        if (e5 != null && !e5.isEmpty()) {
            Iterator it = e5.iterator();
            while (it.hasNext()) {
                b.a(this.f6212b, (String) it.next());
            }
        }
        this.f6219i = eVar.f6169J;
        if (eVar.f6184d.size() > 0) {
            Bundle bundle2 = eVar.c().getBundle("android.car.EXTENSIONS");
            bundle2 = bundle2 == null ? new Bundle() : bundle2;
            Bundle bundle3 = new Bundle(bundle2);
            Bundle bundle4 = new Bundle();
            for (int i9 = 0; i9 < eVar.f6184d.size(); i9++) {
                bundle4.putBundle(Integer.toString(i9), s.a((q.a) eVar.f6184d.get(i9)));
            }
            bundle2.putBundle("invisible_actions", bundle4);
            bundle3.putBundle("invisible_actions", bundle4);
            eVar.c().putBundle("android.car.EXTENSIONS", bundle2);
            this.f6217g.putBundle("android.car.EXTENSIONS", bundle3);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 23 && (obj = eVar.f6179T) != null) {
            c.c(this.f6212b, obj);
        }
        if (i10 >= 24) {
            this.f6212b.setExtras(eVar.f6163D);
            d.e(this.f6212b, eVar.f6199s);
            RemoteViews remoteViews = eVar.f6167H;
            if (remoteViews != null) {
                d.c(this.f6212b, remoteViews);
            }
            RemoteViews remoteViews2 = eVar.f6168I;
            if (remoteViews2 != null) {
                d.b(this.f6212b, remoteViews2);
            }
            RemoteViews remoteViews3 = eVar.f6169J;
            if (remoteViews3 != null) {
                d.d(this.f6212b, remoteViews3);
            }
        }
        if (i10 >= 26) {
            e.b(this.f6212b, eVar.f6171L);
            e.e(this.f6212b, eVar.f6198r);
            e.f(this.f6212b, eVar.f6172M);
            e.g(this.f6212b, eVar.f6173N);
            e.d(this.f6212b, eVar.f6174O);
            if (eVar.f6161B) {
                e.c(this.f6212b, eVar.f6160A);
            }
            if (!TextUtils.isEmpty(eVar.f6170K)) {
                this.f6212b.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i10 >= 28) {
            Iterator it2 = eVar.f6183c.iterator();
            if (it2.hasNext()) {
                android.support.v4.media.session.b.a(it2.next());
                throw null;
            }
        }
        if (i10 >= 29) {
            g.a(this.f6212b, eVar.f6176Q);
            g.b(this.f6212b, q.d.a(null));
        }
        if (i10 >= 31 && (i5 = eVar.f6175P) != 0) {
            h.b(this.f6212b, i5);
        }
        if (eVar.f6178S) {
            if (this.f6213c.f6204x) {
                this.f6218h = 2;
            } else {
                this.f6218h = 1;
            }
            this.f6212b.setVibrate(null);
            this.f6212b.setSound(null);
            int i11 = notification.defaults & (-4);
            notification.defaults = i11;
            this.f6212b.setDefaults(i11);
            if (i10 >= 26) {
                if (TextUtils.isEmpty(this.f6213c.f6203w)) {
                    a.g(this.f6212b, "silent");
                }
                e.d(this.f6212b, this.f6218h);
            }
        }
    }

    private void b(q.a aVar) {
        int i5 = Build.VERSION.SDK_INT;
        IconCompat d5 = aVar.d();
        Notification.Action.Builder a5 = i5 >= 23 ? c.a(d5 != null ? d5.l() : null, aVar.h(), aVar.a()) : a.e(d5 != null ? d5.e() : 0, aVar.h(), aVar.a());
        if (aVar.e() != null) {
            for (RemoteInput remoteInput : z.b(aVar.e())) {
                a.c(a5, remoteInput);
            }
        }
        Bundle bundle = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 24) {
            d.a(a5, aVar.b());
        }
        bundle.putInt("android.support.action.semanticAction", aVar.f());
        if (i6 >= 28) {
            f.a(a5, aVar.f());
        }
        if (i6 >= 29) {
            g.c(a5, aVar.j());
        }
        if (i6 >= 31) {
            h.a(a5, aVar.i());
        }
        bundle.putBoolean("android.support.action.showsUserInterface", aVar.g());
        a.b(a5, bundle);
        a.a(this.f6212b, a.d(a5));
    }

    private static List e(List list, List list2) {
        if (list == null) {
            return list2;
        }
        if (list2 == null) {
            return list;
        }
        y.b bVar = new y.b(list.size() + list2.size());
        bVar.addAll(list);
        bVar.addAll(list2);
        return new ArrayList(bVar);
    }

    private static List g(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return arrayList;
        }
        android.support.v4.media.session.b.a(it.next());
        throw null;
    }

    private void h(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -4;
    }

    @Override // androidx.core.app.p
    public Notification.Builder a() {
        return this.f6212b;
    }

    public Notification c() {
        Bundle a5;
        RemoteViews f5;
        RemoteViews d5;
        q.f fVar = this.f6213c.f6196p;
        if (fVar != null) {
            fVar.b(this);
        }
        RemoteViews e5 = fVar != null ? fVar.e(this) : null;
        Notification d6 = d();
        if (e5 != null) {
            d6.contentView = e5;
        } else {
            RemoteViews remoteViews = this.f6213c.f6167H;
            if (remoteViews != null) {
                d6.contentView = remoteViews;
            }
        }
        if (fVar != null && (d5 = fVar.d(this)) != null) {
            d6.bigContentView = d5;
        }
        if (fVar != null && (f5 = this.f6213c.f6196p.f(this)) != null) {
            d6.headsUpContentView = f5;
        }
        if (fVar != null && (a5 = q.a(d6)) != null) {
            fVar.a(a5);
        }
        return d6;
    }

    protected Notification d() {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 26) {
            return this.f6212b.build();
        }
        if (i5 >= 24) {
            Notification build = this.f6212b.build();
            if (this.f6218h != 0) {
                if (a.f(build) != null && (build.flags & 512) != 0 && this.f6218h == 2) {
                    h(build);
                }
                if (a.f(build) != null && (build.flags & 512) == 0 && this.f6218h == 1) {
                    h(build);
                }
            }
            return build;
        }
        this.f6212b.setExtras(this.f6217g);
        Notification build2 = this.f6212b.build();
        RemoteViews remoteViews = this.f6214d;
        if (remoteViews != null) {
            build2.contentView = remoteViews;
        }
        RemoteViews remoteViews2 = this.f6215e;
        if (remoteViews2 != null) {
            build2.bigContentView = remoteViews2;
        }
        RemoteViews remoteViews3 = this.f6219i;
        if (remoteViews3 != null) {
            build2.headsUpContentView = remoteViews3;
        }
        if (this.f6218h != 0) {
            if (a.f(build2) != null && (build2.flags & 512) != 0 && this.f6218h == 2) {
                h(build2);
            }
            if (a.f(build2) != null && (build2.flags & 512) == 0 && this.f6218h == 1) {
                h(build2);
            }
        }
        return build2;
    }

    Context f() {
        return this.f6211a;
    }
}
