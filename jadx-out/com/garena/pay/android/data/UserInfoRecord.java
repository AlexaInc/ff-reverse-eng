package com.garena.pay.android.data;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class UserInfoRecord {
    private volatile com.garena.pay.android.data.UserInfoRecord.UserInfo userInfo = null;

    public static final class UserInfo {
        public final java.lang.String openId;
        public final int roleId;
        public final int serverId;

        public UserInfo(java.lang.String str, int i9, int i10) {
            this.openId = str;
            this.serverId = i9;
            this.roleId = i10;
        }
    }

    public synchronized com.garena.pay.android.data.UserInfoRecord.UserInfo a() {
        return this.userInfo;
    }

    public synchronized void b(java.lang.String str, int i9, int i10) {
        this.userInfo = new com.garena.pay.android.data.UserInfoRecord.UserInfo(str, i9, i10);
    }
}
