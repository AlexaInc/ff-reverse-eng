package com.google.android.gms.games.achievement;

/* loaded from: /home/user/ff_apk/classes.dex */
public class a extends y3.AbstractC3473a {
    public a(com.google.android.gms.common.data.DataHolder dataHolder) {
        super(dataHolder);
    }

    @Override // y3.InterfaceC3474b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.google.android.gms.games.achievement.Achievement get(int i9) {
        return new com.google.android.gms.games.achievement.AchievementRef(this.f32864a, i9);
    }
}
