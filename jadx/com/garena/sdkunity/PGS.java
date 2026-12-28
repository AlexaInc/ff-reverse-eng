package com.garena.sdkunity;

import T3.h;
import android.app.Activity;
import android.content.Intent;
import com.google.android.gms.games.achievement.Achievement;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class PGS {

    /* renamed from: c, reason: collision with root package name */
    private static final Gson f12300c = new Gson();

    /* renamed from: a, reason: collision with root package name */
    private volatile ICallback f12301a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f12302b = new Object();

    public static class AchievementInfo {

        @SerializedName("achievementId")
        public String achievementId;

        @SerializedName("currentSteps")
        public int currentSteps;

        @SerializedName("description")
        public String description;

        @SerializedName("name")
        public String name;

        @SerializedName("state")
        public int state;

        @SerializedName("totalSteps")
        public int totalSteps;

        @SerializedName("type")
        public int type;

        @SerializedName("xpValue")
        public long xpValue;
    }

    public static class AchievementResult {

        @SerializedName("achievementId")
        public String achievementId;

        @SerializedName("errorMessage")
        public String errorMessage;

        @SerializedName("isUnlocked")
        public boolean isUnlocked;

        @SerializedName("success")
        public boolean success;
    }

    public interface ICallback {
        void onIncrementAchievementImmediate(long j5, String str);

        void onLoadAchievements(long j5, String str);

        void onRevealAchievementImmediate(long j5, String str);

        void onSetAchievementStepsImmediate(long j5, String str);

        void onShowAchievements(long j5, String str);

        void onUnlockAchievementImmediate(long j5, String str);
    }

    public static class LoadAchievementsResult {

        @SerializedName("achievements")
        public List<AchievementInfo> achievements;

        @SerializedName("errorMessage")
        public String errorMessage;

        @SerializedName("isStale")
        public boolean isStale;

        @SerializedName("success")
        public boolean success;
    }

    public static class ShowAchievementsResult {

        @SerializedName("errorMessage")
        public String errorMessage;

        @SerializedName("success")
        public boolean success;
    }

    private T3.a g() {
        Activity gameActivity = SdkUnity.getGameActivity();
        if (gameActivity == null) {
            return null;
        }
        return h.a(gameActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(long j5, AchievementResult achievementResult) {
        synchronized (this.f12302b) {
            try {
                if (this.f12301a != null) {
                    this.f12301a.onIncrementAchievementImmediate(j5, f12300c.toJson(achievementResult));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(long j5, LoadAchievementsResult loadAchievementsResult) {
        synchronized (this.f12302b) {
            try {
                if (this.f12301a != null) {
                    this.f12301a.onLoadAchievements(j5, f12300c.toJson(loadAchievementsResult));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(long j5, AchievementResult achievementResult) {
        synchronized (this.f12302b) {
            try {
                if (this.f12301a != null) {
                    this.f12301a.onRevealAchievementImmediate(j5, f12300c.toJson(achievementResult));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(long j5, AchievementResult achievementResult) {
        synchronized (this.f12302b) {
            try {
                if (this.f12301a != null) {
                    this.f12301a.onSetAchievementStepsImmediate(j5, f12300c.toJson(achievementResult));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(long j5, ShowAchievementsResult showAchievementsResult) {
        synchronized (this.f12302b) {
            try {
                if (this.f12301a != null) {
                    this.f12301a.onShowAchievements(j5, f12300c.toJson(showAchievementsResult));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m(long j5, AchievementResult achievementResult) {
        synchronized (this.f12302b) {
            try {
                if (this.f12301a != null) {
                    this.f12301a.onUnlockAchievementImmediate(j5, f12300c.toJson(achievementResult));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void clearCallback() {
        synchronized (this.f12302b) {
            this.f12301a = null;
        }
    }

    public String incrementAchievement(String str, int i5) {
        T3.a g5 = g();
        if (g5 == null) {
            return "AchievementsClient is null";
        }
        g5.h(str, i5);
        return null;
    }

    public void incrementAchievementImmediate(final long j5, final String str, int i5) {
        T3.a g5 = g();
        if (g5 != null) {
            g5.a(str, i5).addOnSuccessListener(new OnSuccessListener<Boolean>() { // from class: com.garena.sdkunity.PGS.8
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public void onSuccess(Boolean bool) {
                    AchievementResult achievementResult = new AchievementResult();
                    achievementResult.success = true;
                    achievementResult.achievementId = str;
                    achievementResult.isUnlocked = bool != null && bool.booleanValue();
                    PGS.this.h(j5, achievementResult);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.garena.sdkunity.PGS.7
                @Override // com.google.android.gms.tasks.OnFailureListener
                public void onFailure(Exception exc) {
                    AchievementResult achievementResult = new AchievementResult();
                    achievementResult.success = false;
                    achievementResult.errorMessage = exc.getMessage();
                    achievementResult.achievementId = str;
                    PGS.this.h(j5, achievementResult);
                }
            });
            return;
        }
        AchievementResult achievementResult = new AchievementResult();
        achievementResult.success = false;
        achievementResult.errorMessage = "AchievementsClient is null";
        achievementResult.achievementId = str;
        h(j5, achievementResult);
    }

    public void loadAchievements(final long j5, boolean z5) {
        T3.a g5 = g();
        if (g5 != null) {
            g5.b(z5).addOnSuccessListener(new OnSuccessListener<T3.b>() { // from class: com.garena.sdkunity.PGS.4
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public void onSuccess(T3.b bVar) {
                    LoadAchievementsResult loadAchievementsResult = new LoadAchievementsResult();
                    loadAchievementsResult.success = true;
                    loadAchievementsResult.isStale = bVar.b();
                    loadAchievementsResult.achievements = new ArrayList();
                    com.google.android.gms.games.achievement.a aVar = (com.google.android.gms.games.achievement.a) bVar.a();
                    if (aVar != null) {
                        Iterator it = aVar.iterator();
                        while (it.hasNext()) {
                            Achievement achievement = (Achievement) it.next();
                            AchievementInfo achievementInfo = new AchievementInfo();
                            achievementInfo.achievementId = achievement.c1();
                            achievementInfo.name = achievement.getName();
                            achievementInfo.description = achievement.getDescription();
                            achievementInfo.type = achievement.getType();
                            achievementInfo.state = achievement.getState();
                            achievementInfo.xpValue = achievement.E0();
                            if (achievement.getType() == 1) {
                                achievementInfo.currentSteps = achievement.r1();
                                achievementInfo.totalSteps = achievement.e2();
                            }
                            loadAchievementsResult.achievements.add(achievementInfo);
                        }
                        aVar.release();
                    }
                    PGS.this.i(j5, loadAchievementsResult);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.garena.sdkunity.PGS.3
                @Override // com.google.android.gms.tasks.OnFailureListener
                public void onFailure(Exception exc) {
                    LoadAchievementsResult loadAchievementsResult = new LoadAchievementsResult();
                    loadAchievementsResult.success = false;
                    loadAchievementsResult.errorMessage = exc.getMessage();
                    PGS.this.i(j5, loadAchievementsResult);
                }
            });
            return;
        }
        LoadAchievementsResult loadAchievementsResult = new LoadAchievementsResult();
        loadAchievementsResult.success = false;
        loadAchievementsResult.errorMessage = "AchievementsClient is null";
        i(j5, loadAchievementsResult);
    }

    public String revealAchievement(String str) {
        T3.a g5 = g();
        if (g5 == null) {
            return "AchievementsClient is null";
        }
        g5.d(str);
        return null;
    }

    public void revealAchievementImmediate(final long j5, final String str) {
        T3.a g5 = g();
        if (g5 != null) {
            g5.f(str).addOnSuccessListener(new OnSuccessListener<Void>() { // from class: com.garena.sdkunity.PGS.10
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public void onSuccess(Void r42) {
                    AchievementResult achievementResult = new AchievementResult();
                    achievementResult.success = true;
                    achievementResult.achievementId = str;
                    PGS.this.j(j5, achievementResult);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.garena.sdkunity.PGS.9
                @Override // com.google.android.gms.tasks.OnFailureListener
                public void onFailure(Exception exc) {
                    AchievementResult achievementResult = new AchievementResult();
                    achievementResult.success = false;
                    achievementResult.errorMessage = exc.getMessage();
                    achievementResult.achievementId = str;
                    PGS.this.j(j5, achievementResult);
                }
            });
            return;
        }
        AchievementResult achievementResult = new AchievementResult();
        achievementResult.success = false;
        achievementResult.errorMessage = "AchievementsClient is null";
        achievementResult.achievementId = str;
        j(j5, achievementResult);
    }

    public String setAchievementSteps(String str, int i5) {
        T3.a g5 = g();
        if (g5 == null) {
            return "AchievementsClient is null";
        }
        g5.g(str, i5);
        return null;
    }

    public void setAchievementStepsImmediate(final long j5, final String str, int i5) {
        T3.a g5 = g();
        if (g5 != null) {
            g5.j(str, i5).addOnSuccessListener(new OnSuccessListener<Boolean>() { // from class: com.garena.sdkunity.PGS.12
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public void onSuccess(Boolean bool) {
                    AchievementResult achievementResult = new AchievementResult();
                    achievementResult.success = true;
                    achievementResult.achievementId = str;
                    achievementResult.isUnlocked = bool != null && bool.booleanValue();
                    PGS.this.k(j5, achievementResult);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.garena.sdkunity.PGS.11
                @Override // com.google.android.gms.tasks.OnFailureListener
                public void onFailure(Exception exc) {
                    AchievementResult achievementResult = new AchievementResult();
                    achievementResult.success = false;
                    achievementResult.errorMessage = exc.getMessage();
                    achievementResult.achievementId = str;
                    PGS.this.k(j5, achievementResult);
                }
            });
            return;
        }
        AchievementResult achievementResult = new AchievementResult();
        achievementResult.success = false;
        achievementResult.errorMessage = "AchievementsClient is null";
        achievementResult.achievementId = str;
        k(j5, achievementResult);
    }

    public void setCallback(ICallback iCallback) {
        synchronized (this.f12302b) {
            this.f12301a = iCallback;
        }
    }

    public void showAchievements(final long j5, final int i5) {
        T3.a g5 = g();
        if (g5 != null) {
            g5.c().addOnSuccessListener(new OnSuccessListener<Intent>() { // from class: com.garena.sdkunity.PGS.2
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public void onSuccess(Intent intent) {
                    ShowAchievementsResult showAchievementsResult = new ShowAchievementsResult();
                    Activity gameActivity = SdkUnity.getGameActivity();
                    if (gameActivity == null || intent == null) {
                        showAchievementsResult.success = false;
                        showAchievementsResult.errorMessage = "Activity or intent is null";
                    } else {
                        gameActivity.startActivityForResult(intent, i5);
                        showAchievementsResult.success = true;
                    }
                    PGS.this.l(j5, showAchievementsResult);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.garena.sdkunity.PGS.1
                @Override // com.google.android.gms.tasks.OnFailureListener
                public void onFailure(Exception exc) {
                    ShowAchievementsResult showAchievementsResult = new ShowAchievementsResult();
                    showAchievementsResult.success = false;
                    showAchievementsResult.errorMessage = exc.getMessage();
                    PGS.this.l(j5, showAchievementsResult);
                }
            });
            return;
        }
        ShowAchievementsResult showAchievementsResult = new ShowAchievementsResult();
        showAchievementsResult.success = false;
        showAchievementsResult.errorMessage = "AchievementsClient is null";
        l(j5, showAchievementsResult);
    }

    public String unlockAchievement(String str) {
        T3.a g5 = g();
        if (g5 == null) {
            return "AchievementsClient is null";
        }
        g5.i(str);
        return null;
    }

    public void unlockAchievementImmediate(final long j5, final String str) {
        T3.a g5 = g();
        if (g5 != null) {
            g5.e(str).addOnSuccessListener(new OnSuccessListener<Void>() { // from class: com.garena.sdkunity.PGS.6
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public void onSuccess(Void r42) {
                    AchievementResult achievementResult = new AchievementResult();
                    achievementResult.success = true;
                    achievementResult.isUnlocked = true;
                    achievementResult.achievementId = str;
                    PGS.this.m(j5, achievementResult);
                }
            }).addOnFailureListener(new OnFailureListener() { // from class: com.garena.sdkunity.PGS.5
                @Override // com.google.android.gms.tasks.OnFailureListener
                public void onFailure(Exception exc) {
                    AchievementResult achievementResult = new AchievementResult();
                    achievementResult.success = false;
                    achievementResult.isUnlocked = false;
                    achievementResult.errorMessage = exc.getMessage();
                    achievementResult.achievementId = str;
                    PGS.this.m(j5, achievementResult);
                }
            });
            return;
        }
        AchievementResult achievementResult = new AchievementResult();
        achievementResult.success = false;
        achievementResult.errorMessage = "AchievementsClient is null";
        achievementResult.achievementId = str;
        m(j5, achievementResult);
    }
}
