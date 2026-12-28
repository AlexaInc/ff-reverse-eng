package z2;

import n2.InterfaceC2221h;

/* renamed from: z2.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public enum EnumC2528e implements InterfaceC2221h {
    MESSAGE_DIALOG(20140204),
    PHOTOS(20140324),
    VIDEO(20141218),
    MESSENGER_GENERIC_TEMPLATE(20171115),
    MESSENGER_OPEN_GRAPH_MUSIC_TEMPLATE(20171115),
    MESSENGER_MEDIA_TEMPLATE(20171115);


    /* renamed from: a, reason: collision with root package name */
    private int f24099a;

    EnumC2528e(int i5) {
        this.f24099a = i5;
    }

    @Override // n2.InterfaceC2221h
    public int a() {
        return this.f24099a;
    }

    @Override // n2.InterfaceC2221h
    public String b() {
        return "com.facebook.platform.action.request.MESSAGE_DIALOG";
    }
}
