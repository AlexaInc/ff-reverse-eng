package o7;

/* renamed from: o7.c, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public class FragmentC3052c extends android.app.Fragment {

    /* renamed from: a, reason: collision with root package name */
    private n7.c f29889a;

    public static void b(android.content.Context context, java.util.ArrayList arrayList, n7.c cVar) {
        if (android.os.Build.VERSION.SDK_INT < 23 || arrayList.size() == 0) {
            if (cVar != null) {
                cVar.b();
                return;
            }
            return;
        }
        o7.FragmentC3052c fragmentC3052c = new o7.FragmentC3052c();
        fragmentC3052c.c(cVar);
        android.os.Bundle bundle = new android.os.Bundle();
        bundle.putStringArray("PERMISSION_LIST", (java.lang.String[]) arrayList.toArray(new java.lang.String[arrayList.size()]));
        fragmentC3052c.setArguments(bundle);
        android.app.FragmentTransaction beginTransaction = ((android.app.Activity) context).getFragmentManager().beginTransaction();
        beginTransaction.add(0, fragmentC3052c);
        beginTransaction.commit();
    }

    private boolean d(int[] iArr) {
        if (iArr.length < 1) {
            return false;
        }
        for (int i9 : iArr) {
            if (i9 != 0) {
                return false;
            }
        }
        return true;
    }

    public void a() {
        this.f29889a = null;
        getActivity().getFragmentManager().beginTransaction().remove(this).commit();
    }

    public void c(n7.c cVar) {
        this.f29889a = cVar;
    }

    @Override // android.app.Fragment
    public void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        java.lang.String[] stringArray = getArguments().getStringArray("PERMISSION_LIST");
        if (!p7.AbstractC3124c.o(getActivity(), stringArray)) {
            if (android.os.Build.VERSION.SDK_INT >= 23) {
                requestPermissions(stringArray, 1112);
            }
        } else {
            n7.c cVar = this.f29889a;
            if (cVar != null) {
                cVar.b();
            }
            a();
        }
    }

    @Override // android.app.Fragment
    public void onRequestPermissionsResult(int i9, java.lang.String[] strArr, int[] iArr) {
        if (i9 != 1112) {
            return;
        }
        if (d(iArr)) {
            n7.c cVar = this.f29889a;
            if (cVar != null) {
                cVar.b();
            }
        } else {
            n7.c cVar2 = this.f29889a;
            if (cVar2 != null) {
                cVar2.a();
            }
        }
        a();
    }
}
