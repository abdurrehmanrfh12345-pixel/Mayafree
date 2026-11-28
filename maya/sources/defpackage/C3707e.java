package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import com.getmaya.android.MayaApplication;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3707e {
    public static final C3707e a = new Object();
    public static final List b = TK.m(new C1727Qp1("com.coloros.safecenter", "com.coloros.safecenter.permission.startup.StartupAppListActivity"), new C1727Qp1("com.coloros.safecenter", "com.coloros.safecenter.startupapp.StartupAppListActivity"), new C1727Qp1("com.oplus.battery", "com.oplus.powermanager.fuelgaue.PowerUsageModelActivity"), new C1727Qp1("com.oppo.safe", "com.oppo.safe.permission.startup.StartupAppListActivity"), new C1727Qp1("com.miui.securitycenter", "com.miui.permcenter.autostart.AutoStartManagementActivity"), new C1727Qp1("com.vivo.permissionmanager", "com.vivo.permissionmanager.activity.BgStartUpManagerActivity"), new C1727Qp1("com.iqoo.secure", "com.iqoo.secure.ui.phoneoptimize.AddWhiteListActivity"), new C1727Qp1("com.huawei.systemmanager", "com.huawei.systemmanager.startupmgr.ui.StartupNormalAppListActivity"), new C1727Qp1("com.letv.android.letvsafe", "com.letv.android.letvsafe.AutobootManageActivity"), new C1727Qp1("com.asus.mobilemanager", "com.asus.mobilemanager.autostart.AutoStartActivity"), new C1727Qp1("com.samsung.android.lool", "com.samsung.android.sm.battery.ui.BatteryActivity"), new C1727Qp1("com.transsion.phonemaster", "com.cyin.himgr.autostart.AutoStartActivity"), new C1727Qp1("com.transsion.phonemaster", "com.cyin.himgr.applicationmanager.view.activity.ApplicationManagerActivity"));

    public static ComponentName c(Context context) {
        return new ComponentName(context.getApplicationContext(), (Class<?>) MayaAccessibilityService.class);
    }

    public static boolean d(Context context) {
        List<C1727Qp1> list = b;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (C1727Qp1 c1727Qp1 : list) {
            if (new Intent().setComponent(new ComponentName((String) c1727Qp1.N, (String) c1727Qp1.O)).resolveActivity(context.getPackageManager()) != null) {
                return true;
            }
        }
        return false;
    }

    public static String e(Context context) {
        int ordinal = l(context).ordinal();
        if (ordinal == 0) {
            return "Accessibility service chalu hai.";
        }
        if (ordinal == 1) {
            return "Accessibility service abhi wapas connect ho rahi hai — do second ruk ke phir bolo.";
        }
        if (ordinal != 2) {
            if (ordinal == 3) {
                return "Accessibility service OFF hai — Maya app ke menu me 'Accessibility' page se ya Settings > Accessibility me 'Maya' ON kar do, phir bolo. (Paytm jaise app ke liye band ki thi to kaam hone ke baad wapas ON karna.)";
            }
            throw new RuntimeException();
        }
        if (context == null) {
            Context context2 = MayaApplication.N;
            context = MayaApplication.N;
        }
        if (context != null) {
            UG.f0(context);
        }
        int ordinal2 = (context != null ? UG.w(context) : EnumC3958f.S).ordinal();
        if (ordinal2 == 0) {
            return "Accessibility ON hi hai, par notification panel ke 'Active apps' me Maya ko Stop dabaya gaya tha — usse Android Maya ki accessibility bhi band kar deta hai. Maya app ke menu me 'Accessibility' page kholo, wahan se Maya ki accessibility ek baar OFF karke wapas ON kar do — phir chalega. Aage se mujhe band karna ho to mic button ya notification ka 'Band karo' use karna, Stop nahi.";
        }
        if (ordinal2 == 1) {
            return "Accessibility ON hi hai, par Maya ko Force stop ya Recent apps se band kiya gaya tha, isliye Android ne uski service rok di. Maya app ke menu me 'Accessibility' page kholo, wahan se Maya ki accessibility ek baar OFF karke wapas ON kar do — phir chalega.";
        }
        if (ordinal2 == 2) {
            return "Accessibility ON hi hai, par Maya ka app beech me band pad gaya tha, isliye service ruk gayi. Maya app ke menu me 'Accessibility' page kholo, wahan se Maya ki accessibility ek baar OFF karke wapas ON kar do — phir chalega.";
        }
        if (ordinal2 == 3) {
            return "Accessibility ON hi hai, par phone ne background me Maya ko band kar diya (battery saver / cleaner). Maya app ke menu me 'Accessibility' page kholo, wahan se Maya ki accessibility ek baar OFF karke wapas ON kar do — phir chalega. Baar baar ho raha hai to Maya ko battery optimisation se hata do aur Autostart ON kar do.";
        }
        if (ordinal2 == 4 || ordinal2 == 5) {
            return "Accessibility ON hi hai, par Android abhi Maya ki service nahi chala raha. Maya app ke menu me 'Accessibility' page kholo, wahan se Maya ki accessibility ek baar OFF karke wapas ON kar do — phir chalega.";
        }
        throw new RuntimeException();
    }

    public static String f() {
        Context context = MayaApplication.N;
        return e(MayaApplication.N);
    }

    public static boolean g(Context context) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        try {
            Object systemService = context.getSystemService("accessibility");
            AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
            ComponentName c = c(context);
            if (accessibilityManager != null && (enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(-1)) != null && !enabledAccessibilityServiceList.isEmpty()) {
                for (AccessibilityServiceInfo accessibilityServiceInfo : enabledAccessibilityServiceList) {
                    if (AbstractC2396Xa2.o(accessibilityServiceInfo.getId(), c.flattenToShortString()) || AbstractC2396Xa2.o(accessibilityServiceInfo.getId(), c.flattenToString())) {
                        return true;
                    }
                }
                return false;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean h(Context context) {
        boolean z = true;
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "enabled_accessibility_services");
            if (string == null) {
                string = "";
            }
            ComponentName c = c(context);
            List d0 = AbstractC1564Pa2.d0(string, new char[]{':'}, 0, 6);
            if (!d0.isEmpty()) {
                Iterator it = d0.iterator();
                while (it.hasNext()) {
                    String obj = AbstractC1564Pa2.s0((String) it.next()).toString();
                    if (AbstractC2396Xa2.o(obj, c.flattenToString()) || AbstractC2396Xa2.o(obj, c.flattenToShortString())) {
                        break;
                    }
                }
            }
            z = false;
            return z;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean i(Context context) {
        Iterator it = b.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            Object obj = C0589Fq2.a;
            if (!hasNext) {
                try {
                    context.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS").setData(Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                } catch (Throwable th) {
                    obj = new RK1(th);
                }
                return !(obj instanceof RK1);
            }
            C1727Qp1 c1727Qp1 = (C1727Qp1) it.next();
            Intent addFlags = new Intent().setComponent(new ComponentName((String) c1727Qp1.N, (String) c1727Qp1.O)).addFlags(268435456);
            if (addFlags.resolveActivity(context.getPackageManager()) != null) {
                try {
                    context.startActivity(addFlags);
                } catch (Throwable th2) {
                    obj = new RK1(th2);
                }
                if (!(obj instanceof RK1)) {
                    return true;
                }
            }
        }
    }

    public static void j(Context context) {
        C8356wZ2.E("accessibility settings");
        Intent addFlags = new Intent("android.settings.ACCESSIBILITY_SETTINGS").addFlags(268435456);
        if (Build.VERSION.SDK_INT >= 30) {
            Intent addFlags2 = new Intent("android.settings.ACCESSIBILITY_DETAILS_SETTINGS").putExtra("android.intent.extra.COMPONENT_NAME", c(context).flattenToString()).addFlags(268435456);
            if (addFlags2.resolveActivity(context.getPackageManager()) != null) {
                try {
                    context.startActivity(addFlags2);
                    return;
                } catch (Throwable unused) {
                }
            }
        }
        try {
            context.startActivity(addFlags);
        } catch (Throwable unused2) {
        }
    }

    public static String k(EnumC6462p enumC6462p) {
        int ordinal = enumC6462p.ordinal();
        if (ordinal == 0 || ordinal == 1) {
            return "error";
        }
        if (ordinal == 2 || ordinal == 3) {
            return "needs_permission";
        }
        throw new RuntimeException();
    }

    public static EnumC6462p l(Context context) {
        EnumC6462p enumC6462p = EnumC6462p.Q;
        if (context == null || !h(context)) {
            return enumC6462p;
        }
        MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
        return MayaAccessibilityService.U != null ? EnumC6462p.N : g(context) ? EnumC6462p.O : EnumC6462p.P;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0093 -> B:23:0x0096). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, CS cs) {
        C3457d c3457d;
        C3707e c3707e;
        int i;
        long j2;
        long currentTimeMillis;
        Context context;
        C3707e c3707e2;
        EnumC6462p l;
        long j3;
        EnumC6462p enumC6462p;
        if (cs instanceof C3457d) {
            c3457d = (C3457d) cs;
            int i2 = c3457d.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3457d.W = i2 - Integer.MIN_VALUE;
                c3707e = this;
                Object obj = c3457d.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3457d.W;
                if (i != 0) {
                    LX2.c(obj);
                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                    if (mayaAccessibilityService2 != null) {
                        return mayaAccessibilityService2;
                    }
                    Context context2 = MayaApplication.N;
                    Context context3 = MayaApplication.N;
                    if (context3 == null || !h(context3)) {
                        return null;
                    }
                    j2 = g(context3) ? j : 1000L;
                    currentTimeMillis = System.currentTimeMillis();
                    context = context3;
                    c3707e2 = c3707e;
                    if (System.currentTimeMillis() - currentTimeMillis < j2) {
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j3 = c3457d.S;
                        enumC6462p = (EnumC6462p) c3457d.Q;
                        LX2.c(obj);
                        if (((Boolean) obj).booleanValue()) {
                            MayaAccessibilityService mayaAccessibilityService3 = MayaAccessibilityService.U;
                            MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                            if (mayaAccessibilityService4 != null) {
                                return mayaAccessibilityService4;
                            }
                        }
                        l = enumC6462p;
                        j2 = j3;
                        File file = W5.a;
                        StringBuilder sb = new StringBuilder("A11Y unavailable — state=");
                        sb.append(l);
                        sb.append(" (waited ");
                        sb.append(j2);
                        AbstractC8195vw.y(sb, "ms)");
                        return null;
                    }
                    long j4 = c3457d.T;
                    long j5 = c3457d.S;
                    context = c3457d.R;
                    c3707e2 = (C3707e) c3457d.Q;
                    LX2.c(obj);
                    j2 = j5;
                    currentTimeMillis = j4;
                    MayaAccessibilityService mayaAccessibilityService5 = MayaAccessibilityService.U;
                    MayaAccessibilityService mayaAccessibilityService6 = MayaAccessibilityService.U;
                    if (mayaAccessibilityService6 != null) {
                        File file2 = W5.a;
                        W5.c("A11Y rebound after " + (System.currentTimeMillis() - currentTimeMillis) + "ms");
                        return mayaAccessibilityService6;
                    }
                    if (System.currentTimeMillis() - currentTimeMillis < j2) {
                        c3457d.Q = c3707e2;
                        c3457d.R = context;
                        c3457d.S = j2;
                        c3457d.T = currentTimeMillis;
                        c3457d.W = 1;
                        if (AbstractC4040fJ2.d(100L, c3457d) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        MayaAccessibilityService mayaAccessibilityService52 = MayaAccessibilityService.U;
                        MayaAccessibilityService mayaAccessibilityService62 = MayaAccessibilityService.U;
                        if (mayaAccessibilityService62 != null) {
                        }
                        if (System.currentTimeMillis() - currentTimeMillis < j2) {
                            c3707e2.getClass();
                            l = l(context);
                            if (l == EnumC6462p.P) {
                                UG.f0(context);
                                c3457d.Q = l;
                                c3457d.R = null;
                                c3457d.S = j2;
                                c3457d.W = 2;
                                Object h = KX2.h(AbstractC7349sY.b, new C5211k(null, context, "tool"), c3457d);
                                if (h == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                j3 = j2;
                                enumC6462p = l;
                                obj = h;
                                if (((Boolean) obj).booleanValue()) {
                                }
                                l = enumC6462p;
                                j2 = j3;
                            }
                            File file3 = W5.a;
                            StringBuilder sb2 = new StringBuilder("A11Y unavailable — state=");
                            sb2.append(l);
                            sb2.append(" (waited ");
                            sb2.append(j2);
                            AbstractC8195vw.y(sb2, "ms)");
                            return null;
                        }
                    }
                }
            }
        }
        c3707e = this;
        c3457d = new C3457d(c3707e, cs);
        Object obj2 = c3457d.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3457d.W;
        if (i != 0) {
        }
    }
}
