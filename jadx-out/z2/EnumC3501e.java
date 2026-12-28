package z2;

/* renamed from: z2.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public enum EnumC3501e implements n2.InterfaceC2995h {
    MESSAGE_DIALOG(20140204),
    PHOTOS(20140324),
    VIDEO(20141218),
    MESSENGER_GENERIC_TEMPLATE(20171115),
    MESSENGER_OPEN_GRAPH_MUSIC_TEMPLATE(20171115),
    MESSENGER_MEDIA_TEMPLATE(20171115);


    /* renamed from: a, reason: collision with root package name */
    private int f33017a;

    EnumC3501e(int i9) {
        this.f33017a = i9;
    }

    @Override // n2.InterfaceC2995h
    public int a() {
        return this.f33017a;
    }

    @Override // n2.InterfaceC2995h
    public java.lang.String b() {
        return "com.facebook.platform.action.request.MESSAGE_DIALOG";
    }
}
