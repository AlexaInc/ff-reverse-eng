package com.google.android.gms.games.achievement;

import com.google.android.gms.common.data.DataHolder;
import y3.AbstractC2512a;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class a extends AbstractC2512a {
    public a(DataHolder dataHolder) {
        super(dataHolder);
    }

    @Override // y3.InterfaceC2513b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Achievement get(int i5) {
        return new AchievementRef(this.f24067a, i5);
    }
}
