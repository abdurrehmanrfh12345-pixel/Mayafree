package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.TimeZone;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class PG1 {
    public static final PG1 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.a));
    public static volatile F82 c;
    public static volatile F82 d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014e A[LOOP:0: B:45:0x0146->B:47:0x014e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0171 -> B:16:0x00cc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x02bd -> B:14:0x02c7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(InterfaceC7329sT interfaceC7329sT, Context context, C3700dy0 c3700dy0, CS cs) {
        JG1 jg1;
        int i;
        PG1 pg1;
        long currentTimeMillis;
        Context context2;
        LinkedHashSet linkedHashSet;
        JG1 jg12;
        InterfaceC7329sT interfaceC7329sT2;
        C3700dy0 c3700dy02;
        PG1 pg12;
        InterfaceC7329sT interfaceC7329sT3;
        Context context3;
        long j;
        char c2;
        C3700dy0 c3700dy03;
        JG1 jg13;
        LinkedHashSet linkedHashSet2;
        C3700dy0 c3700dy04;
        JG1 jg14;
        boolean optBoolean;
        C3700dy0 c3700dy05;
        JG1 jg15;
        C3776eG1 c3776eG1;
        C3700dy0 c3700dy06;
        JG1 jg16;
        JSONObject jSONObject;
        PG1 pg13 = a;
        if (cs instanceof JG1) {
            JG1 jg17 = (JG1) cs;
            int i2 = jg17.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jg17.X = i2 - Integer.MIN_VALUE;
                jg1 = jg17;
                Object obj = jg1.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = jg1.X;
                F82 f82 = null;
                char c3 = 4;
                int i3 = 2;
                int i4 = 3;
                int i5 = 0;
                if (i != 0) {
                    LX2.c(obj);
                    LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                    pg1 = pg13;
                    currentTimeMillis = System.currentTimeMillis();
                    context2 = context;
                    linkedHashSet = linkedHashSet3;
                    jg12 = jg1;
                    interfaceC7329sT2 = interfaceC7329sT;
                    c3700dy02 = c3700dy0;
                    if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                    }
                } else if (i == 1) {
                    long j2 = jg1.V;
                    LinkedHashSet linkedHashSet4 = jg1.U;
                    C3700dy0 c3700dy07 = jg1.T;
                    Context context4 = jg1.S;
                    InterfaceC7329sT interfaceC7329sT4 = jg1.R;
                    PG1 pg14 = jg1.Q;
                    LX2.c(obj);
                    interfaceC7329sT2 = interfaceC7329sT4;
                    linkedHashSet = linkedHashSet4;
                    jg12 = jg1;
                    c3700dy02 = c3700dy07;
                    context2 = context4;
                    pg1 = pg14;
                    currentTimeMillis = j2;
                    f82 = null;
                    c3 = 4;
                    i3 = 2;
                    i4 = 3;
                    i5 = 0;
                    if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                    }
                } else if (i == 2) {
                    j = jg1.V;
                    linkedHashSet2 = jg1.U;
                    C3700dy0 c3700dy08 = jg1.T;
                    context3 = jg1.S;
                    interfaceC7329sT3 = jg1.R;
                    pg12 = jg1.Q;
                    LX2.c(obj);
                    jg15 = jg1;
                    c3700dy05 = c3700dy08;
                    jSONObject = (JSONObject) obj;
                    while (linkedHashSet2.size() > 200) {
                    }
                    if (jSONObject != null) {
                    }
                    long currentTimeMillis2 = System.currentTimeMillis();
                    if (C3700dy0.b.get() == 0) {
                    }
                    c3776eG1 = null;
                    if (c3776eG1 != null) {
                    }
                    c2 = 4;
                    jg13 = jg15;
                    c3700dy03 = c3700dy05;
                    jg13.Q = pg12;
                    jg13.R = interfaceC7329sT3;
                    jg13.S = context3;
                    jg13.T = c3700dy03;
                    jg13.U = linkedHashSet2;
                    jg13.V = j;
                    jg13.X = 5;
                    if (AbstractC4040fJ2.d(600L, jg13) == enumC7579tT) {
                    }
                } else if (i == 3) {
                    j = jg1.V;
                    linkedHashSet2 = jg1.U;
                    C3700dy0 c3700dy09 = jg1.T;
                    context3 = jg1.S;
                    interfaceC7329sT3 = jg1.R;
                    pg12 = jg1.Q;
                    LX2.c(obj);
                    jg16 = jg1;
                    c3700dy06 = c3700dy09;
                    interfaceC7329sT2 = interfaceC7329sT3;
                    long j3 = j;
                    linkedHashSet = linkedHashSet2;
                    jg12 = jg16;
                    c3700dy02 = c3700dy06;
                    context2 = context3;
                    pg1 = pg12;
                    currentTimeMillis = j3;
                    f82 = null;
                    c3 = 4;
                    i3 = 2;
                    if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                    }
                } else if (i == 4) {
                    j = jg1.V;
                    linkedHashSet2 = jg1.U;
                    C3700dy0 c3700dy010 = jg1.T;
                    context3 = jg1.S;
                    interfaceC7329sT3 = jg1.R;
                    pg12 = jg1.Q;
                    LX2.c(obj);
                    c2 = 4;
                    jg14 = jg1;
                    c3700dy04 = c3700dy010;
                    JSONObject jSONObject2 = (JSONObject) obj;
                    optBoolean = jSONObject2.optBoolean("success");
                    if (!optBoolean) {
                    }
                    pg12.getClass();
                    context3.getSharedPreferences("maya_reels", 0).edit().putLong("auto_scroll_checked_day", e(pg12)).apply();
                    File file = W5.a;
                    W5.c("REELS auto scroll ensured by itself ok=" + optBoolean + " " + AbstractC1564Pa2.p0(60, jSONObject2.optString("message")));
                    jg13 = jg14;
                    c3700dy03 = c3700dy04;
                    jg13.Q = pg12;
                    jg13.R = interfaceC7329sT3;
                    jg13.S = context3;
                    jg13.T = c3700dy03;
                    jg13.U = linkedHashSet2;
                    jg13.V = j;
                    jg13.X = 5;
                    if (AbstractC4040fJ2.d(600L, jg13) == enumC7579tT) {
                    }
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j4 = jg1.V;
                    LinkedHashSet linkedHashSet5 = jg1.U;
                    C3700dy0 c3700dy011 = jg1.T;
                    Context context5 = jg1.S;
                    InterfaceC7329sT interfaceC7329sT5 = jg1.R;
                    PG1 pg15 = jg1.Q;
                    LX2.c(obj);
                    jg12 = jg1;
                    c3700dy02 = c3700dy011;
                    c2 = 4;
                    pg1 = pg15;
                    interfaceC7329sT2 = interfaceC7329sT5;
                    currentTimeMillis = j4;
                    linkedHashSet = linkedHashSet5;
                    context2 = context5;
                    c3 = c2;
                    f82 = null;
                    i3 = 2;
                    i4 = 3;
                    i5 = 0;
                    if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                        pg1.getClass();
                        if (!f()) {
                            W5.c("REELS ad skipper stopped: Maya is off");
                            synchronized (pg1) {
                                if (c == interfaceC7329sT2.i().P(C1779Rc1.S)) {
                                    c = f82;
                                }
                            }
                            return C0589Fq2.a;
                        }
                        C3707e c3707e = C3707e.a;
                        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                        if (mayaAccessibilityService2 != null && TX2.b(mayaAccessibilityService2.k(), "com.instagram.android")) {
                            long currentTimeMillis3 = System.currentTimeMillis();
                            if (C3700dy0.b.get() == 0 && d(context2)) {
                                jg12.Q = pg1;
                                jg12.R = interfaceC7329sT2;
                                jg12.S = context2;
                                jg12.T = c3700dy02;
                                jg12.U = linkedHashSet;
                                jg12.V = currentTimeMillis3;
                                jg12.X = i3;
                                Object x = c3700dy02.x(linkedHashSet, jg12);
                                if (x == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                interfaceC7329sT3 = interfaceC7329sT2;
                                pg12 = pg1;
                                obj = x;
                                context3 = context2;
                                c3700dy05 = c3700dy02;
                                linkedHashSet2 = linkedHashSet;
                                jg15 = jg12;
                                j = currentTimeMillis3;
                                jSONObject = (JSONObject) obj;
                                while (linkedHashSet2.size() > 200) {
                                    linkedHashSet2.remove(SK.J(linkedHashSet2));
                                }
                                if (jSONObject != null) {
                                    jg15.Q = pg12;
                                    jg15.R = interfaceC7329sT3;
                                    jg15.S = context3;
                                    jg15.T = c3700dy05;
                                    jg15.U = linkedHashSet2;
                                    jg15.V = j;
                                    jg15.X = i4;
                                    Object d2 = AbstractC4040fJ2.d(1000L, jg15);
                                    jg16 = jg15;
                                    c3700dy06 = c3700dy05;
                                    if (d2 == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    interfaceC7329sT2 = interfaceC7329sT3;
                                    long j32 = j;
                                    linkedHashSet = linkedHashSet2;
                                    jg12 = jg16;
                                    c3700dy02 = c3700dy06;
                                    context2 = context3;
                                    pg1 = pg12;
                                    currentTimeMillis = j32;
                                    f82 = null;
                                    c3 = 4;
                                    i3 = 2;
                                    if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                                    }
                                }
                                long currentTimeMillis22 = System.currentTimeMillis();
                                if (C3700dy0.b.get() == 0) {
                                }
                                c3776eG1 = null;
                                if (c3776eG1 != null) {
                                }
                                c2 = 4;
                                jg13 = jg15;
                                c3700dy03 = c3700dy05;
                                jg13.Q = pg12;
                                jg13.R = interfaceC7329sT3;
                                jg13.S = context3;
                                jg13.T = c3700dy03;
                                jg13.U = linkedHashSet2;
                                jg13.V = j;
                                jg13.X = 5;
                                if (AbstractC4040fJ2.d(600L, jg13) == enumC7579tT) {
                                }
                            } else {
                                context3 = context2;
                                linkedHashSet2 = linkedHashSet;
                                interfaceC7329sT3 = interfaceC7329sT2;
                                pg12 = pg1;
                                c3700dy05 = c3700dy02;
                                jg15 = jg12;
                                j = currentTimeMillis3;
                                long currentTimeMillis222 = System.currentTimeMillis();
                                if (C3700dy0.b.get() == 0) {
                                    c3700dy05.getClass();
                                    C3707e c3707e2 = C3707e.a;
                                    MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.U;
                                    MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                                    if (mayaAccessibilityService4 != null) {
                                        c3776eG1 = c3700dy05.r(mayaAccessibilityService4);
                                        if (c3776eG1 != null) {
                                            List list = AbstractC1031Jx0.a;
                                            pg12.getClass();
                                            boolean c4 = c(context3);
                                            boolean z = context3.getSharedPreferences("maya_reels", i5).getLong("auto_scroll_checked_day", -1L) == e(pg12);
                                            int b2 = pg12.b(context3);
                                            long j5 = j;
                                            long j6 = currentTimeMillis222 - context3.getSharedPreferences("maya_reels", 0).getLong("auto_scroll_last_attempt", 0L);
                                            if (c4 && !z) {
                                                if (AbstractC1031Jx0.j(c3776eG1) != 4) {
                                                    c2 = 4;
                                                    j = j5;
                                                    jg13 = jg15;
                                                    c3700dy03 = c3700dy05;
                                                    jg13.Q = pg12;
                                                    jg13.R = interfaceC7329sT3;
                                                    jg13.S = context3;
                                                    jg13.T = c3700dy03;
                                                    jg13.U = linkedHashSet2;
                                                    jg13.V = j;
                                                    jg13.X = 5;
                                                    if (AbstractC4040fJ2.d(600L, jg13) == enumC7579tT) {
                                                        return enumC7579tT;
                                                    }
                                                    interfaceC7329sT2 = interfaceC7329sT3;
                                                    long j7 = j;
                                                    linkedHashSet = linkedHashSet2;
                                                    jg12 = jg13;
                                                    c3700dy02 = c3700dy03;
                                                    context2 = context3;
                                                    pg1 = pg12;
                                                    currentTimeMillis = j7;
                                                    c3 = c2;
                                                    f82 = null;
                                                    i3 = 2;
                                                    i4 = 3;
                                                    i5 = 0;
                                                    if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                                                    }
                                                } else if (!AbstractC1031Jx0.f(c3776eG1) && AbstractC1031Jx0.d(c3776eG1) && b2 < 3 && j6 >= 60000) {
                                                    context3.getSharedPreferences("maya_reels", 0).edit().putInt("auto_scroll_attempts", pg12.b(context3) + 1).putLong("auto_scroll_attempts_day", e(pg12)).putLong("auto_scroll_last_attempt", System.currentTimeMillis()).apply();
                                                    jg15.Q = pg12;
                                                    jg15.R = interfaceC7329sT3;
                                                    jg15.S = context3;
                                                    jg15.T = c3700dy05;
                                                    jg15.U = linkedHashSet2;
                                                    j = j5;
                                                    jg15.V = j;
                                                    c2 = 4;
                                                    jg15.X = 4;
                                                    Object b3 = c3700dy05.b(true, jg15);
                                                    if (b3 == enumC7579tT) {
                                                        return enumC7579tT;
                                                    }
                                                    obj = b3;
                                                    jg14 = jg15;
                                                    c3700dy04 = c3700dy05;
                                                    JSONObject jSONObject22 = (JSONObject) obj;
                                                    optBoolean = jSONObject22.optBoolean("success");
                                                    if (!optBoolean || TX2.b(jSONObject22.optString("_reason"), "not_found")) {
                                                        pg12.getClass();
                                                        context3.getSharedPreferences("maya_reels", 0).edit().putLong("auto_scroll_checked_day", e(pg12)).apply();
                                                    }
                                                    File file2 = W5.a;
                                                    W5.c("REELS auto scroll ensured by itself ok=" + optBoolean + " " + AbstractC1564Pa2.p0(60, jSONObject22.optString("message")));
                                                    jg13 = jg14;
                                                    c3700dy03 = c3700dy04;
                                                    jg13.Q = pg12;
                                                    jg13.R = interfaceC7329sT3;
                                                    jg13.S = context3;
                                                    jg13.T = c3700dy03;
                                                    jg13.U = linkedHashSet2;
                                                    jg13.V = j;
                                                    jg13.X = 5;
                                                    if (AbstractC4040fJ2.d(600L, jg13) == enumC7579tT) {
                                                    }
                                                }
                                            }
                                            j = j5;
                                        }
                                        c2 = 4;
                                        jg13 = jg15;
                                        c3700dy03 = c3700dy05;
                                        jg13.Q = pg12;
                                        jg13.R = interfaceC7329sT3;
                                        jg13.S = context3;
                                        jg13.T = c3700dy03;
                                        jg13.U = linkedHashSet2;
                                        jg13.V = j;
                                        jg13.X = 5;
                                        if (AbstractC4040fJ2.d(600L, jg13) == enumC7579tT) {
                                        }
                                    }
                                }
                                c3776eG1 = null;
                                if (c3776eG1 != null) {
                                }
                                c2 = 4;
                                jg13 = jg15;
                                c3700dy03 = c3700dy05;
                                jg13.Q = pg12;
                                jg13.R = interfaceC7329sT3;
                                jg13.S = context3;
                                jg13.T = c3700dy03;
                                jg13.U = linkedHashSet2;
                                jg13.V = j;
                                jg13.X = 5;
                                if (AbstractC4040fJ2.d(600L, jg13) == enumC7579tT) {
                                }
                            }
                        } else {
                            if (System.currentTimeMillis() - currentTimeMillis > 60000) {
                                W5.c("REELS ad skipper stopped: Instagram away 1 min");
                                synchronized (pg1) {
                                    c = null;
                                }
                                return C0589Fq2.a;
                            }
                            jg12.Q = pg1;
                            jg12.R = interfaceC7329sT2;
                            jg12.S = context2;
                            jg12.T = c3700dy02;
                            jg12.U = linkedHashSet;
                            jg12.V = currentTimeMillis;
                            jg12.X = 1;
                            if (AbstractC4040fJ2.d(2000L, jg12) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            f82 = null;
                            c3 = 4;
                            i3 = 2;
                            i4 = 3;
                            i5 = 0;
                            if (AbstractC5815mP0.d(interfaceC7329sT2)) {
                                return C0589Fq2.a;
                            }
                        }
                    }
                }
            }
        }
        jg1 = new DS(cs);
        Object obj2 = jg1.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = jg1.X;
        F82 f822 = null;
        char c32 = 4;
        int i32 = 2;
        int i42 = 3;
        int i52 = 0;
        if (i != 0) {
        }
    }

    public static boolean c(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("maya_reels", 0);
        if (sharedPreferences.getBoolean("auto_scroll_default_off_v1", false)) {
            return sharedPreferences.getBoolean("auto_scroll", false);
        }
        sharedPreferences.edit().remove("auto_scroll").remove("auto_scroll_checked_day").putBoolean("auto_scroll_default_off_v1", true).apply();
        return false;
    }

    public static boolean d(Context context) {
        return context.getSharedPreferences("maya_reels", 0).getBoolean("skip_ads", true);
    }

    public static long e(PG1 pg1) {
        long currentTimeMillis = System.currentTimeMillis();
        pg1.getClass();
        return (currentTimeMillis + TimeZone.getDefault().getOffset(currentTimeMillis)) / 86400000;
    }

    public static boolean f() {
        List list = AbstractC1031Jx0.a;
        return AbstractC1031Jx0.m((EnumC5732m41) MayaForegroundService.G5.N.getValue());
    }

    public final int b(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("maya_reels", 0);
        if (sharedPreferences.getLong("auto_scroll_attempts_day", -1L) == e(this)) {
            return sharedPreferences.getInt("auto_scroll_attempts", 0);
        }
        return 0;
    }

    public final void g(Context context, boolean z) {
        context.getSharedPreferences("maya_reels", 0).edit().putBoolean("skip_ads", z).apply();
        if (z) {
            h(context);
        } else {
            if (c(context)) {
                return;
            }
            i("turned off");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000b, code lost:
    
        if (r0.c() == true) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(Context context) {
        boolean z;
        F82 f82 = c;
        if (f82 != null) {
            z = true;
        }
        z = false;
        if (z) {
            return;
        }
        if (f()) {
            Context applicationContext = context.getApplicationContext();
            c = KX2.d(b, null, 0, new MG1(applicationContext, new C3700dy0(applicationContext), null), 3);
            W5.c("REELS ad skipper started");
        }
    }

    public final synchronized void i(String str) {
        F82 f82 = c;
        if (f82 == null) {
            return;
        }
        c = null;
        f82.g(null);
        File file = W5.a;
        W5.c("REELS ad skipper stopped: ".concat(str));
    }

    public final synchronized void j(Context context) {
        F82 f82 = d;
        if (f82 == null || !f82.c()) {
            d = KX2.d(b, null, 0, new OG1(context.getApplicationContext(), null), 3);
        }
    }
}
