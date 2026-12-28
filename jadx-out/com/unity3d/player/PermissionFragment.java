package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class PermissionFragment extends android.app.Fragment {
    public static final java.lang.String PERMISSION_NAMES = "PermissionNames";
    public static final int UNITY_PERMISSION_REQUEST_CODE = 96489;
    private final android.app.Activity m_Activity;
    private final android.os.Looper m_Looper;
    private final com.unity3d.player.IPermissionRequestCallbacks m_ResultCallbacks;

    public PermissionFragment() {
        this.m_ResultCallbacks = null;
        this.m_Activity = null;
        this.m_Looper = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportAllDenied(java.lang.String[] strArr) {
        for (java.lang.String str : strArr) {
            this.m_ResultCallbacks.onPermissionDenied(str);
        }
    }

    @Override // android.app.Fragment
    public void onCreate(android.os.Bundle bundle) {
        super.onCreate(bundle);
        requestPermissions(getArguments().getStringArray(PERMISSION_NAMES), UNITY_PERMISSION_REQUEST_CODE);
    }

    @Override // android.app.Fragment
    public void onRequestPermissionsResult(int i9, java.lang.String[] strArr, int[] iArr) {
        boolean shouldShowRequestPermissionRationale;
        if (i9 != 96489) {
            return;
        }
        if (strArr.length != 0) {
            for (int i10 = 0; i10 < strArr.length && i10 < iArr.length; i10++) {
                int i11 = iArr[i10];
                com.unity3d.player.IPermissionRequestCallbacks iPermissionRequestCallbacks = this.m_ResultCallbacks;
                if (iPermissionRequestCallbacks != null && this.m_Activity != null && this.m_Looper != null) {
                    if (iPermissionRequestCallbacks instanceof com.unity3d.player.UnityPermissions.ModalWaitForPermissionResponse) {
                        iPermissionRequestCallbacks.onPermissionGranted(strArr[i10]);
                    } else {
                        java.lang.String str = strArr[i10];
                        if (str == null) {
                            str = "<null>";
                        }
                        android.os.Handler handler = new android.os.Handler(this.m_Looper);
                        com.unity3d.player.IPermissionRequestCallbacks iPermissionRequestCallbacks2 = this.m_ResultCallbacks;
                        int i12 = iArr[i10];
                        shouldShowRequestPermissionRationale = this.m_Activity.shouldShowRequestPermissionRationale(str);
                        handler.post(new com.unity3d.player.l(iPermissionRequestCallbacks2, str, i12, shouldShowRequestPermissionRationale));
                    }
                }
            }
        } else if (this.m_ResultCallbacks != null && this.m_Activity != null && this.m_Looper != null) {
            java.lang.String[] stringArray = getArguments().getStringArray(PERMISSION_NAMES);
            if (this.m_ResultCallbacks instanceof com.unity3d.player.UnityPermissions.ModalWaitForPermissionResponse) {
                reportAllDenied(stringArray);
            } else {
                new android.os.Handler(this.m_Looper).post(new com.unity3d.player.k(this, stringArray));
            }
        }
        android.app.FragmentTransaction beginTransaction = getActivity().getFragmentManager().beginTransaction();
        beginTransaction.remove(this);
        beginTransaction.commit();
    }

    public PermissionFragment(android.app.Activity activity, com.unity3d.player.IPermissionRequestCallbacks iPermissionRequestCallbacks) {
        this.m_ResultCallbacks = iPermissionRequestCallbacks;
        this.m_Activity = activity;
        this.m_Looper = android.os.Looper.myLooper();
    }
}
