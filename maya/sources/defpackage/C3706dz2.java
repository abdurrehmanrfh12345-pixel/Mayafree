package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.time.LocalDate;
import java.util.Set;

/* renamed from: dz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3706dz2 {
    public static final C3706dz2 a = new Object();
    public static final M92 b;
    public static final ME1 c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, dz2] */
    static {
        M92 b2 = AbstractC8066vP2.b(null);
        b = b2;
        c = new ME1(b2);
    }

    public static boolean a(Context context, EnumC4208fz2 enumC4208fz2) {
        Object rk1;
        Object rk12;
        switch (enumC4208fz2) {
            case MIC_PERMISSION:
                return AbstractC4040fJ2.a(context);
            case MIC_SILENCED:
            case MIC_BUSY:
            case LEASE:
                try {
                    C3160bo0 c3160bo0 = MayaForegroundService.p5;
                    C3160bo0.s(2, context, "by the wake health card", false);
                    rk1 = C0589Fq2.a;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                return !(rk1 instanceof RK1);
            case BATTERY:
                return AbstractC4040fJ2.c(context);
            case AUTOSTART:
            case SWIPE_KILL:
                try {
                    C3707e c3707e = C3707e.a;
                    rk12 = Boolean.valueOf(C3707e.i(context));
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                Object obj = Boolean.FALSE;
                if (rk12 instanceof RK1) {
                    rk12 = obj;
                }
                return ((Boolean) rk12).booleanValue();
            default:
                throw new RuntimeException();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:1|(1:3)(1:51)|4|(6:6|(1:8)(1:49)|9|(1:48)(1:15)|16|(14:18|19|(1:21)(1:47)|(3:43|44|(1:46))|23|24|(1:26)|27|28|29|30|(1:32)|33|34))|50|19|(0)(0)|(0)|23|24|(0)|27|28|29|30|(0)|33|34) */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0083, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0084, code lost:
    
        r11 = new defpackage.RK1(r11);
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4959iz2 b(Context context) {
        boolean z;
        Object rk1;
        Object rk12;
        Object systemService = context.getSystemService("power");
        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
        boolean c2 = AbstractC4088fV2.f(context).c();
        C8363wb1 c8363wb1 = C8363wb1.a;
        boolean z2 = false;
        if (!C8363wb1.c()) {
            long j = C8363wb1.e;
            if (((!(C8363wb1.b == 1) || C8363wb1.d || j == 0) ? 0L : SystemClock.elapsedRealtime() - j) <= 0) {
                z = false;
                boolean z3 = RQ2.b(context, "android.permission.RECORD_AUDIO") != 0;
                if (powerManager != null) {
                    try {
                        if (powerManager.isIgnoringBatteryOptimizations(context.getPackageName())) {
                            z2 = true;
                        }
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                }
                rk1 = Boolean.valueOf(z2);
                Object obj = Boolean.TRUE;
                if (rk1 instanceof RK1) {
                    rk1 = obj;
                }
                boolean booleanValue = ((Boolean) rk1).booleanValue();
                C3707e c3707e = C3707e.a;
                rk12 = Boolean.valueOf(C3707e.d(context));
                Object obj2 = Boolean.FALSE;
                if (rk12 instanceof RK1) {
                    rk12 = obj2;
                }
                return new C4959iz2(c2, z, z3, booleanValue, ((Boolean) rk12).booleanValue(), ((Boolean) C8139vi.e.N.getValue()).booleanValue());
            }
        }
        z = true;
        if (RQ2.b(context, "android.permission.RECORD_AUDIO") != 0) {
        }
        if (powerManager != null) {
        }
        rk1 = Boolean.valueOf(z2);
        Object obj3 = Boolean.TRUE;
        if (rk1 instanceof RK1) {
        }
        boolean booleanValue2 = ((Boolean) rk1).booleanValue();
        C3707e c3707e2 = C3707e.a;
        rk12 = Boolean.valueOf(C3707e.d(context));
        Object obj22 = Boolean.FALSE;
        if (rk12 instanceof RK1) {
        }
        return new C4959iz2(c2, z, z3, booleanValue2, ((Boolean) rk12).booleanValue(), ((Boolean) C8139vi.e.N.getValue()).booleanValue());
    }

    public static C5461kz2 c(Context context) {
        String str = "";
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("maya_wake_health", 0);
            long j = sharedPreferences.getLong("since", 0L);
            long j2 = sharedPreferences.getLong("day", Long.MIN_VALUE);
            int i = sharedPreferences.getInt("day_wakes", 0);
            int i2 = sharedPreferences.getInt("day_button", 0);
            int i3 = sharedPreferences.getInt("day_mic_denied", 0);
            int i4 = sharedPreferences.getInt("day_mic_busy", 0);
            int i5 = sharedPreferences.getInt("day_silenced", 0);
            int i6 = sharedPreferences.getInt("day_killed", 0);
            int i7 = sharedPreferences.getInt("day_lease", 0);
            long j3 = sharedPreferences.getLong("last_wake_at", 0L);
            long j4 = sharedPreferences.getLong("last_button_at", 0L);
            long j5 = sharedPreferences.getLong("mic_denied_at", 0L);
            long j6 = sharedPreferences.getLong("mic_busy_at", 0L);
            long j7 = sharedPreferences.getLong("silenced_at", 0L);
            long j8 = sharedPreferences.getLong("killed_at", 0L);
            long j9 = sharedPreferences.getLong("lease_at", 0L);
            long j10 = sharedPreferences.getLong("armed_at", 0L);
            long j11 = sharedPreferences.getLong("armed_boot", 0L);
            int i8 = sharedPreferences.getInt("armed_version", 0);
            long j12 = sharedPreferences.getLong("off_at", 0L);
            long j13 = sharedPreferences.getLong("hint_day", Long.MIN_VALUE);
            int i9 = sharedPreferences.getInt("dismissals", 0);
            long j14 = sharedPreferences.getLong("dismissed_day", Long.MIN_VALUE);
            long j15 = sharedPreferences.getLong("tapped_day", Long.MIN_VALUE);
            long j16 = sharedPreferences.getLong("check_day", Long.MIN_VALUE);
            String string = sharedPreferences.getString("check_why", "");
            if (string != null) {
                str = string;
            }
            return new C5461kz2(j, j2, i, i2, i3, i4, i5, i6, i7, j3, j4, j5, j6, j7, j8, j9, j10, j11, i8, j12, j13, i9, j14, j15, j16, str, sharedPreferences.getLong("swiped_at", 0L), sharedPreferences.getLong("swipe_killed_at", 0L));
        } catch (Exception unused) {
            return new C5461kz2(0L, Long.MIN_VALUE, 0, 0, 0, 0, 0, 0, 0, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0, 0L, Long.MIN_VALUE, 0, Long.MIN_VALUE, Long.MIN_VALUE, Long.MIN_VALUE, "", 0L, 0L);
        }
    }

    public static void f(Context context, C5461kz2 c5461kz2, boolean z) {
        try {
            SharedPreferences.Editor putLong = context.getApplicationContext().getSharedPreferences("maya_wake_health", 0).edit().putLong("since", c5461kz2.a).putLong("day", c5461kz2.b).putInt("day_wakes", c5461kz2.c).putInt("day_button", c5461kz2.d).putInt("day_mic_denied", c5461kz2.e).putInt("day_mic_busy", c5461kz2.f).putInt("day_silenced", c5461kz2.g).putInt("day_killed", c5461kz2.h).putInt("day_lease", c5461kz2.i).putLong("last_wake_at", c5461kz2.j).putLong("last_button_at", c5461kz2.k).putLong("mic_denied_at", c5461kz2.l).putLong("mic_busy_at", c5461kz2.m).putLong("silenced_at", c5461kz2.n).putLong("killed_at", c5461kz2.o).putLong("lease_at", c5461kz2.p).putLong("armed_at", c5461kz2.q).putLong("armed_boot", c5461kz2.r).putInt("armed_version", c5461kz2.s).putLong("off_at", c5461kz2.t).putLong("hint_day", c5461kz2.u).putInt("dismissals", c5461kz2.v).putLong("dismissed_day", c5461kz2.w).putLong("tapped_day", c5461kz2.x).putLong("check_day", c5461kz2.y).putString("check_why", c5461kz2.z).putLong("swiped_at", c5461kz2.A).putLong("swipe_killed_at", c5461kz2.B);
            if (z) {
                putLong.commit();
            } else {
                putLong.apply();
            }
        } catch (Throwable unused) {
        }
    }

    public static long g() {
        Object rk1;
        try {
            rk1 = Long.valueOf(LocalDate.now().toEpochDay());
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = 0L;
        }
        return ((Number) rk1).longValue();
    }

    public static int i() {
        Object rk1;
        try {
            rk1 = Integer.valueOf(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = 0;
        }
        return ((Number) rk1).intValue();
    }

    public final void d(Context context, EnumC4208fz2 enumC4208fz2, boolean z, String str) {
        h(context, false, C2955az2.X);
        if (str.equals("card")) {
            b.i(null);
        }
        File file = W5.a;
        String str2 = z ? "yes" : "no";
        StringBuilder sb = new StringBuilder("WAKE health hint tapped cause=");
        AbstractC3637di0.o(sb, enumC4208fz2.N, " via=", str, " opened=");
        AbstractC8195vw.y(sb, str2);
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, UG1] */
    public final void e(Context context) {
        Object rk1;
        Context applicationContext = context.getApplicationContext();
        try {
            C4959iz2 b2 = b(applicationContext);
            long currentTimeMillis = System.currentTimeMillis();
            long g = g();
            try {
                rk1 = Boolean.valueOf(Log.isLoggable("MayaWakeHealthFast", 2));
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj;
            }
            boolean booleanValue = ((Boolean) rk1).booleanValue();
            long j = booleanValue ? 600000L : 86400000L;
            ?? obj2 = new Object();
            ?? obj3 = new Object();
            h(applicationContext, false, new C3456cz2(currentTimeMillis, g, b2, j, obj2, booleanValue, obj3));
            String str = (String) obj3.N;
            if (str != null) {
                W5.c(str);
            }
            C4459gz2 c4459gz2 = (C4459gz2) obj2.N;
            EnumC4208fz2 enumC4208fz2 = null;
            if (c4459gz2 != null) {
                if (!c4459gz2.b) {
                    c4459gz2 = null;
                }
                if (c4459gz2 != null) {
                    enumC4208fz2 = c4459gz2.a;
                }
            }
            b.i(enumC4208fz2);
        } catch (Exception e) {
            File file = W5.a;
            W5.c("WAKE health facts failed: ".concat(e.getClass().getSimpleName()));
        }
    }

    public final C5461kz2 h(Context context, boolean z, InterfaceC0959Jf0 interfaceC0959Jf0) {
        C5461kz2 c5461kz2;
        String str;
        synchronized (this) {
            long currentTimeMillis = System.currentTimeMillis();
            Set set = C5711lz2.a;
            C5210jz2 f = C5711lz2.f(c(context), g(), currentTimeMillis);
            c5461kz2 = (C5461kz2) interfaceC0959Jf0.j(f.a, Long.valueOf(currentTimeMillis));
            f(context, c5461kz2, z);
            str = f.b;
        }
        if (str != null) {
            W5.c(str);
        }
        return c5461kz2;
    }
}
