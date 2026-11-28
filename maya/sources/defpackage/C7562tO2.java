package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.DashPathEffect;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.PowerManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;

/* renamed from: tO2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C7562tO2 implements InterfaceC2245Vp, InterfaceC5330kT, InterfaceC1360Nb2, InterfaceC4486h52, InterfaceC2421Xh, InterfaceC2469Xt, TD1, InterfaceC1853Rv {
    public static volatile byte[] R = null;
    public static volatile long S = 0;
    public static volatile String X = "idle";
    public static volatile DP1 Y = null;
    public static volatile String Z = "";
    public static volatile String a0 = "";
    public static volatile C2315Wg1 b0 = null;
    public static volatile String c0 = "";
    public final /* synthetic */ int N;
    public static final C7562tO2 O = new C7562tO2(1);
    public static final C7562tO2 P = new C7562tO2(2);
    public static final /* synthetic */ C7562tO2 Q = new C7562tO2(4);
    public static final C7562tO2 T = new C7562tO2(8);
    public static final C7562tO2 U = new C7562tO2(9);
    public static final C7562tO2 V = new C7562tO2(11);
    public static final C7562tO2 W = new C7562tO2(12);
    public static final C7562tO2 d0 = new C7562tO2(13);

    public /* synthetic */ C7562tO2(int i) {
        this.N = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0144 A[Catch: Exception -> 0x0160, TRY_LEAVE, TryCatch #0 {Exception -> 0x0160, blocks: (B:216:0x0134, B:220:0x0144), top: B:215:0x0134 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0150 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0355  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC0534Fd A(Context context, String str) {
        Object rk1;
        int i;
        Object rk12;
        Object rk13;
        Object rk14;
        Object rk15;
        String str2;
        int i2;
        Object rk16;
        int i3;
        String str3;
        int i4;
        C6654pl1 c6654pl1;
        boolean z;
        int ordinal;
        InterfaceC0534Fd c0326Dd;
        String concat;
        String str4;
        String str5;
        boolean z2;
        boolean z3;
        int i5;
        String name;
        Context applicationContext = context.getApplicationContext();
        SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("maya_announce_voice_auto", 0);
        long currentTimeMillis = System.currentTimeMillis();
        try {
            rk1 = C4536hI0.w.r(applicationContext).u();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        EnumC2336Wl2 enumC2336Wl2 = (EnumC2336Wl2) rk1;
        String lowerCase = (enumC2336Wl2 == null || (name = enumC2336Wl2.name()) == null) ? "unknown" : name.toLowerCase(Locale.ROOT);
        EnumC8263wC1 enumC8263wC1 = EnumC8263wC1.S;
        if (enumC2336Wl2 == null) {
            i = 1;
        } else {
            Set set = AbstractC1508Om2.a;
            i = !AbstractC1508Om2.a(enumC2336Wl2, enumC8263wC1) ? 2 : 0;
        }
        if (i != 0) {
            J(sharedPreferences, i, currentTimeMillis, str, "tier=".concat(lowerCase));
            return new C0326Dd(i);
        }
        try {
            Object obj = C6425oq2.a;
            rk12 = C6425oq2.c(applicationContext);
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        Object obj2 = EnumC5425kq2.Q;
        if (rk12 instanceof RK1) {
            rk12 = obj2;
        }
        EnumC5425kq2 enumC5425kq2 = (EnumC5425kq2) rk12;
        try {
            rk13 = Boolean.valueOf(!(SO2.f(applicationContext) instanceof C0564Fk1));
        } catch (Throwable th3) {
            rk13 = new RK1(th3);
        }
        Object obj3 = Boolean.FALSE;
        if (rk13 instanceof RK1) {
            rk13 = obj3;
        }
        boolean booleanValue = ((Boolean) rk13).booleanValue();
        try {
            rk14 = C0048Al1.a.o(applicationContext);
        } catch (Throwable th4) {
            rk14 = new RK1(th4);
        }
        if (rk14 instanceof RK1) {
            rk14 = null;
        }
        InterfaceC7403sl1 interfaceC7403sl1 = (InterfaceC7403sl1) rk14;
        if (interfaceC7403sl1 == null) {
            J(sharedPreferences, 8, currentTimeMillis, str, "tier=".concat(lowerCase));
            return new C0326Dd(8);
        }
        C0048Al1 c0048Al1 = C0048Al1.a;
        String str6 = C0048Al1.d >= 0 ? C0048Al1.g().a : "-";
        try {
            C5496l8 c5496l8 = C5496l8.a;
            rk15 = C5496l8.d.a(AbstractC3953ey2.a.a);
        } catch (Throwable th5) {
            rk15 = new RK1(th5);
        }
        Object obj4 = EnumC5169jp1.R;
        if (rk15 instanceof RK1) {
            rk15 = obj4;
        }
        EnumC5169jp1 enumC5169jp1 = (EnumC5169jp1) rk15;
        try {
            Object systemService = applicationContext.getApplicationContext().getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null) {
                str2 = "unknown";
                i5 = 5;
            } else {
                Network activeNetwork = connectivityManager.getActiveNetwork();
                NetworkCapabilities networkCapabilities = activeNetwork != null ? connectivityManager.getNetworkCapabilities(activeNetwork) : null;
                boolean isActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                boolean z4 = networkCapabilities != null;
                if (networkCapabilities != null) {
                    str2 = "unknown";
                    try {
                        if (networkCapabilities.hasCapability(12)) {
                            z2 = true;
                            if (isActiveNetworkMetered) {
                                if (connectivityManager.getRestrictBackgroundStatus() == 3) {
                                    z3 = true;
                                    i5 = (z4 || !z2) ? 4 : !isActiveNetworkMetered ? 1 : z3 ? 3 : 2;
                                }
                            }
                            z3 = false;
                            if (z4) {
                            }
                        }
                    } catch (Exception unused) {
                        i2 = 5;
                        EnumC5732m41 enumC5732m41 = (EnumC5732m41) MayaForegroundService.E5.N.getValue();
                        rk16 = Boolean.valueOf(enumC5732m41 == EnumC5732m41.N && enumC5732m41 != EnumC5732m41.R);
                        Object obj5 = Boolean.FALSE;
                        if (rk16 instanceof RK1) {
                        }
                        boolean booleanValue2 = ((Boolean) rk16).booleanValue();
                        String str7 = str6;
                        boolean z5 = !TX2.b(str7, "-");
                        i3 = i2;
                        long j = sharedPreferences.getLong("last_try_ms", 0L);
                        if (enumC2336Wl2 != null) {
                        }
                        C0430Ed c0430Ed = C0430Ed.a;
                        c6654pl1 = C6654pl1.a;
                        if (i4 == 0) {
                        }
                        String name2 = enumC5425kq2.name();
                        Locale locale = Locale.ROOT;
                        String lowerCase2 = name2.toLowerCase(locale);
                        if (!interfaceC7403sl1.equals(c6654pl1)) {
                        }
                        if (i3 != 1) {
                        }
                        String lowerCase3 = enumC5169jp1.name().toLowerCase(locale);
                        if (!booleanValue2) {
                        }
                        StringBuilder o = AbstractC8195vw.o("tier=", lowerCase, " ui=", lowerCase2, " pack=");
                        AbstractC3637di0.o(o, concat, " net=", str5, " held=");
                        String n = AbstractC5894mj.n(o, str7, " key=", lowerCase3, r0);
                        if (!(c0326Dd instanceof C0326Dd)) {
                        }
                        return c0326Dd;
                    }
                } else {
                    str2 = "unknown";
                }
                z2 = false;
                if (isActiveNetworkMetered) {
                }
                z3 = false;
                if (z4) {
                }
            }
            i2 = i5;
        } catch (Exception unused2) {
            str2 = "unknown";
        }
        try {
            EnumC5732m41 enumC5732m412 = (EnumC5732m41) MayaForegroundService.E5.N.getValue();
            rk16 = Boolean.valueOf(enumC5732m412 == EnumC5732m41.N && enumC5732m412 != EnumC5732m41.R);
        } catch (Throwable th6) {
            rk16 = new RK1(th6);
        }
        Object obj52 = Boolean.FALSE;
        if (rk16 instanceof RK1) {
            rk16 = obj52;
        }
        boolean booleanValue22 = ((Boolean) rk16).booleanValue();
        String str72 = str6;
        boolean z52 = !TX2.b(str72, "-");
        i3 = i2;
        long j2 = sharedPreferences.getLong("last_try_ms", 0L);
        if (enumC2336Wl2 != null) {
            str3 = "last_try_ms";
            i4 = 1;
        } else {
            Set set2 = AbstractC1508Om2.a;
            if (AbstractC1508Om2.a(enumC2336Wl2, enumC8263wC1)) {
                str3 = "last_try_ms";
                i4 = 0;
            } else {
                str3 = "last_try_ms";
                i4 = 2;
            }
        }
        C0430Ed c0430Ed2 = C0430Ed.a;
        c6654pl1 = C6654pl1.a;
        if (i4 == 0) {
            c0326Dd = new C0326Dd(i4);
        } else if (interfaceC7403sl1 instanceof C6904ql1) {
            c0326Dd = new C0326Dd(3);
        } else if (interfaceC7403sl1 instanceof C6154nl1) {
            c0326Dd = new C0326Dd(4);
        } else if (interfaceC7403sl1 instanceof C7153rl1) {
            c0326Dd = new C0326Dd(5);
        } else {
            if (!(interfaceC7403sl1.equals(c6654pl1) ? true : interfaceC7403sl1 instanceof C6404ol1)) {
                boolean z6 = interfaceC7403sl1 instanceof C5904ml1;
            }
            if (booleanValue) {
                if (z52 && enumC2336Wl2 != null) {
                    Set set3 = AbstractC1508Om2.a;
                    if (AbstractC1508Om2.a(enumC2336Wl2, EnumC8263wC1.R)) {
                        z = true;
                        if (!(enumC5425kq2 != EnumC5425kq2.Q || enumC5425kq2 == EnumC5425kq2.S || enumC5425kq2 == EnumC5425kq2.R) || z) {
                            ordinal = enumC5169jp1.ordinal();
                            if (ordinal != 1) {
                                c0326Dd = new C0326Dd(9);
                            } else if (ordinal == 2) {
                                c0326Dd = new C0326Dd(10);
                            } else if (currentTimeMillis - j2 < 43200000) {
                                c0326Dd = new C0326Dd(11);
                            } else {
                                int C = AbstractC8195vw.C(i3);
                                if (C != 0) {
                                    if (C != 1) {
                                        if (C == 2) {
                                            c0326Dd = new C0326Dd(14);
                                        } else if (C == 3) {
                                            c0326Dd = new C0326Dd(12);
                                        } else {
                                            if (C != 4) {
                                                throw new RuntimeException();
                                            }
                                            c0326Dd = new C0326Dd(13);
                                        }
                                    } else if (booleanValue22) {
                                        c0326Dd = new C0326Dd(15);
                                    }
                                }
                                c0326Dd = c0430Ed2;
                            }
                        } else {
                            c0326Dd = new C0326Dd(7);
                        }
                    }
                }
                z = false;
                if (enumC5425kq2 != EnumC5425kq2.Q || enumC5425kq2 == EnumC5425kq2.S || enumC5425kq2 == EnumC5425kq2.R) {
                }
                ordinal = enumC5169jp1.ordinal();
                if (ordinal != 1) {
                }
            } else {
                c0326Dd = new C0326Dd(6);
            }
        }
        String name22 = enumC5425kq2.name();
        Locale locale2 = Locale.ROOT;
        String lowerCase22 = name22.toLowerCase(locale2);
        if (!interfaceC7403sl1.equals(c6654pl1)) {
            concat = "not_downloaded";
        } else if (interfaceC7403sl1 instanceof C6154nl1) {
            concat = "downloading";
        } else if (interfaceC7403sl1 instanceof C7153rl1) {
            concat = "waiting_for_wifi";
        } else if (interfaceC7403sl1 instanceof C6904ql1) {
            concat = "ready";
        } else if (interfaceC7403sl1 instanceof C5904ml1) {
            int i6 = ((C5904ml1) interfaceC7403sl1).a;
            if (i6 == 1) {
                str4 = "INCOMPLETE";
            } else {
                if (i6 != 2) {
                    throw null;
                }
                str4 = "DAMAGED";
            }
            concat = "broken_".concat(str4.toLowerCase(locale2));
        } else {
            if (!(interfaceC7403sl1 instanceof C6404ol1)) {
                throw new RuntimeException();
            }
            concat = "failed_".concat(AbstractC2628Zg2.q(((C6404ol1) interfaceC7403sl1).a).toLowerCase(locale2));
        }
        if (i3 != 1) {
            str5 = "unmetered";
        } else if (i3 == 2) {
            str5 = "metered";
        } else if (i3 == 3) {
            str5 = "data_saver";
        } else if (i3 == 4) {
            str5 = "none";
        } else {
            if (i3 != 5) {
                throw null;
            }
            str5 = str2;
        }
        String lowerCase32 = enumC5169jp1.name().toLowerCase(locale2);
        String str8 = !booleanValue22 ? " session=1" : "";
        StringBuilder o2 = AbstractC8195vw.o("tier=", lowerCase, " ui=", lowerCase22, " pack=");
        AbstractC3637di0.o(o2, concat, " net=", str5, " held=");
        String n2 = AbstractC5894mj.n(o2, str72, " key=", lowerCase32, str8);
        if (!(c0326Dd instanceof C0326Dd)) {
            J(sharedPreferences, ((C0326Dd) c0326Dd).a, currentTimeMillis, str, n2);
        } else if (c0326Dd.equals(c0430Ed2)) {
            sharedPreferences.edit().putLong(str3, currentTimeMillis).apply();
            try {
                W5.c(AbstractC5894mj.k(str, "): ", n2, new StringBuilder("TTS-LOCAL announce auto-download (")));
            } catch (Throwable unused3) {
            }
            C0048Al1.a.d(applicationContext);
        }
        return c0326Dd;
    }

    public static ArrayList B(String str, String str2) {
        ArrayList arrayList = new ArrayList(2);
        int L = AbstractC1564Pa2.L(str, str2, 0, false, 6);
        while (L >= 0) {
            boolean z = true;
            boolean z2 = (L != 0 && x(AbstractC1564Pa2.E(str2)) && x(str.charAt(L + (-1)))) ? false : true;
            int length = str2.length() + L;
            if (length < str.length() && x(AbstractC1564Pa2.N(str2)) && x(str.charAt(length))) {
                z = false;
            }
            if (z2 && z) {
                arrayList.add(Integer.valueOf(L));
            }
            L = AbstractC1564Pa2.L(str, str2, str2.length() + L, false, 4);
        }
        return arrayList;
    }

    public static List C(List list, long j, Set set) {
        return XT1.m(new C0893Io2(XT1.l(new C1590Ph0(1, XT1.f(new C0893Io2(XT1.f(XT1.f(new C6390oi(list, 1), new P71(set, 4)), new C0938Ja(16, j)), new C0938Ja(17, j)), C3893ej2.j0), new C6324oR1(new Z52(12), 8)), 6), C3893ej2.k0));
    }

    public static ArrayList D(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList(arrayList);
        while (arrayList2.size() > 10 && arrayList2.size() > 1) {
            int size = arrayList2.size();
            float f = -2.0f;
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                int size2 = arrayList2.size();
                float f2 = -2.0f;
                for (int i3 = 0; i3 < size2; i3++) {
                    if (i2 != i3) {
                        f2 = Math.max(f2, m((float[]) arrayList2.get(i2), (float[]) arrayList2.get(i3)));
                    }
                }
                if (f2 > f) {
                    i = i2;
                    f = f2;
                }
            }
            arrayList2.remove(i);
        }
        return arrayList2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(39:1|(1:3)(1:127)|4|(1:6)(1:126)|7|(1:125)(1:11)|12|(3:13|14|(1:16))|(30:21|22|23|(1:25)|26|27|28|(5:101|(1:103)(4:108|109|(3:112|113|(1:115))|111)|104|(1:106)|107)|30|31|32|(1:(2:34|(1:44)(4:92|94|93|95))(2:96|97))|47|48|(1:50)|51|52|53|54|(1:56)|57|58|59|60|(1:62)(1:84)|63|(1:65)(1:(1:71)(6:72|73|74|(1:76)|77|(1:79)(1:80)))|66|67|68)|121|22|23|(0)|26|27|28|(0)|30|31|32|(2:(0)(0)|44)|47|48|(0)|51|52|53|54|(0)|57|58|59|60|(0)(0)|63|(0)(0)|66|67|68) */
    /* JADX WARN: Can't wrap try/catch for region: R(41:1|(1:3)(1:127)|4|(1:6)(1:126)|7|(1:125)(1:11)|12|13|14|(1:16)|(30:21|22|23|(1:25)|26|27|28|(5:101|(1:103)(4:108|109|(3:112|113|(1:115))|111)|104|(1:106)|107)|30|31|32|(1:(2:34|(1:44)(4:92|94|93|95))(2:96|97))|47|48|(1:50)|51|52|53|54|(1:56)|57|58|59|60|(1:62)(1:84)|63|(1:65)(1:(1:71)(6:72|73|74|(1:76)|77|(1:79)(1:80)))|66|67|68)|121|22|23|(0)|26|27|28|(0)|30|31|32|(2:(0)(0)|44)|47|48|(0)|51|52|53|54|(0)|57|58|59|60|(0)(0)|63|(0)(0)|66|67|68) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x00f7, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x008e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00a6, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0134, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0135, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x011b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x011c, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x00ef, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0085 A[Catch: all -> 0x008e, TryCatch #4 {all -> 0x008e, blocks: (B:28:0x0071, B:101:0x0085, B:108:0x0090, B:113:0x009d), top: B:27:0x0071 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4 A[Catch: all -> 0x00ef, TryCatch #5 {all -> 0x00ef, blocks: (B:32:0x00b6, B:34:0x00c4, B:36:0x00cd, B:38:0x00d3, B:40:0x00db, B:42:0x00e2, B:44:0x00eb, B:47:0x00f2), top: B:31:0x00b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r15v0, types: [RK1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C3982f50 E(int i, Context context, boolean z, boolean z2) {
        Object rk1;
        String str;
        String rk12;
        Object rk13;
        Object rk14;
        Object rk15;
        String str2;
        int length;
        int i2;
        NetworkCapabilities networkCapabilities;
        int intExtra;
        boolean z3;
        boolean z4 = true;
        boolean z5 = (i & 2) != 0 ? false : z;
        boolean z6 = (i & 4) != 0 ? false : z2;
        LocalDateTime now = LocalDateTime.now();
        DayOfWeek dayOfWeek = now.getDayOfWeek();
        int hour = now.getHour();
        int value = dayOfWeek.getValue();
        boolean z7 = dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY;
        try {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            intExtra = registerReceiver != null ? registerReceiver.getIntExtra("status", -1) : -1;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (intExtra != 2 && intExtra != 5) {
            z3 = false;
            rk1 = Boolean.valueOf(z3);
            Object obj = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj;
            }
            boolean booleanValue = ((Boolean) rk1).booleanValue();
            str = "none";
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
                if (networkCapabilities.hasTransport(1)) {
                    rk12 = "wifi";
                } else {
                    if (!networkCapabilities.hasTransport(0)) {
                        if (!networkCapabilities.hasCapability(12)) {
                            rk12 = "none";
                        }
                    }
                    rk12 = "mobile";
                }
                str = rk12 instanceof RK1 ? "none" : rk12;
            }
            String str3 = str;
            AudioDeviceInfo[] devices = ((AudioManager) context.getSystemService("audio")).getDevices(2);
            length = devices.length;
            i2 = 0;
            while (true) {
                if (i2 < length) {
                    z4 = false;
                    break;
                }
                AudioDeviceInfo audioDeviceInfo = devices[i2];
                if (audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 7 || audioDeviceInfo.getType() == 22) {
                    break;
                }
                i2++;
            }
            rk13 = Boolean.valueOf(z4);
            Object obj2 = Boolean.FALSE;
            if (rk13 instanceof RK1) {
                rk13 = obj2;
            }
            boolean booleanValue2 = ((Boolean) rk13).booleanValue();
            rk14 = Boolean.valueOf(((PowerManager) context.getSystemService("power")).isInteractive());
            Object obj3 = Boolean.FALSE;
            if (rk14 instanceof RK1) {
                rk14 = obj3;
            }
            boolean booleanValue3 = ((Boolean) rk14).booleanValue();
            MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
            Object rk16 = MayaAccessibilityService.V;
            String str4 = (String) (!(rk16 instanceof RK1) ? null : rk16);
            if (!z6) {
                str2 = "call";
            } else if (z5) {
                str2 = "maya_speaking";
            } else {
                try {
                    rk15 = Boolean.valueOf(((AudioManager) context.getSystemService("audio")).isMusicActive());
                } catch (Throwable th2) {
                    rk15 = new RK1(th2);
                }
                Object obj4 = Boolean.FALSE;
                if (rk15 instanceof RK1) {
                    rk15 = obj4;
                }
                str2 = ((Boolean) rk15).booleanValue() ? "media" : "solo";
            }
            return new C3982f50(hour, value, z7, booleanValue, str3, booleanValue2, booleanValue3, str4, str2, null);
        }
        z3 = true;
        rk1 = Boolean.valueOf(z3);
        Object obj5 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
        }
        boolean booleanValue4 = ((Boolean) rk1).booleanValue();
        str = "none";
        ConnectivityManager connectivityManager2 = (ConnectivityManager) context.getSystemService("connectivity");
        networkCapabilities = connectivityManager2.getNetworkCapabilities(connectivityManager2.getActiveNetwork());
        if (networkCapabilities != null) {
        }
        String str32 = str;
        AudioDeviceInfo[] devices2 = ((AudioManager) context.getSystemService("audio")).getDevices(2);
        length = devices2.length;
        i2 = 0;
        while (true) {
            if (i2 < length) {
            }
            i2++;
        }
        rk13 = Boolean.valueOf(z4);
        Object obj22 = Boolean.FALSE;
        if (rk13 instanceof RK1) {
        }
        boolean booleanValue22 = ((Boolean) rk13).booleanValue();
        rk14 = Boolean.valueOf(((PowerManager) context.getSystemService("power")).isInteractive());
        Object obj32 = Boolean.FALSE;
        if (rk14 instanceof RK1) {
        }
        boolean booleanValue32 = ((Boolean) rk14).booleanValue();
        MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
        Object rk162 = MayaAccessibilityService.V;
        String str42 = (String) (!(rk162 instanceof RK1) ? null : rk162);
        if (!z6) {
        }
        return new C3982f50(hour, value, z7, booleanValue4, str32, booleanValue22, booleanValue32, str42, str2, null);
    }

    public static PN2 F(PN2 pn2, boolean z) {
        if (!z || !(pn2 instanceof C8722y20)) {
            return pn2;
        }
        C8722y20 c8722y20 = (C8722y20) pn2;
        return new C8722y20(c8722y20.d, c8722y20.e, c8722y20.f, AbstractC2396Xa2.s(c8722y20.c, "\n", "\r\n", false));
    }

    public static void H(byte[] bArr) {
        long currentTimeMillis = System.currentTimeMillis();
        R = bArr;
        S = currentTimeMillis;
    }

    public static void J(SharedPreferences sharedPreferences, int i, long j, String str, String str2) {
        String string = sharedPreferences.getString("trace_why", null);
        long j2 = sharedPreferences.getLong("trace_at_ms", 0L);
        if (!TX2.b(string, AbstractC4244g8.b(i)) || j - j2 >= 43200000 || j < j2) {
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String b = AbstractC4244g8.b(i);
            edit.putString("trace_why", b).putLong("trace_at_ms", j).apply();
            StringBuilder sb = new StringBuilder("TTS-LOCAL announce auto-download skipped why=");
            AbstractC3637di0.o(sb, b, " (", str, "): ");
            sb.append(str2);
            try {
                W5.c(sb.toString());
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5 A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String K() {
        String str = X;
        switch (str.hashCode()) {
            case -1281977283:
                if (str.equals("failed")) {
                    return AbstractC5894mj.s("Pichhla script nahi ban paaya", AbstractC2396Xa2.p(c0) ^ true ? " — ".concat(c0) : ".");
                }
            case 3089282:
                if (str.equals("done")) {
                    C2315Wg1 c2315Wg1 = b0;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Script ready hai: \"" + Z + "\" (~");
                    sb.append(t());
                    sb.append(" shabd).\n");
                    if (c2315Wg1 == null) {
                        sb.append("Notes app me abhi nahi gaya.");
                    } else if (c2315Wg1.a) {
                        sb.append(c2315Wg1.d);
                    } else {
                        sb.append("Notes app me nahi likh paayi — ");
                        sb.append(c2315Wg1.d);
                        sb.append(" Phone unlock karke 'notes me likh do' bolo.");
                    }
                    sb.append("\n\nScript ki shuruaat:\n");
                    sb.append(AbstractC1564Pa2.p0(400, a0));
                    return sb.toString();
                }
            case 476588369:
                return !str.equals("cancelled") ? "Abhi tak koi video script nahi banayi." : "Pichhla script cancel kar diya tha.";
            case 1550783935:
                if (str.equals("running")) {
                    return AbstractC3830eU.k("Script pe kaam chal raha hai: \"", Z, "\"", AbstractC2396Xa2.p(c0) ^ true ? AbstractC1815Rl1.g(" — ", c0, ".") : ".");
                }
        }
    }

    public static String L(int i, AccessibilityNodeInfo accessibilityNodeInfo, StringBuilder sb) {
        if (accessibilityNodeInfo == null || i > 6) {
            return sb.toString().toLowerCase(Locale.ROOT);
        }
        CharSequence text = accessibilityNodeInfo.getText();
        if (text != null) {
            sb.append(text);
            sb.append(' ');
        }
        CharSequence contentDescription = accessibilityNodeInfo.getContentDescription();
        if (contentDescription != null) {
            sb.append(contentDescription);
            sb.append(' ');
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            L(i + 1, accessibilityNodeInfo.getChild(i2), sb);
        }
        return sb.toString().toLowerCase(Locale.ROOT);
    }

    public static C6655pl2 M(float f, C3370ce0 c3370ce0, float f2) {
        C1589Ph.a.a();
        float f3 = C1589Ph.e().P;
        float f4 = f3 * f;
        return new C6655pl2(0L, UO2.g(f4, 4294967296L), c3370ce0, ((SV0) C1589Ph.c.getValue()).a(), f2 == 0.0f ? C7404sl2.c : UO2.g(f2, 4294967296L), null, 0, UO2.g(f4 * 1.25f, 4294967296L), null, 16645977);
    }

    public static void O(String str) {
        C3031bI c3031bI = C3031bI.a;
        synchronized (c3031bI) {
            c3031bI.a(ZH.O, str, EG.V);
            C3031bI.b();
        }
    }

    public static void P(String str) {
        C3031bI c3031bI = C3031bI.a;
        synchronized (c3031bI) {
            c3031bI.a(ZH.N, str, EG.W);
            C3031bI.b();
        }
    }

    public static String Q(String str) {
        int i;
        if (!AbstractC1564Pa2.y(str, '\\')) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str.length());
        int i2 = 0;
        while (i2 < str.length()) {
            char charAt = str.charAt(i2);
            if (charAt == '\\' && (i = i2 + 1) < str.length()) {
                char charAt2 = str.charAt(i);
                if (charAt2 == 'n') {
                    sb.append('\n');
                } else if (charAt2 == 't') {
                    sb.append('\t');
                } else if (charAt2 != 'r') {
                    if (charAt2 == '\"') {
                        sb.append('\"');
                    } else if (charAt2 == '\\') {
                        sb.append('\\');
                    }
                }
                i2 += 2;
            }
            sb.append(charAt);
            i2++;
        }
        return sb.toString();
    }

    public static void R(Object obj) {
        ((BM2) obj).zzb.d();
    }

    public static void S(C1121Kt2 c1121Kt2, Map.Entry entry) {
        DM2 dm2 = (DM2) entry.getKey();
        XP2 xp2 = XP2.O;
        dm2.getClass();
        throw null;
    }

    public static boolean d(MayaAccessibilityService mayaAccessibilityService) {
        ArrayList i = mayaAccessibilityService.i(P31.m0);
        if (i.isEmpty()) {
            return false;
        }
        Iterator it = i.iterator();
        while (it.hasNext()) {
            if (((AccessibilityNodeInfo) it.next()).isVisibleToUser()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x02c9  */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.List, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static PN2 e(String str, String str2, String str3, boolean z) {
        PN2 c8722y20;
        boolean z2;
        ArrayList arrayList;
        PN2 c8722y202;
        boolean z3;
        List list;
        List list2;
        ArrayList arrayList2;
        boolean z4;
        List list3;
        int length = str2.length();
        C8972z20 c8972z20 = C8972z20.c;
        if (length == 0) {
            return c8972z20;
        }
        int i = 0;
        boolean x = AbstractC1564Pa2.x(str, "\r\n", false);
        String s = AbstractC2396Xa2.s(str, "\r\n", "\n", false);
        String s2 = AbstractC2396Xa2.s(str2, "\r\n", "\n", false);
        String s3 = AbstractC2396Xa2.s(str3, "\r\n", "\n", false);
        if (s2.equals(s3)) {
            return A20.c;
        }
        ?? B = B(s, s2);
        if (B.isEmpty()) {
            c8722y20 = null;
        } else if (B.size() <= 1 || z) {
            if (!z) {
                B = Collections.singletonList(SK.K(B));
            }
            StringBuilder sb = new StringBuilder(s.length());
            Iterator it = B.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                sb.append((CharSequence) s, i2, intValue);
                sb.append(s3);
                i2 = s2.length() + intValue;
            }
            sb.append((CharSequence) s, i2, s.length());
            c8722y20 = new C8722y20(B.size(), z(((Number) SK.K(B)).intValue(), s), 1, sb.toString());
        } else {
            c8722y20 = new C8472x20(B.size());
        }
        if (c8722y20 != null) {
            return F(c8722y20, x);
        }
        List e0 = AbstractC1564Pa2.e0(s, new String[]{"\n"});
        List e02 = AbstractC1564Pa2.e0(s2, new String[]{"\n"});
        if (e02.size() <= e0.size()) {
            ArrayList arrayList3 = new ArrayList(2);
            int size = e0.size() - e02.size();
            int i3 = 0;
            while (i3 <= size) {
                int size2 = e02.size();
                int i4 = i;
                while (true) {
                    if (i4 >= size2) {
                        arrayList3.add(Integer.valueOf(i3));
                        break;
                    }
                    if (!TX2.b(AbstractC1564Pa2.u0((String) e0.get(i3 + i4)).toString(), AbstractC1564Pa2.u0((String) e02.get(i4)).toString())) {
                        break;
                    }
                    i4++;
                }
                i3++;
                i = 0;
            }
            if (arrayList3.isEmpty()) {
                ArrayList arrayList4 = new ArrayList(2);
                int size3 = e0.size() - e02.size();
                for (int i5 = 0; i5 <= size3; i5++) {
                    int size4 = e02.size();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= size4) {
                            arrayList4.add(Integer.valueOf(i5));
                            break;
                        }
                        if (!TX2.b(AbstractC1564Pa2.s0((String) e0.get(i5 + i6)).toString(), AbstractC1564Pa2.s0((String) e02.get(i6)).toString())) {
                            break;
                        }
                        i6++;
                    }
                }
                z2 = true;
                arrayList = arrayList4;
            } else {
                z2 = false;
                arrayList = arrayList3;
            }
            if (!arrayList.isEmpty()) {
                if (arrayList.size() <= 1 || z) {
                    List<String> e03 = AbstractC1564Pa2.e0(s3, new String[]{"\n"});
                    ArrayList arrayList5 = new ArrayList(e03.size() + e0.size());
                    ArrayList arrayList6 = arrayList;
                    if (!z) {
                        arrayList6 = Collections.singletonList(SK.K(arrayList));
                    }
                    int i7 = 0;
                    while (i7 < e0.size()) {
                        if (arrayList6.contains(Integer.valueOf(i7))) {
                            if (z2) {
                                String v = v((String) e0.get(i7));
                                String v2 = v((String) e02.get(0));
                                if (v.equals(v2)) {
                                    z3 = z2;
                                    List list4 = e03;
                                    list = list4;
                                    list2 = list4;
                                } else {
                                    if (AbstractC2396Xa2.u(v, v2, false)) {
                                        String substring = v.substring(v2.length());
                                        arrayList2 = new ArrayList(UK.t(e03, 10));
                                        for (String str4 : e03) {
                                            if (!AbstractC2396Xa2.p(str4)) {
                                                str4 = AbstractC5894mj.j(substring, str4);
                                            }
                                            arrayList2.add(str4);
                                        }
                                    } else if (AbstractC2396Xa2.u(v2, v, false)) {
                                        int length2 = v2.length() - v.length();
                                        arrayList2 = new ArrayList(UK.t(e03, 10));
                                        for (String str5 : e03) {
                                            if (AbstractC2396Xa2.p(str5)) {
                                                z4 = z2;
                                                list3 = e03;
                                            } else {
                                                z4 = z2;
                                                int i8 = 0;
                                                while (true) {
                                                    list3 = e03;
                                                    if (i8 >= length2 || i8 >= str5.length() || !AbstractC5857mZ2.c(str5.charAt(i8))) {
                                                        break;
                                                    }
                                                    i8++;
                                                    e03 = list3;
                                                }
                                                str5 = str5.substring(i8);
                                            }
                                            arrayList2.add(str5);
                                            z2 = z4;
                                            e03 = list3;
                                        }
                                    }
                                    z3 = z2;
                                    list = e03;
                                    list2 = arrayList2;
                                }
                                arrayList5.addAll(list2);
                                i7 += e02.size();
                                z2 = z3;
                                e03 = list;
                            }
                            z3 = z2;
                            list = e03;
                            list2 = list;
                            arrayList5.addAll(list2);
                            i7 += e02.size();
                            z2 = z3;
                            e03 = list;
                        } else {
                            arrayList5.add(e0.get(i7));
                            i7++;
                            z2 = z2;
                        }
                    }
                    c8722y202 = new C8722y20(arrayList6.size(), ((Number) SK.K(arrayList6)).intValue() + 1, 2, SK.R(arrayList5, "\n", null, null, null, 62));
                } else {
                    c8722y202 = new C8472x20(arrayList.size());
                }
                if (c8722y202 == null) {
                    return F(c8722y202, x);
                }
                if (!AbstractC1564Pa2.y(s2, '\n') && AbstractC1564Pa2.x(s2, "\\n", false)) {
                    String Q2 = Q(s2);
                    String Q3 = Q(s3);
                    ArrayList B2 = B(s, Q2);
                    if (!Q2.equals(s2) && B2.size() == 1) {
                        int intValue2 = ((Number) SK.K(B2)).intValue();
                        return F(new C8722y20(1, z(intValue2, s), 3, AbstractC3830eU.j(s.substring(0, intValue2), Q3, s.substring(Q2.length() + intValue2))), x);
                    }
                }
                return c8972z20;
            }
        }
        c8722y202 = null;
        if (c8722y202 == null) {
        }
    }

    public static boolean j(float[] fArr, List list) {
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((float[]) it.next()).length == fArr.length) {
                return k(fArr, list) >= 0.35f;
            }
        }
        return true;
    }

    public static float k(float[] fArr, List list) {
        Iterator it = list.iterator();
        float f = -1.0f;
        while (it.hasNext()) {
            float[] fArr2 = (float[]) it.next();
            if (fArr2.length == fArr.length) {
                f = Math.max(f, m(fArr, fArr2));
            }
        }
        return f;
    }

    public static float m(float[] fArr, float[] fArr2) {
        if (fArr.length == fArr2.length && fArr.length != 0) {
            int length = fArr.length;
            double d = 0.0d;
            double d2 = 0.0d;
            double d3 = 0.0d;
            for (int i = 0; i < length; i++) {
                float f = fArr[i];
                float f2 = fArr2[i];
                d2 += f * f2;
                d += f * f;
                d3 += f2 * f2;
            }
            if (d >= 1.0E-12d && d3 >= 1.0E-12d) {
                return (float) (d2 / (Math.sqrt(d3) * Math.sqrt(d)));
            }
        }
        return 0.0f;
    }

    public static C0630Gb n(float[] fArr) {
        return new C0630Gb(new DashPathEffect(fArr, 0.0f));
    }

    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object, QG1] */
    public static AccessibilityNodeInfo p(MayaAccessibilityService mayaAccessibilityService) {
        Object obj;
        List k0 = SK.k0(mayaAccessibilityService.i(new Z61(mayaAccessibilityService, mayaAccessibilityService.K().f(), mayaAccessibilityService.K().g(), 0)), new F10(mayaAccessibilityService, 4));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : k0) {
            AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
            String L = L(0, accessibilityNodeInfo, new StringBuilder());
            if (!AbstractC1564Pa2.x(L, "subscribe", false) && !AbstractC1564Pa2.x(L, "view channel", false) && !AbstractC1564Pa2.x(L, "go to channel", false) && !AbstractC1564Pa2.x(L, "#shorts", false) && !AbstractC1564Pa2.x(L, " shorts", false) && !AbstractC2396Xa2.u(L, "shorts", false) && !AbstractC1564Pa2.x(L, "short video", false)) {
                ?? obj3 = new Object();
                w(obj3, accessibilityNodeInfo, 0);
                if (!obj3.N) {
                    arrayList.add(obj2);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            String L2 = L(0, (AccessibilityNodeInfo) obj, new StringBuilder());
            if (Pattern.compile("\\b\\d{1,2}:\\d{2}\\b").matcher(L2).find() || AbstractC1564Pa2.x(L2, "minute", false) || AbstractC1564Pa2.x(L2, "hour", false) || AbstractC1564Pa2.x(L2, "ghanta", false)) {
                break;
            }
        }
        AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj;
        if (accessibilityNodeInfo2 == null) {
            accessibilityNodeInfo2 = (AccessibilityNodeInfo) SK.M(arrayList);
        }
        if (accessibilityNodeInfo2 == null && (!k0.isEmpty())) {
            File file = W5.a;
            AbstractC8195vw.u("YT ", k0.size(), " big cards but all channel/sponsored/short — not tapping");
        } else if (accessibilityNodeInfo2 != null && accessibilityNodeInfo2 != SK.M(k0)) {
            W5.c("YT skipped the top card (channel/subscribe) and picked a real result");
        }
        return accessibilityNodeInfo2;
    }

    public static int t() {
        int i = 0;
        List p = AbstractC8195vw.p("\\s+", 0, a0);
        if (!p.isEmpty()) {
            Iterator it = p.iterator();
            while (it.hasNext()) {
                if ((!AbstractC2396Xa2.p((String) it.next())) && (i = i + 1) < 0) {
                    TK.r();
                    throw null;
                }
            }
        }
        return i;
    }

    public static String v(String str) {
        int i = 0;
        while (i < str.length() && (str.charAt(i) == ' ' || str.charAt(i) == '\t')) {
            i++;
        }
        return str.substring(0, i);
    }

    public static final void w(QG1 qg1, AccessibilityNodeInfo accessibilityNodeInfo, int i) {
        if (qg1.N || accessibilityNodeInfo == null || i > 6) {
            return;
        }
        for (CharSequence charSequence : TK.m(accessibilityNodeInfo.getText(), accessibilityNodeInfo.getContentDescription())) {
            Set set = T2.a;
            if (T2.a(charSequence != null ? charSequence.toString() : null)) {
                qg1.N = true;
                return;
            }
        }
        int childCount = accessibilityNodeInfo.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            w(qg1, accessibilityNodeInfo.getChild(i2), i + 1);
        }
    }

    public static boolean x(char c) {
        return Character.isLetterOrDigit(c) || c == '_';
    }

    public static int z(int i, String str) {
        int length = str.length();
        if (i > length) {
            i = length;
        }
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            if (str.charAt(i3) == '\n') {
                i2++;
            }
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object G(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        C2989b71 c2989b71;
        Object obj;
        int i;
        if (cs instanceof C2989b71) {
            c2989b71 = (C2989b71) cs;
            int i2 = c2989b71.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2989b71.T = i2 - Integer.MIN_VALUE;
                obj = c2989b71.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2989b71.T;
                if (i != 0) {
                    LX2.c(obj);
                    c2989b71.Q = mayaAccessibilityService;
                    c2989b71.T = 1;
                    obj = mayaAccessibilityService.P(true, c2989b71);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mayaAccessibilityService = c2989b71.Q;
                    LX2.c(obj);
                }
                MayaAccessibilityService mayaAccessibilityService2 = mayaAccessibilityService;
                if (!((Boolean) obj).booleanValue()) {
                    return Boolean.TRUE;
                }
                float g = mayaAccessibilityService2.K().g() / 2.0f;
                float f = mayaAccessibilityService2.K().f();
                return Boolean.valueOf(mayaAccessibilityService2.S(g, f * 0.75f, g, f * 0.25f, 300L));
            }
        }
        c2989b71 = new C2989b71(this, cs);
        obj = c2989b71.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2989b71.T;
        if (i != 0) {
        }
        MayaAccessibilityService mayaAccessibilityService22 = mayaAccessibilityService;
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00fd -> B:11:0x0100). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Enum I(MayaAccessibilityService mayaAccessibilityService, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        C3239c71 c3239c71;
        C7562tO2 c7562tO2;
        int i;
        C3239c71 c3239c712;
        C7562tO2 c7562tO22;
        long currentTimeMillis;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        QG1 obj;
        MayaAccessibilityService mayaAccessibilityService2;
        MayaAccessibilityService mayaAccessibilityService3;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        long j;
        QG1 qg1;
        long currentTimeMillis2;
        Object obj2;
        if (cs instanceof C3239c71) {
            c3239c71 = (C3239c71) cs;
            int i2 = c3239c71.X;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3239c71.X = i2 - Integer.MIN_VALUE;
                c7562tO2 = this;
                Object obj3 = c3239c71.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3239c71.X;
                W61 w61 = W61.O;
                if (i != 0) {
                    LX2.c(obj3);
                    c3239c712 = c3239c71;
                    c7562tO22 = c7562tO2;
                    currentTimeMillis = System.currentTimeMillis() + 14000;
                    interfaceC0439Ef02 = interfaceC0439Ef0;
                    obj = new Object();
                    mayaAccessibilityService2 = mayaAccessibilityService;
                    currentTimeMillis2 = System.currentTimeMillis();
                    W61 w612 = W61.P;
                    if (currentTimeMillis2 >= currentTimeMillis) {
                    }
                } else if (i == 1) {
                    j = c3239c71.U;
                    qg1 = c3239c71.T;
                    interfaceC0439Ef03 = c3239c71.S;
                    mayaAccessibilityService3 = c3239c71.R;
                    c7562tO22 = c3239c71.Q;
                    LX2.c(obj3);
                    if (d(mayaAccessibilityService3)) {
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j2 = c3239c71.U;
                    QG1 qg12 = c3239c71.T;
                    InterfaceC0439Ef0 interfaceC0439Ef04 = c3239c71.S;
                    MayaAccessibilityService mayaAccessibilityService4 = c3239c71.R;
                    c7562tO22 = c3239c71.Q;
                    LX2.c(obj3);
                    mayaAccessibilityService2 = mayaAccessibilityService4;
                    c3239c712 = c3239c71;
                    interfaceC0439Ef02 = interfaceC0439Ef04;
                    currentTimeMillis = j2;
                    QG1 qg13 = qg12;
                    c7562tO22.getClass();
                    obj = qg13;
                    if (!d(mayaAccessibilityService2)) {
                        return qg13.N ? w61 : W61.N;
                    }
                    currentTimeMillis2 = System.currentTimeMillis();
                    W61 w6122 = W61.P;
                    if (currentTimeMillis2 >= currentTimeMillis) {
                        W5.c("YT ad had no skip button within 14000ms");
                        return obj.N ? w61 : w6122;
                    }
                    if (!((Boolean) interfaceC0439Ef02.a()).booleanValue()) {
                        return obj.N ? w61 : w6122;
                    }
                    Iterator it = mayaAccessibilityService2.i(P31.n0).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        if (((AccessibilityNodeInfo) obj2).isVisibleToUser()) {
                            break;
                        }
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
                    QG1 qg14 = obj;
                    if (accessibilityNodeInfo != null) {
                        qg14 = obj;
                        if (mayaAccessibilityService2.h(accessibilityNodeInfo)) {
                            obj.N = true;
                            W5.c("YT skipped an ad");
                            c3239c712.Q = c7562tO22;
                            c3239c712.R = mayaAccessibilityService2;
                            c3239c712.S = interfaceC0439Ef02;
                            c3239c712.T = obj;
                            c3239c712.U = currentTimeMillis;
                            c3239c712.X = 1;
                            if (AbstractC4040fJ2.d(700L, c3239c712) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            mayaAccessibilityService3 = mayaAccessibilityService2;
                            interfaceC0439Ef03 = interfaceC0439Ef02;
                            c3239c71 = c3239c712;
                            qg1 = obj;
                            j = currentTimeMillis;
                            if (d(mayaAccessibilityService3)) {
                                return w61;
                            }
                            mayaAccessibilityService2 = mayaAccessibilityService3;
                            QG1 qg15 = qg1;
                            c3239c712 = c3239c71;
                            interfaceC0439Ef02 = interfaceC0439Ef03;
                            currentTimeMillis = j;
                            qg14 = qg15;
                        }
                    }
                    c3239c712.Q = c7562tO22;
                    c3239c712.R = mayaAccessibilityService2;
                    c3239c712.S = interfaceC0439Ef02;
                    c3239c712.T = qg14;
                    c3239c712.U = currentTimeMillis;
                    c3239c712.X = 2;
                    qg13 = qg14;
                    if (AbstractC4040fJ2.d(700L, c3239c712) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7562tO22.getClass();
                    obj = qg13;
                    if (!d(mayaAccessibilityService2)) {
                    }
                    currentTimeMillis2 = System.currentTimeMillis();
                    W61 w61222 = W61.P;
                    if (currentTimeMillis2 >= currentTimeMillis) {
                    }
                }
            }
        }
        c7562tO2 = this;
        c3239c71 = new C3239c71(c7562tO2, cs);
        Object obj32 = c3239c71.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3239c71.X;
        W61 w613 = W61.O;
        if (i != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object N(CS cs) {
        C3490d71 c3490d71;
        int i;
        C7562tO2 c7562tO2;
        MayaAccessibilityService mayaAccessibilityService;
        C7562tO2 c7562tO22;
        MayaAccessibilityService mayaAccessibilityService2;
        C7562tO2 c7562tO23;
        AccessibilityNodeInfo accessibilityNodeInfo;
        if (cs instanceof C3490d71) {
            c3490d71 = (C3490d71) cs;
            int i2 = c3490d71.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3490d71.U = i2 - Integer.MIN_VALUE;
                Object obj = c3490d71.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3490d71.U;
                if (i != 0) {
                    LX2.c(obj);
                    C3707e c3707e = C3707e.a;
                    c3490d71.Q = this;
                    c3490d71.U = 1;
                    obj = C3707e.a.a(2500L, c3490d71);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7562tO2 = this;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                LX2.c(obj);
                                return Boolean.TRUE;
                            }
                            mayaAccessibilityService2 = c3490d71.R;
                            c7562tO23 = c3490d71.Q;
                            LX2.c(obj);
                            accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                            if (accessibilityNodeInfo == null && mayaAccessibilityService2.h(accessibilityNodeInfo)) {
                                c3490d71.Q = null;
                                c3490d71.R = null;
                                c3490d71.U = 4;
                                if (c7562tO23.u(mayaAccessibilityService2, c3490d71) == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                return Boolean.TRUE;
                            }
                            return Boolean.FALSE;
                        }
                        mayaAccessibilityService2 = c3490d71.R;
                        c7562tO22 = c3490d71.Q;
                        LX2.c(obj);
                        c3490d71.Q = c7562tO22;
                        c3490d71.R = mayaAccessibilityService2;
                        c3490d71.U = 3;
                        obj = c7562tO22.o(mayaAccessibilityService2, c3490d71);
                        if (obj != enumC7579tT) {
                            return enumC7579tT;
                        }
                        c7562tO23 = c7562tO22;
                        accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                        if (accessibilityNodeInfo == null) {
                            return Boolean.FALSE;
                        }
                        c3490d71.Q = null;
                        c3490d71.R = null;
                        c3490d71.U = 4;
                        if (c7562tO23.u(mayaAccessibilityService2, c3490d71) == enumC7579tT) {
                        }
                        return Boolean.TRUE;
                    }
                    c7562tO2 = c3490d71.Q;
                    LX2.c(obj);
                }
                mayaAccessibilityService = (MayaAccessibilityService) obj;
                if (mayaAccessibilityService != null) {
                    return Boolean.FALSE;
                }
                c3490d71.Q = c7562tO2;
                c3490d71.R = mayaAccessibilityService;
                c3490d71.U = 2;
                if (AbstractC4040fJ2.d(3000L, c3490d71) == enumC7579tT) {
                    return enumC7579tT;
                }
                c7562tO22 = c7562tO2;
                mayaAccessibilityService2 = mayaAccessibilityService;
                c3490d71.Q = c7562tO22;
                c3490d71.R = mayaAccessibilityService2;
                c3490d71.U = 3;
                obj = c7562tO22.o(mayaAccessibilityService2, c3490d71);
                if (obj != enumC7579tT) {
                }
            }
        }
        c3490d71 = new C3490d71(this, cs);
        Object obj2 = c3490d71.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3490d71.U;
        if (i != 0) {
        }
        mayaAccessibilityService = (MayaAccessibilityService) obj2;
        if (mayaAccessibilityService != null) {
        }
    }

    @Override // defpackage.InterfaceC1360Nb2
    public void a(C1256Mb2 c1256Mb2) {
        c1256Mb2.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object c(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        X61 x61;
        int i;
        C7562tO2 c7562tO2;
        if (cs instanceof X61) {
            x61 = (X61) cs;
            int i2 = x61.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x61.U = i2 - Integer.MIN_VALUE;
                Object obj = x61.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = x61.U;
                if (i != 0) {
                    LX2.c(obj);
                    x61.Q = this;
                    x61.R = mayaAccessibilityService;
                    x61.U = 1;
                    if (AbstractC4040fJ2.d(1400L, x61) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7562tO2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mayaAccessibilityService = x61.R;
                    c7562tO2 = x61.Q;
                    LX2.c(obj);
                }
                c7562tO2.getClass();
                return Boolean.valueOf(d(mayaAccessibilityService));
            }
        }
        x61 = new X61(this, cs);
        Object obj2 = x61.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = x61.U;
        if (i != 0) {
        }
        c7562tO2.getClass();
        return Boolean.valueOf(d(mayaAccessibilityService));
    }

    @Override // defpackage.InterfaceC2469Xt
    public byte[] copyFrom(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override // defpackage.InterfaceC4486h52
    public boolean f(Object obj, Object obj2) {
        return TX2.b(obj, obj2);
    }

    @Override // defpackage.InterfaceC1360Nb2
    public boolean g(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.TD1
    public Object get() {
        List list = NO1.P;
        return 4;
    }

    @Override // defpackage.InterfaceC1853Rv
    public void h(IOException iOException) {
        iOException.getMessage();
    }

    @Override // defpackage.InterfaceC2421Xh
    public void i(PW pw, int i, int[] iArr, HD0 hd0, int[] iArr2) {
        if (hd0 == HD0.N) {
            AbstractC3385ci.b(iArr, iArr2, false);
        } else {
            AbstractC3385ci.c(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.InterfaceC1853Rv
    public void l(JK1 jk1) {
        PZ2.s(jk1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0030  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b9 -> B:13:0x003f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object o(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        Y61 y61;
        int i;
        MayaAccessibilityService mayaAccessibilityService2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i2;
        int i3;
        MayaAccessibilityService mayaAccessibilityService3;
        int i4;
        if (cs instanceof Y61) {
            y61 = (Y61) cs;
            int i5 = y61.V;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                y61.V = i5 - Integer.MIN_VALUE;
                Y61 y612 = y61;
                Object obj = y612.T;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = y612.V;
                C7562tO2 c7562tO2 = T;
                if (i != 0) {
                    LX2.c(obj);
                    C1477Of c1477Of = new C1477Of(mayaAccessibilityService, 4);
                    y612.Q = mayaAccessibilityService;
                    y612.V = 1;
                    MayaAccessibilityService mayaAccessibilityService4 = MayaAccessibilityService.U;
                    obj = mayaAccessibilityService.a0(8000L, 250L, c1477Of, y612);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    mayaAccessibilityService2 = mayaAccessibilityService;
                } else if (i == 1) {
                    mayaAccessibilityService2 = y612.Q;
                    LX2.c(obj);
                } else if (i == 2) {
                    i4 = y612.S;
                    i3 = y612.R;
                    mayaAccessibilityService3 = y612.Q;
                    LX2.c(obj);
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i4 = y612.S;
                    i3 = y612.R;
                    mayaAccessibilityService3 = y612.Q;
                    LX2.c(obj);
                    int i6 = i4;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    AccessibilityNodeInfo p = p(mayaAccessibilityService2);
                    if (p == null) {
                        return p;
                    }
                    i2 = i6 + 1;
                    if (i2 < i3) {
                        return null;
                    }
                    File file = W5.a;
                    AbstractC8195vw.u("YT nothing playable above the fold — scrolling (", i2 + 1, ")");
                    y612.Q = mayaAccessibilityService2;
                    y612.R = i3;
                    y612.S = i2;
                    y612.V = 2;
                    Object G = c7562tO2.G(mayaAccessibilityService2, y612);
                    if (G == enumC7579tT) {
                        return enumC7579tT;
                    }
                    MayaAccessibilityService mayaAccessibilityService5 = mayaAccessibilityService2;
                    i4 = i2;
                    obj = G;
                    mayaAccessibilityService3 = mayaAccessibilityService5;
                    if (((Boolean) obj).booleanValue()) {
                        return null;
                    }
                    y612.Q = mayaAccessibilityService3;
                    y612.R = i3;
                    y612.S = i4;
                    y612.V = 3;
                    if (AbstractC4040fJ2.d(1200L, y612) == enumC7579tT) {
                        return enumC7579tT;
                    }
                    int i62 = i4;
                    mayaAccessibilityService2 = mayaAccessibilityService3;
                    AccessibilityNodeInfo p2 = p(mayaAccessibilityService2);
                    if (p2 == null) {
                    }
                }
                accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (accessibilityNodeInfo == null) {
                    return accessibilityNodeInfo;
                }
                i2 = 0;
                i3 = 2;
                if (i2 < i3) {
                }
            }
        }
        y61 = new Y61(this, cs);
        Y61 y6122 = y61;
        Object obj2 = y6122.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = y6122.V;
        C7562tO2 c7562tO22 = T;
        if (i != 0) {
        }
        accessibilityNodeInfo = (AccessibilityNodeInfo) obj2;
        if (accessibilityNodeInfo == null) {
        }
    }

    public C2876ag q(Context context) {
        C2876ag c2876ag = C2876ag.j;
        if (c2876ag == null) {
            synchronized (this) {
                c2876ag = C2876ag.j;
                if (c2876ag == null) {
                    c2876ag = new C2876ag(context.getApplicationContext());
                    C2876ag.j = c2876ag;
                }
            }
        }
        return c2876ag;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object, tQ] */
    public C7567tQ r(Context context) {
        C7567tQ c7567tQ = C7567tQ.g;
        if (c7567tQ == null) {
            synchronized (this) {
                C7567tQ c7567tQ2 = C7567tQ.g;
                c7567tQ = c7567tQ2;
                if (c7567tQ2 == null) {
                    Context applicationContext = context.getApplicationContext();
                    ?? obj = new Object();
                    Context applicationContext2 = applicationContext.getApplicationContext();
                    obj.b = applicationContext2;
                    obj.c = new File(applicationContext2.getFilesDir(), "intimacy_consent.json");
                    obj.d = new Object();
                    C7567tQ.g = obj;
                    c7567tQ = obj;
                }
            }
        }
        return c7567tQ;
    }

    public C3572dS s(Context context) {
        C3572dS c3572dS = C3572dS.i;
        if (c3572dS == null) {
            synchronized (this) {
                c3572dS = C3572dS.i;
                if (c3572dS == null) {
                    c3572dS = new C3572dS(context.getApplicationContext());
                    C3572dS.i = c3572dS;
                }
            }
        }
        return c3572dS;
    }

    public String toString() {
        switch (this.N) {
            case TYPE_UINT32_VALUE:
                return "StructuralEqualityPolicy";
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "Arrangement#Start";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object u(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        C2738a71 c2738a71;
        Object obj;
        int i;
        C7562tO2 c7562tO2;
        if (cs instanceof C2738a71) {
            c2738a71 = (C2738a71) cs;
            int i2 = c2738a71.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2738a71.U = i2 - Integer.MIN_VALUE;
                obj = c2738a71.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2738a71.U;
                if (i != 0) {
                    LX2.c(obj);
                    c2738a71.Q = this;
                    c2738a71.R = mayaAccessibilityService;
                    c2738a71.U = 1;
                    obj = c(mayaAccessibilityService, c2738a71);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c7562tO2 = this;
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            LX2.c(obj);
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mayaAccessibilityService = c2738a71.R;
                    c7562tO2 = c2738a71.Q;
                    LX2.c(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    return W61.N;
                }
                W5.c("YT pre-roll ad detected");
                c2738a71.Q = null;
                c2738a71.R = null;
                c2738a71.U = 2;
                obj = c7562tO2.I(mayaAccessibilityService, C7294sK0.m0, c2738a71);
                return obj == enumC7579tT ? enumC7579tT : obj;
            }
        }
        c2738a71 = new C2738a71(this, cs);
        obj = c2738a71.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2738a71.U;
        if (i != 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:23:0x0070. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0076 A[FALL_THROUGH, PHI: r6
      0x0076: PHI (r6v2 boolean) = (r6v1 boolean), (r6v3 boolean) binds: [B:23:0x0070, B:24:0x0075] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object y(CS cs, Context context, String str) {
        C0638Gd c0638Gd;
        EnumC7579tT enumC7579tT;
        int i;
        int i2;
        C7562tO2 c7562tO2;
        String k;
        Object rk1;
        InterfaceC0534Fd interfaceC0534Fd;
        C0589Fq2 c0589Fq2;
        if (cs instanceof C0638Gd) {
            c0638Gd = (C0638Gd) cs;
            int i3 = c0638Gd.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c0638Gd.W = i3 - Integer.MIN_VALUE;
                Object obj = c0638Gd.U;
                enumC7579tT = EnumC7579tT.N;
                i = c0638Gd.W;
                if (i != 0) {
                    LX2.c(obj);
                    i2 = 0;
                    c7562tO2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i4 = c0638Gd.T;
                    str = c0638Gd.S;
                    Context context2 = c0638Gd.R;
                    c7562tO2 = c0638Gd.Q;
                    LX2.c(obj);
                    i2 = i4;
                    context = context2;
                }
                do {
                    k = i2 != 0 ? str : AbstractC4244g8.k(str, i2 + 1, ", ask ");
                    try {
                        c7562tO2.getClass();
                        rk1 = A(context, k);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    if (rk1 instanceof RK1) {
                        rk1 = null;
                    }
                    interfaceC0534Fd = (InterfaceC0534Fd) rk1;
                    c0589Fq2 = C0589Fq2.a;
                    if (interfaceC0534Fd == null && (interfaceC0534Fd instanceof C0326Dd)) {
                        boolean z = true;
                        switch (((C0326Dd) interfaceC0534Fd).a) {
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                                z = false;
                            case 1:
                            case 12:
                            case TYPE_UINT32_VALUE:
                            case TYPE_ENUM_VALUE:
                            case 15:
                                if (z && i2 < 16) {
                                    i2++;
                                    c0638Gd.Q = c7562tO2;
                                    c0638Gd.R = context;
                                    c0638Gd.S = str;
                                    c0638Gd.T = i2;
                                    c0638Gd.W = 1;
                                    break;
                                }
                                break;
                            default:
                                throw null;
                        }
                    }
                    return c0589Fq2;
                } while (AbstractC4040fJ2.d(900000L, c0638Gd) != enumC7579tT);
                return enumC7579tT;
            }
        }
        c0638Gd = new C0638Gd(this, cs);
        Object obj2 = c0638Gd.U;
        enumC7579tT = EnumC7579tT.N;
        i = c0638Gd.W;
        if (i != 0) {
        }
        do {
            if (i2 != 0) {
            }
            c7562tO2.getClass();
            rk1 = A(context, k);
            if (rk1 instanceof RK1) {
            }
            interfaceC0534Fd = (InterfaceC0534Fd) rk1;
            c0589Fq2 = C0589Fq2.a;
            if (interfaceC0534Fd == null) {
                return c0589Fq2;
            }
            boolean z2 = true;
            switch (((C0326Dd) interfaceC0534Fd).a) {
            }
        } while (AbstractC4040fJ2.d(900000L, c0638Gd) != enumC7579tT);
        return enumC7579tT;
    }
}
