package defpackage;

import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.getmaya.android.assistant.MayaVoiceInteractionService;
import java.io.File;

/* renamed from: vi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8139vi {
    public static final C8139vi a = new Object();
    public static volatile long b;
    public static volatile long c;
    public static final M92 d;
    public static final ME1 e;

    /* JADX WARN: Type inference failed for: r0v0, types: [vi, java.lang.Object] */
    static {
        M92 b2 = AbstractC8066vP2.b(Boolean.FALSE);
        d = b2;
        e = new ME1(b2);
    }

    public static boolean b(Context context) {
        boolean z = MayaVoiceInteractionService.N;
        return p13.d(context) || p13.c(context);
    }

    public static C8389wi e(Context context) {
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_assistant_nudge", 0);
            return new C8389wi(sharedPreferences.getInt("blocked", 0), sharedPreferences.getLong("last_blocked_at", 0L), sharedPreferences.getLong("notice_at", 0L), sharedPreferences.getInt("notices", 0), sharedPreferences.getInt("dismissals", 0), sharedPreferences.getLong("tapped_at", 0L), sharedPreferences.getLong("card_traced_at", 0L), sharedPreferences.getLong("became_default_at", 0L), sharedPreferences.getLong("declined_at", 0L));
        } catch (Exception unused) {
            return new C8389wi(0, 0L, 0L, 0, 0, 0L, 0L, 0L, 0L);
        }
    }

    public static void f(Context context, C8389wi c8389wi) {
        try {
            context.getApplicationContext().getSharedPreferences("maya_assistant_nudge", 0).edit().putInt("blocked", c8389wi.a).putLong("last_blocked_at", c8389wi.b).putLong("notice_at", c8389wi.c).putInt("notices", c8389wi.d).putInt("dismissals", c8389wi.e).putLong("tapped_at", c8389wi.f).putLong("card_traced_at", c8389wi.g).putLong("became_default_at", c8389wi.h).putLong("declined_at", c8389wi.i).apply();
        } catch (Throwable unused) {
        }
    }

    public final synchronized void a(Context context, String str) {
        C8389wi a2 = C8389wi.a(e(context), 0, 0L, 0L, 0, 0, 0L, 0L, 0L, System.currentTimeMillis(), 255);
        f(context, a2);
        M92 m92 = d;
        Boolean bool = Boolean.FALSE;
        m92.getClass();
        m92.j(null, bool);
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.cancel(28);
            }
        } catch (Throwable unused) {
        }
        File file = W5.a;
        W5.c("ASSISTANT nudge declined via=" + str + " blocked=" + a2.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e4, code lost:
    
        if ((r0 != 0 || r9 - r0 >= 86400000 || r0 - r9 > 86400000) == false) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean c(Context context, SecurityException securityException, boolean z, boolean z2) {
        String str;
        String str2;
        boolean z3 = true;
        synchronized (this) {
            try {
                int i = Build.VERSION.SDK_INT;
                if (AbstractC3082bU2.b(i, true, securityException.getMessage(), z, z2, false) == 1) {
                    return false;
                }
                boolean b2 = b(context);
                int b3 = AbstractC3082bU2.b(i, true, securityException.getMessage(), z, z2, b2);
                long currentTimeMillis = System.currentTimeMillis();
                int C = AbstractC8195vw.C(b3);
                if (C != 1) {
                    if (C == 2) {
                        C8389wi e2 = e(context);
                        C8389wi a2 = C8389wi.a(e2, e2.a + 1, currentTimeMillis, 0L, 0, 0, 0L, 0L, 0L, 0L, 508);
                        f(context, a2);
                        M92 m92 = d;
                        Boolean valueOf = Boolean.valueOf(AbstractC3082bU2.a(i, a2, currentTimeMillis, b2) && a2.i == 0);
                        m92.getClass();
                        m92.j(null, valueOf);
                        if (a2.a != 1) {
                            if (currentTimeMillis - b >= 900000) {
                            }
                            if (AbstractC3082bU2.a(i, a2, currentTimeMillis, b2) && a2.h == 0 && a2.e < 2 && a2.i == 0) {
                                long j = a2.c;
                            }
                            z3 = false;
                            return z3;
                        }
                        b = currentTimeMillis;
                        File file = W5.a;
                        W5.c("WAKE blocked by while-in-use rule (not default assistant) count=" + a2.a);
                        if (AbstractC3082bU2.a(i, a2, currentTimeMillis, b2)) {
                            long j2 = a2.c;
                        }
                        z3 = false;
                        return z3;
                    }
                    if (C != 3) {
                        return false;
                    }
                }
                if (currentTimeMillis - c >= 900000) {
                    c = currentTimeMillis;
                    if (b3 == 4) {
                        boolean z4 = MayaVoiceInteractionService.N;
                        str = " assistant=" + p13.d(context) + " vis=" + p13.c(context) + " visBound=" + MayaVoiceInteractionService.N;
                    } else {
                        str = "";
                    }
                    File file2 = W5.a;
                    if (b3 == 1) {
                        str2 = "not_this_rule";
                    } else if (b3 == 2) {
                        str2 = "mic_not_granted";
                    } else if (b3 == 3) {
                        str2 = "while_in_use";
                    } else {
                        if (b3 != 4) {
                            throw null;
                        }
                        str2 = "while_in_use_as_assistant";
                    }
                    W5.c("WAKE microphone promotion refused, kind=" + str2 + str + " (no assistant nudge)");
                }
                return false;
            } finally {
            }
        }
    }

    public final void d(Context context, String str) {
        synchronized (this) {
            f(context, C8389wi.a(e(context), 0, 0L, 0L, 0, 0, System.currentTimeMillis(), 0L, 0L, 0L, 223));
        }
        File file = W5.a;
        W5.c("ASSISTANT nudge tapped via=".concat(str));
        boolean z = MayaVoiceInteractionService.N;
        p13.e(context);
    }
}
