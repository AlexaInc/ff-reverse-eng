package com.garena.pay.android.data;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class UserInfoRecord {
    private volatile UserInfo userInfo = null;

    public static final class UserInfo {
        public final String openId;
        public final int roleId;
        public final int serverId;

        public UserInfo(String str, int i5, int i6) {
            this.openId = str;
            this.serverId = i5;
            this.roleId = i6;
        }
    }

    public synchronized UserInfo a() {
        return this.userInfo;
    }

    public synchronized void b(String str, int i5, int i6) {
        this.userInfo = new UserInfo(str, i5, i6);
    }
}
