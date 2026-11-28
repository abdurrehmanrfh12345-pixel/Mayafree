package defpackage;

import android.content.Context;
import android.content.Intent;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* renamed from: og, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6382og {
    public static final C6382og a = new Object();
    public static final Map b = Collections.singletonMap("com.google.android.apps.bard", Collections.singleton("com.google.android.googlequicksearchbox"));

    public static String d(Context context, Intent intent) {
        Object rk1;
        C3707e c3707e = C3707e.a;
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
        if (mayaAccessibilityService2 != null) {
            try {
                mayaAccessibilityService2.startActivity(intent);
                rk1 = C0589Fq2.a;
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            if (!(rk1 instanceof RK1)) {
                return "a11y";
            }
        }
        context.startActivity(intent);
        return "service";
    }

    public static void e(String str, String str2, String str3, String str4, long j) {
        File file = W5.a;
        String g = AbstractC2396Xa2.p(str2) ^ true ? AbstractC1815Rl1.g("q=\"", AbstractC1564Pa2.p0(30, str2), "\" ") : "";
        long currentTimeMillis = System.currentTimeMillis() - j;
        StringBuilder o = AbstractC8195vw.o("APPS open ", g, "-> ", str, " via=");
        AbstractC3637di0.o(o, str3, " ", str4, " ms=");
        o.append(currentTimeMillis);
        W5.c(o.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, long j, CS cs) {
        C5882mg c5882mg;
        int i;
        C6382og c6382og;
        String str2;
        long currentTimeMillis;
        if (cs instanceof C5882mg) {
            c5882mg = (C5882mg) cs;
            int i2 = c5882mg.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c5882mg.V = i2 - Integer.MIN_VALUE;
                Object obj = c5882mg.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c5882mg.V;
                if (i != 0) {
                    LX2.c(obj);
                    c6382og = this;
                    str2 = str;
                    currentTimeMillis = System.currentTimeMillis() + j;
                } else {
                    if (i == 1) {
                        LX2.c(obj);
                        return Boolean.TRUE;
                    }
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    currentTimeMillis = c5882mg.S;
                    str2 = c5882mg.R;
                    c6382og = c5882mg.Q;
                    LX2.c(obj);
                }
                while (System.currentTimeMillis() < currentTimeMillis) {
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                    String k = mayaAccessibilityService2 != null ? mayaAccessibilityService2.k() : null;
                    c6382og.getClass();
                    if (k != null) {
                        if (!k.equals(str2)) {
                            Set set = (Set) b.get(str2);
                            if (set == null) {
                                set = M30.N;
                            }
                            if (set.contains(k)) {
                            }
                        }
                        c5882mg.Q = null;
                        c5882mg.R = null;
                        c5882mg.V = 1;
                        if (AbstractC4040fJ2.d(350L, c5882mg) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        return Boolean.TRUE;
                    }
                    c5882mg.Q = c6382og;
                    c5882mg.R = str2;
                    c5882mg.S = currentTimeMillis;
                    c5882mg.V = 2;
                    if (AbstractC4040fJ2.d(150L, c5882mg) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return Boolean.FALSE;
            }
        }
        c5882mg = new C5882mg(this, cs);
        Object obj2 = c5882mg.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c5882mg.V;
        if (i != 0) {
        }
        while (System.currentTimeMillis() < currentTimeMillis) {
        }
        return Boolean.FALSE;
    }

    public final Object b(Context context, String str, String str2, DS ds) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return C4881ig.a;
        }
        launchIntentForPackage.addFlags(270532608);
        return c(context, str, launchIntentForPackage, str2, ds);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0133 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, String str, Intent intent, String str2, CS cs) {
        C6132ng c6132ng;
        Object obj;
        int i;
        String str3;
        long j;
        Context context2;
        String str4;
        String str5;
        C6382og c6382og;
        C6382og c6382og2;
        Intent intent2;
        long j2;
        Context context3;
        String concat;
        long j3;
        C6382og c6382og3;
        String str6;
        String str7;
        Object rk1;
        Intent intent3 = intent;
        if (cs instanceof C6132ng) {
            c6132ng = (C6132ng) cs;
            int i2 = c6132ng.Z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c6132ng.Z = i2 - Integer.MIN_VALUE;
                obj = c6132ng.X;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c6132ng.Z;
                if (i != 0) {
                    LX2.c(obj);
                    long currentTimeMillis = System.currentTimeMillis();
                    String d = d(context, intent3);
                    C3707e c3707e = C3707e.a;
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                    if (MayaAccessibilityService.U == null) {
                        e(str, str2, d, "unverified", currentTimeMillis);
                        return new C5382kg(d);
                    }
                    c6132ng.Q = this;
                    c6132ng.R = context;
                    c6132ng.S = str;
                    c6132ng.T = intent3;
                    c6132ng.U = str2;
                    c6132ng.V = d;
                    c6132ng.W = currentTimeMillis;
                    c6132ng.Z = 1;
                    Object a2 = a(str, 3500L, c6132ng);
                    if (a2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    str3 = str2;
                    obj = a2;
                    j = currentTimeMillis;
                    context2 = context;
                    str4 = d;
                    str5 = str;
                    c6382og = this;
                } else if (i == 1) {
                    long j4 = c6132ng.W;
                    str4 = c6132ng.V;
                    String str8 = c6132ng.U;
                    Intent intent4 = (Intent) c6132ng.T;
                    String str9 = c6132ng.S;
                    context2 = c6132ng.R;
                    C6382og c6382og4 = c6132ng.Q;
                    LX2.c(obj);
                    j = j4;
                    str3 = str8;
                    intent3 = intent4;
                    c6382og = c6382og4;
                    str5 = str9;
                } else {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        long j5 = c6132ng.W;
                        concat = c6132ng.U;
                        String str10 = (String) c6132ng.T;
                        String str11 = c6132ng.S;
                        context3 = c6132ng.R;
                        c6382og3 = c6132ng.Q;
                        LX2.c(obj);
                        j3 = j5;
                        str7 = str10;
                        str6 = str11;
                        String str12 = concat;
                        if (!((Boolean) obj).booleanValue()) {
                            c6382og3.getClass();
                            e(str6, str7, str12, "arrived", j3);
                            return new C4631hg(str12);
                        }
                        try {
                            rk1 = AbstractC0470En.c(context3);
                        } catch (Throwable th) {
                            rk1 = new RK1(th);
                        }
                        Object obj2 = EnumC0366Dn.Q;
                        if (rk1 instanceof RK1) {
                            rk1 = obj2;
                        }
                        EnumC0366Dn enumC0366Dn = (EnumC0366Dn) rk1;
                        String str13 = "NOT_ARRIVED" + (enumC0366Dn == EnumC0366Dn.N ? "" : " bg_start=".concat(enumC0366Dn.name().toLowerCase(Locale.ROOT)));
                        c6382og3.getClass();
                        e(str6, str7, str12, str13, j3);
                        return new C5131jg(enumC0366Dn);
                    }
                    j2 = c6132ng.W;
                    String str14 = c6132ng.U;
                    intent2 = (Intent) c6132ng.T;
                    String str15 = c6132ng.S;
                    Context context4 = c6132ng.R;
                    c6382og2 = c6132ng.Q;
                    LX2.c(obj);
                    str3 = str14;
                    str5 = str15;
                    context3 = context4;
                    c6382og2.getClass();
                    concat = d(context3, intent2).concat("+retry");
                    c6132ng.Q = c6382og2;
                    c6132ng.R = context3;
                    c6132ng.S = str5;
                    c6132ng.T = str3;
                    c6132ng.U = concat;
                    c6132ng.W = j2;
                    c6132ng.Z = 3;
                    obj = c6382og2.a(str5, 4000L, c6132ng);
                    if (obj != enumC7579tT) {
                        return enumC7579tT;
                    }
                    j3 = j2;
                    c6382og3 = c6382og2;
                    str6 = str5;
                    str7 = str3;
                    String str122 = concat;
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
                if (!((Boolean) obj).booleanValue()) {
                    c6382og.getClass();
                    e(str5, str3, str4, "arrived", j);
                    return new C4631hg(str4);
                }
                C3707e c3707e2 = C3707e.a;
                MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.U;
                if (mayaAccessibilityService3 != null) {
                    mayaAccessibilityService3.performGlobalAction(2);
                }
                c6132ng.Q = c6382og;
                c6132ng.R = context2;
                c6132ng.S = str5;
                c6132ng.T = intent3;
                c6132ng.U = str3;
                c6132ng.V = null;
                long j6 = j;
                c6132ng.W = j6;
                c6132ng.Z = 2;
                if (AbstractC4040fJ2.d(500L, c6132ng) == enumC7579tT) {
                    return enumC7579tT;
                }
                c6382og2 = c6382og;
                intent2 = intent3;
                j2 = j6;
                context3 = context2;
                c6382og2.getClass();
                concat = d(context3, intent2).concat("+retry");
                c6132ng.Q = c6382og2;
                c6132ng.R = context3;
                c6132ng.S = str5;
                c6132ng.T = str3;
                c6132ng.U = concat;
                c6132ng.W = j2;
                c6132ng.Z = 3;
                obj = c6382og2.a(str5, 4000L, c6132ng);
                if (obj != enumC7579tT) {
                }
            }
        }
        c6132ng = new C6132ng(this, cs);
        obj = c6132ng.X;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6132ng.Z;
        if (i != 0) {
        }
        if (!((Boolean) obj).booleanValue()) {
        }
    }
}
