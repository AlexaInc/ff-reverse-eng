package com.google.android.gms.games.internal.v2.appshortcuts;

import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.os.PersistableBundle;
import com.google.android.gms.games.internal.v2.appshortcuts.zzh;
import com.google.android.gms.tasks.AbstractC1429c;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import h4.AbstractC1587z0;
import h4.M0;
import h4.P0;
import h4.U0;
import java.util.Iterator;
import java.util.List;
import x3.AbstractC2489p;
import x3.InterfaceC2485l;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class d extends e {

    /* renamed from: a, reason: collision with root package name */
    private final Context f13591a;

    public d(Context context) {
        super(null);
        this.f13591a = context.getApplicationContext();
    }

    static /* synthetic */ zzh c(P0 p02, P0 p03, Task task) {
        return task.isSuccessful() ? (zzh) task.getResult() : e(p02, p03);
    }

    public static /* synthetic */ void d(d dVar) {
        Object systemService;
        List dynamicShortcuts;
        List pinnedShortcuts;
        Task f5;
        Context context = dVar.f13591a;
        final zzs a5 = p.a(context, PlayGamesAppShortcutsActivity.class);
        systemService = context.getSystemService((Class<Object>) X3.g.a());
        final ShortcutManager a6 = X3.h.a(systemService);
        dynamicShortcuts = a6.getDynamicShortcuts();
        final P0 g5 = g(dynamicShortcuts);
        pinnedShortcuts = a6.getPinnedShortcuts();
        final P0 g6 = g(pinnedShortcuts);
        if (a5 == null || a5.zza() <= 0) {
            f5 = AbstractC1429c.f(e(g5, g6));
        } else {
            final n nVar = new n(dVar.f13591a);
            f5 = nVar.j(AbstractC2489p.a().e(6744).d(T3.m.f2563g).c(false).b(new InterfaceC2485l() { // from class: com.google.android.gms.games.internal.v2.appshortcuts.h
                @Override // x3.InterfaceC2485l
                public final void a(Object obj, Object obj2) {
                    ((r) ((q) obj).D()).M1(new k(n.this, (TaskCompletionSource) obj2), a5, g5, g6);
                }
            }).a()).continueWith(U0.a(), new Continuation() { // from class: com.google.android.gms.games.internal.v2.appshortcuts.b
                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    return d.c(P0.this, g6, task);
                }
            });
        }
        f5.addOnSuccessListener(U0.a(), new OnSuccessListener() { // from class: X3.f
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                zzh zzhVar = (zzh) obj;
                List L22 = zzhVar.L2();
                ShortcutManager shortcutManager = a6;
                if (L22 != null && !L22.isEmpty()) {
                    shortcutManager.removeDynamicShortcuts(L22);
                }
                List I22 = zzhVar.I2();
                if (I22 != null && !I22.isEmpty()) {
                    shortcutManager.addDynamicShortcuts(I22);
                }
                List J22 = zzhVar.J2();
                if (J22 != null && !J22.isEmpty()) {
                    shortcutManager.disableShortcuts(J22);
                }
                List K22 = zzhVar.K2();
                if (K22 == null || K22.isEmpty()) {
                    return;
                }
                shortcutManager.enableShortcuts(K22);
            }
        });
    }

    private static zzh e(P0 p02, P0 p03) {
        return new zzh(f(p02), P0.g(), f(p03), P0.g());
    }

    private static P0 f(P0 p02) {
        M0 m02 = new M0();
        int size = p02.size();
        for (int i5 = 0; i5 < size; i5++) {
            String zza = ((zzj) p02.get(i5)).zza();
            if (zza != null) {
                m02.a(zza);
            }
        }
        return m02.b();
    }

    private static P0 g(List list) {
        boolean isImmutable;
        String id;
        String id2;
        PersistableBundle extras;
        boolean isPinned;
        boolean isEnabled;
        M0 m02 = new M0();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ShortcutInfo a5 = X3.k.a(it.next());
            isImmutable = a5.isImmutable();
            if (!isImmutable) {
                id = a5.getId();
                if (id.startsWith("PLAY_GAMES_SERVICES_")) {
                    id2 = a5.getId();
                    extras = a5.getExtras();
                    isPinned = a5.isPinned();
                    Boolean valueOf = Boolean.valueOf(isPinned);
                    isEnabled = a5.isEnabled();
                    m02.a(new zzj(id2, extras, valueOf, Boolean.valueOf(isEnabled)));
                }
            }
        }
        return m02.b();
    }

    @Override // com.google.android.gms.games.internal.v2.appshortcuts.e
    public final void a() {
        AbstractC1587z0.a();
        new Thread(new Runnable() { // from class: com.google.android.gms.games.internal.v2.appshortcuts.c
            @Override // java.lang.Runnable
            public final void run() {
                d.d(d.this);
            }
        }, "initialize-shortcuts").start();
    }
}
