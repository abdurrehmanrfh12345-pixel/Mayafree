package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.SystemClock;
import com.getmaya.android.termux.TermuxPermissionActivity;
import java.io.File;

/* renamed from: Uh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2112Uh2 {
    public static final C2112Uh2 a = new Object();
    public static final C4625he1 b = SN2.a();
    public static volatile NL c;
    public static volatile int d;

    public static Activity a(Context context) {
        for (int i = 0; i < 12; i++) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static boolean d(Context context, Intent intent) {
        Object rk1;
        try {
            context.startActivity(intent.addFlags(268435456));
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return !(rk1 instanceof RK1);
    }

    public static boolean e(Context context) {
        Object rk1;
        Activity a2 = a(context);
        if (a2 == null) {
            return false;
        }
        try {
            rk1 = Boolean.valueOf(a2.shouldShowRequestPermissionRationale("com.termux.permission.RUN_COMMAND"));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static boolean g(Context context) {
        Object rk1;
        try {
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Termux setup", "mkdir -p ~/.termux && echo 'allow-external-apps = true' >> ~/.termux/termux.properties && termux-reload-settings"));
            rk1 = C0589Fq2.a;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        boolean z = !(rk1 instanceof RK1);
        C4395gj2 c4395gj2 = C4395gj2.a;
        boolean k = C4395gj2.k(context);
        File file = W5.a;
        W5.c("TERMUX external-apps line staged copied=" + z + " opened=" + k);
        return z && k;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0180, code lost:
    
        if (r1.e > 0) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0143 A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:13:0x003e, B:15:0x0138, B:17:0x0143, B:18:0x014d, B:21:0x0182, B:24:0x0192, B:26:0x019a, B:27:0x019f, B:35:0x018b, B:36:0x0190, B:39:0x015b, B:42:0x0166, B:45:0x016e, B:48:0x0179, B:51:0x017e), top: B:12:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x019a A[Catch: all -> 0x0045, TryCatch #1 {all -> 0x0045, blocks: (B:13:0x003e, B:15:0x0138, B:17:0x0143, B:18:0x014d, B:21:0x0182, B:24:0x0192, B:26:0x019a, B:27:0x019f, B:35:0x018b, B:36:0x0190, B:39:0x015b, B:42:0x0166, B:45:0x016e, B:48:0x0179, B:51:0x017e), top: B:12:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x009f A[Catch: all -> 0x00af, TRY_ENTER, TryCatch #3 {all -> 0x00af, blocks: (B:63:0x0094, B:66:0x009f, B:68:0x00a5, B:70:0x00b6, B:73:0x00e8, B:75:0x00ed, B:77:0x00f7, B:78:0x00fd, B:80:0x0117, B:86:0x00e2, B:94:0x0080, B:72:0x00c2), top: B:93:0x0080, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6 A[Catch: all -> 0x00af, TRY_LEAVE, TryCatch #3 {all -> 0x00af, blocks: (B:63:0x0094, B:66:0x009f, B:68:0x00a5, B:70:0x00b6, B:73:0x00e8, B:75:0x00ed, B:77:0x00f7, B:78:0x00fd, B:80:0x0117, B:86:0x00e2, B:94:0x0080, B:72:0x00c2), top: B:93:0x0080, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x006b  */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, di2] */
    /* JADX WARN: Type inference failed for: r5v10, types: [ee1] */
    /* JADX WARN: Type inference failed for: r5v8, types: [ee1] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [ee1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, CS cs) {
        C1384Nh2 c1384Nh2;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        Context context2;
        C4625he1 c4625he1;
        ?? r8;
        ?? q;
        Object rk1;
        C2887ai2 c2887ai2;
        Context context3;
        long j;
        String d0;
        String d02;
        int checkSelfPermission;
        try {
            if (cs instanceof C1384Nh2) {
                c1384Nh2 = (C1384Nh2) cs;
                int i2 = c1384Nh2.W;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c1384Nh2.W = i2 - Integer.MIN_VALUE;
                    obj = c1384Nh2.U;
                    enumC7579tT = EnumC7579tT.N;
                    i = c1384Nh2.W;
                    C3138bi2 c3138bi2 = C3138bi2.c;
                    C3138bi2 c3138bi22 = C3138bi2.e;
                    if (i != 0) {
                        LX2.c(obj);
                        C4625he1 c4625he12 = b;
                        context2 = context;
                        c1384Nh2.Q = context2;
                        c1384Nh2.R = c4625he12;
                        c1384Nh2.W = 1;
                        if (c4625he12.d(c1384Nh2, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        c4625he1 = c4625he12;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                j = c1384Nh2.T;
                                C2887ai2 c2887ai22 = c1384Nh2.S;
                                r8 = c1384Nh2.R;
                                context3 = c1384Nh2.Q;
                                try {
                                    LX2.c(obj);
                                    c2887ai2 = c2887ai22;
                                    r8 = r8;
                                    C2320Wh2 c2320Wh2 = (C2320Wh2) obj;
                                    c = null;
                                    long elapsedRealtime = SystemClock.elapsedRealtime() - j;
                                    C2320Wh2 a2 = c2320Wh2 == null ? C2320Wh2.a(c2320Wh2, d, 15) : null;
                                    checkSelfPermission = context3.checkSelfPermission("com.termux.permission.RUN_COMMAND");
                                    int i3 = 0;
                                    if (checkSelfPermission != 0) {
                                        if (a2 != null) {
                                            C2320Wh2 a3 = C2320Wh2.a(a2, 0, 30);
                                            if (!a3.a) {
                                                C3138bi2 c3138bi23 = C3138bi2.d;
                                                if (!a3.d) {
                                                    long j2 = a3.b;
                                                    c3138bi2 = C3138bi2.b;
                                                    if (j2 >= 900) {
                                                        if (!a3.c) {
                                                        }
                                                    }
                                                }
                                                c3138bi2 = c3138bi23;
                                            }
                                        }
                                        if (!c3138bi2.equals(c3138bi22)) {
                                            i3 = a2 != null ? d + 1 : d;
                                        }
                                        d = i3;
                                        File file = W5.a;
                                        W5.c(UG.d0("asked", c3138bi2, a2 != null ? a2.b : elapsedRealtime, c2887ai2, a2));
                                        c4625he1 = r8;
                                        c4625he1.f(null);
                                        return c3138bi2;
                                    }
                                    c3138bi2 = c3138bi22;
                                    if (!c3138bi2.equals(c3138bi22)) {
                                    }
                                    d = i3;
                                    File file2 = W5.a;
                                    W5.c(UG.d0("asked", c3138bi2, a2 != null ? a2.b : elapsedRealtime, c2887ai2, a2));
                                    c4625he1 = r8;
                                    c4625he1.f(null);
                                    return c3138bi2;
                                } catch (Throwable th) {
                                    th = th;
                                    ((C4625he1) r8).f(null);
                                    throw th;
                                }
                            }
                            ?? r5 = c1384Nh2.R;
                            Context context4 = c1384Nh2.Q;
                            try {
                                LX2.c(obj);
                                c4625he1 = r5;
                                context2 = context4;
                                C2887ai2 c2887ai23 = (C2887ai2) obj;
                                q = UG.q(c2887ai23);
                                if (q != 0) {
                                    if (!q.equals(c3138bi22)) {
                                        File file3 = W5.a;
                                        d02 = UG.d0("asked", q, 0L, c2887ai23, null);
                                        W5.c(d02);
                                    }
                                    c3138bi2 = q;
                                } else {
                                    NL a4 = AbstractC6717q03.a();
                                    c = a4;
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime();
                                    try {
                                        context2.startActivity(new Intent(context2, (Class<?>) TermuxPermissionActivity.class).addFlags(268435456).addFlags(65536).addFlags(8388608));
                                        rk1 = C0589Fq2.a;
                                    } catch (Throwable th2) {
                                        rk1 = new RK1(th2);
                                    }
                                    if (rk1 instanceof RK1) {
                                        c = null;
                                        File file4 = W5.a;
                                        Throwable a5 = SK1.a(rk1);
                                        W5.c("TERMUX permission dialog could not start: " + (a5 != null ? a5.getMessage() : null));
                                        d0 = UG.d0("asked", c3138bi2, 0L, c2887ai23, null);
                                        W5.c(d0);
                                    } else {
                                        C1488Oh2 c1488Oh2 = new C1488Oh2(a4, null);
                                        c1384Nh2.Q = context2;
                                        c1384Nh2.R = c4625he1;
                                        c1384Nh2.S = c2887ai23;
                                        c1384Nh2.T = elapsedRealtime2;
                                        c1384Nh2.W = 3;
                                        obj = AbstractC6067nP2.e(45000L, c1488Oh2, c1384Nh2);
                                        if (obj == enumC7579tT) {
                                            return enumC7579tT;
                                        }
                                        c2887ai2 = c2887ai23;
                                        context3 = context2;
                                        j = elapsedRealtime2;
                                        r8 = c4625he1;
                                        C2320Wh2 c2320Wh22 = (C2320Wh2) obj;
                                        c = null;
                                        long elapsedRealtime3 = SystemClock.elapsedRealtime() - j;
                                        if (c2320Wh22 == null) {
                                        }
                                        checkSelfPermission = context3.checkSelfPermission("com.termux.permission.RUN_COMMAND");
                                        int i32 = 0;
                                        if (checkSelfPermission != 0) {
                                        }
                                        c3138bi2 = c3138bi22;
                                        if (!c3138bi2.equals(c3138bi22)) {
                                        }
                                        d = i32;
                                        File file22 = W5.a;
                                        W5.c(UG.d0("asked", c3138bi2, a2 != null ? a2.b : elapsedRealtime3, c2887ai2, a2));
                                        c4625he1 = r8;
                                    }
                                }
                                c4625he1.f(null);
                                return c3138bi2;
                            } catch (Throwable th3) {
                                th = th3;
                                r8 = r5;
                                ((C4625he1) r8).f(null);
                                throw th;
                            }
                        }
                        ?? r52 = c1384Nh2.R;
                        Context context5 = c1384Nh2.Q;
                        LX2.c(obj);
                        c4625he1 = r52;
                        context2 = context5;
                    }
                    LV lv = AbstractC7349sY.b;
                    C1592Ph2 c1592Ph2 = new C1592Ph2(context2, null);
                    c1384Nh2.Q = context2;
                    c1384Nh2.R = c4625he1;
                    c1384Nh2.W = 2;
                    obj = KX2.h(lv, c1592Ph2, c1384Nh2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    C2887ai2 c2887ai232 = (C2887ai2) obj;
                    q = UG.q(c2887ai232);
                    if (q != 0) {
                    }
                    c4625he1.f(null);
                    return c3138bi2;
                }
            }
            LV lv2 = AbstractC7349sY.b;
            C1592Ph2 c1592Ph22 = new C1592Ph2(context2, null);
            c1384Nh2.Q = context2;
            c1384Nh2.R = c4625he1;
            c1384Nh2.W = 2;
            obj = KX2.h(lv2, c1592Ph22, c1384Nh2);
            if (obj == enumC7579tT) {
            }
            C2887ai2 c2887ai2322 = (C2887ai2) obj;
            q = UG.q(c2887ai2322);
            if (q != 0) {
            }
            c4625he1.f(null);
            return c3138bi2;
        } catch (Throwable th4) {
            th = th4;
            r8 = c4625he1;
            ((C4625he1) r8).f(null);
            throw th;
        }
        c1384Nh2 = new C1384Nh2(this, cs);
        obj = c1384Nh2.U;
        enumC7579tT = EnumC7579tT.N;
        i = c1384Nh2.W;
        C3138bi2 c3138bi24 = C3138bi2.c;
        C3138bi2 c3138bi222 = C3138bi2.e;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, CS cs) {
        C1696Qh2 c1696Qh2;
        int i;
        long j;
        AbstractC2220Vi2 abstractC2220Vi2;
        AbstractC2632Zh2 abstractC2632Zh2;
        if (cs instanceof C1696Qh2) {
            c1696Qh2 = (C1696Qh2) cs;
            int i2 = c1696Qh2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1696Qh2.T = i2 - Integer.MIN_VALUE;
                Object obj = c1696Qh2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1696Qh2.T;
                if (i != 0) {
                    LX2.c(obj);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    LV lv = AbstractC7349sY.b;
                    C1800Rh2 c1800Rh2 = new C1800Rh2(context, null);
                    c1696Qh2.Q = elapsedRealtime;
                    c1696Qh2.T = 1;
                    obj = KX2.h(lv, c1800Rh2, c1696Qh2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    j = elapsedRealtime;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j = c1696Qh2.Q;
                    LX2.c(obj);
                }
                abstractC2220Vi2 = (AbstractC2220Vi2) obj;
                if (!(abstractC2220Vi2 instanceof C1596Pi2)) {
                    C1596Pi2 c1596Pi2 = (C1596Pi2) abstractC2220Vi2;
                    if (c1596Pi2.a()) {
                        abstractC2632Zh2 = C2424Xh2.g;
                    } else {
                        C6534pH1 c6534pH1 = AbstractC0141Bi2.a;
                        String str = (String) SK.T(AbstractC1564Pa2.S(AbstractC1564Pa2.s0(AbstractC0141Bi2.d(c1596Pi2.b)).toString()));
                        if (str == null) {
                            str = "";
                        }
                        abstractC2632Zh2 = new C2528Yh2("exit code " + c1596Pi2.c + ". " + str);
                    }
                } else if (abstractC2220Vi2 instanceof C1077Ki2) {
                    abstractC2632Zh2 = C2424Xh2.b;
                } else if (abstractC2220Vi2 instanceof C1492Oi2) {
                    abstractC2632Zh2 = C2424Xh2.f;
                } else if (abstractC2220Vi2 instanceof C1284Mi2) {
                    abstractC2632Zh2 = C2424Xh2.d;
                } else if (abstractC2220Vi2 instanceof C1388Ni2) {
                    abstractC2632Zh2 = C2424Xh2.e;
                } else if (abstractC2220Vi2 instanceof C1700Qi2) {
                    C1700Qi2 c1700Qi2 = (C1700Qi2) abstractC2220Vi2;
                    String str2 = c1700Qi2.b;
                    if (AbstractC2396Xa2.p(str2)) {
                        str2 = "error " + c1700Qi2.a;
                    }
                    abstractC2632Zh2 = new C2528Yh2(str2);
                } else if (abstractC2220Vi2 instanceof C1804Ri2) {
                    abstractC2632Zh2 = new C2528Yh2(((C1804Ri2) abstractC2220Vi2).a);
                } else {
                    if (!(abstractC2220Vi2 instanceof C2012Ti2 ? true : abstractC2220Vi2 instanceof C1908Si2 ? true : abstractC2220Vi2 instanceof C2116Ui2 ? true : abstractC2220Vi2 instanceof C1181Li2)) {
                        throw new RuntimeException();
                    }
                    abstractC2632Zh2 = C2424Xh2.c;
                }
                File file = W5.a;
                long elapsedRealtime2 = SystemClock.elapsedRealtime() - j;
                StringBuilder sb = new StringBuilder("TERMUX check -> ");
                sb.append(abstractC2632Zh2.a);
                sb.append(" in ");
                sb.append(elapsedRealtime2);
                AbstractC8195vw.y(sb, "ms");
                return abstractC2632Zh2;
            }
        }
        c1696Qh2 = new C1696Qh2(this, cs);
        Object obj2 = c1696Qh2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1696Qh2.T;
        if (i != 0) {
        }
        abstractC2220Vi2 = (AbstractC2220Vi2) obj2;
        if (!(abstractC2220Vi2 instanceof C1596Pi2)) {
        }
        File file2 = W5.a;
        long elapsedRealtime22 = SystemClock.elapsedRealtime() - j;
        StringBuilder sb2 = new StringBuilder("TERMUX check -> ");
        sb2.append(abstractC2632Zh2.a);
        sb2.append(" in ");
        sb2.append(elapsedRealtime22);
        AbstractC8195vw.y(sb2, "ms");
        return abstractC2632Zh2;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(Context context, CS cs) {
        C1904Sh2 c1904Sh2;
        Object obj;
        int i;
        C2112Uh2 c2112Uh2;
        if (cs instanceof C1904Sh2) {
            c1904Sh2 = (C1904Sh2) cs;
            int i2 = c1904Sh2.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c1904Sh2.U = i2 - Integer.MIN_VALUE;
                obj = c1904Sh2.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c1904Sh2.U;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C2008Th2 c2008Th2 = new C2008Th2(context, null);
                    c1904Sh2.Q = this;
                    c1904Sh2.R = context;
                    c1904Sh2.U = 1;
                    obj = KX2.h(lv, c2008Th2, c1904Sh2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c2112Uh2 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    context = c1904Sh2.R;
                    c2112Uh2 = c1904Sh2.Q;
                    LX2.c(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    return C3138bi2.e;
                }
                c1904Sh2.Q = null;
                c1904Sh2.R = null;
                c1904Sh2.U = 2;
                obj = c2112Uh2.b(context, c1904Sh2);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c1904Sh2 = new C1904Sh2(this, cs);
        obj = c1904Sh2.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1904Sh2.U;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }
}
