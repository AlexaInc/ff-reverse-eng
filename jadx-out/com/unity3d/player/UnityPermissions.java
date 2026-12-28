package com.unity3d.player;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class UnityPermissions {
    private static final java.lang.String SKIP_DIALOG_METADATA_NAME = "unityplayer.SkipPermissionsDialog";

    public static class ModalWaitForPermissionResponse implements com.unity3d.player.IPermissionRequestCallbacks {
        private boolean haveResponse = false;

        @Override // com.unity3d.player.IPermissionRequestCallbacks
        public synchronized void onPermissionDenied(java.lang.String str) {
            this.haveResponse = true;
            notify();
        }

        @Override // com.unity3d.player.IPermissionRequestCallbacks
        public synchronized void onPermissionDeniedAndDontAskAgain(java.lang.String str) {
            this.haveResponse = true;
            notify();
        }

        @Override // com.unity3d.player.IPermissionRequestCallbacks
        public synchronized void onPermissionGranted(java.lang.String str) {
            this.haveResponse = true;
            notify();
        }

        public synchronized void waitForResponse() {
            if (this.haveResponse) {
                return;
            }
            wait();
        }
    }

    private static boolean checkInfoForMetadata(android.content.pm.PackageItemInfo packageItemInfo) {
        try {
            return packageItemInfo.metaData.getBoolean(SKIP_DIALOG_METADATA_NAME);
        } catch (java.lang.Exception unused) {
            return false;
        }
    }

    public static boolean hasUserAuthorizedPermission(android.content.Context context, java.lang.String str) {
        return context.checkCallingOrSelfPermission(str) == 0;
    }

    public static void requestUserPermissions(android.app.Activity activity, java.lang.String[] strArr, com.unity3d.player.IPermissionRequestCallbacks iPermissionRequestCallbacks) {
        if (!com.unity3d.player.PlatformSupport.MARSHMALLOW_SUPPORT || activity == null || strArr == null) {
            return;
        }
        android.app.FragmentManager fragmentManager = activity.getFragmentManager();
        java.lang.String valueOf = java.lang.String.valueOf(com.unity3d.player.PermissionFragment.UNITY_PERMISSION_REQUEST_CODE);
        if (fragmentManager.findFragmentByTag(valueOf) == null) {
            com.unity3d.player.PermissionFragment permissionFragment = new com.unity3d.player.PermissionFragment(activity, iPermissionRequestCallbacks);
            android.os.Bundle bundle = new android.os.Bundle();
            bundle.putStringArray(com.unity3d.player.PermissionFragment.PERMISSION_NAMES, strArr);
            permissionFragment.setArguments(bundle);
            android.app.FragmentTransaction beginTransaction = fragmentManager.beginTransaction();
            beginTransaction.add(0, permissionFragment, valueOf);
            beginTransaction.commit();
        }
    }

    public static boolean skipPermissionsDialog(android.app.Activity activity) {
        android.content.pm.ActivityInfo activityInfo;
        android.content.pm.ApplicationInfo applicationInfo;
        if (!com.unity3d.player.PlatformSupport.MARSHMALLOW_SUPPORT) {
            return false;
        }
        try {
            android.content.pm.PackageManager packageManager = activity.getPackageManager();
            activityInfo = packageManager.getActivityInfo(activity.getComponentName(), 128);
            applicationInfo = packageManager.getApplicationInfo(activity.getPackageName(), 128);
        } catch (java.lang.Exception unused) {
        }
        if (checkInfoForMetadata(activityInfo)) {
            return true;
        }
        return checkInfoForMetadata(applicationInfo);
    }
}
