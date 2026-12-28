package o7;

/* renamed from: o7.e, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class FragmentC3054e extends android.app.Fragment {

    /* renamed from: a, reason: collision with root package name */
    private android.media.projection.MediaProjectionManager f29890a;

    /* renamed from: b, reason: collision with root package name */
    private n7.h f29891b;

    private void b(android.content.Context context) {
        c();
    }

    public void a() {
        this.f29890a = null;
        getActivity().getFragmentManager().beginTransaction().remove(this).commit();
    }

    public void c() {
        android.media.projection.MediaProjectionManager mediaProjectionManager = (android.media.projection.MediaProjectionManager) getActivity().getSystemService("media_projection");
        this.f29890a = mediaProjectionManager;
        startActivityForResult(mediaProjectionManager.createScreenCaptureIntent(), 1111, null);
    }

    public void d(n7.h hVar) {
        this.f29891b = hVar;
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i9, int i10, android.content.Intent intent) {
        if (i9 == 1111) {
            if (i10 == -1) {
                n7.h hVar = this.f29891b;
                if (hVar != null) {
                    hVar.b(intent);
                }
            } else {
                n7.h hVar2 = this.f29891b;
                if (hVar2 != null) {
                    hVar2.a("SCREEN_RECORDING_PERMISSION_UNAVAILABLE");
                }
            }
            a();
        }
    }

    @Override // android.app.Fragment
    public void onAttach(android.app.Activity activity) {
        super.onAttach(activity);
        b(activity);
    }
}
