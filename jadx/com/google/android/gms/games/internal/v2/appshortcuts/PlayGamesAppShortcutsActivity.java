package com.google.android.gms.games.internal.v2.appshortcuts;

import android.app.Activity;
import android.content.Intent;
import android.os.Looper;
import com.google.android.gms.games.internal.v2.appshortcuts.PlayGamesAppShortcutsActivity;
import h4.A0;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class PlayGamesAppShortcutsActivity extends Activity {

    /* renamed from: a, reason: collision with root package name */
    private Intent f13587a;

    public static /* synthetic */ void a(PlayGamesAppShortcutsActivity playGamesAppShortcutsActivity) {
        playGamesAppShortcutsActivity.startActivityForResult(playGamesAppShortcutsActivity.f13587a, 1005000001);
        playGamesAppShortcutsActivity.finish();
        System.exit(0);
    }

    @Override // android.app.Activity
    protected final void onActivityResult(int i5, int i6, Intent intent) {
        super.onActivityResult(i5, i6, intent);
        if (i5 != 1005000000) {
            return;
        }
        if (i6 != -1) {
            finish();
        } else {
            new A0(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: X3.a
                @Override // java.lang.Runnable
                public final void run() {
                    PlayGamesAppShortcutsActivity.a(PlayGamesAppShortcutsActivity.this);
                }
            }, 50L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0051 A[SYNTHETIC] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected final void onCreate(android.os.Bundle r12) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.games.internal.v2.appshortcuts.PlayGamesAppShortcutsActivity.onCreate(android.os.Bundle):void");
    }
}
