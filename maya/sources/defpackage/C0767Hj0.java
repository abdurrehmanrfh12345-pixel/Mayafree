package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.graphics.Rect;
import android.util.Base64;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.agentic.HunterSttNative;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: Hj0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0767Hj0 implements InterfaceC6184nt, InterfaceC0195Bw0, GM1, OT, InterfaceC0685Go2, InterfaceC0015Ad0, InterfaceC2421Xh, InterfaceC8199vx, InterfaceC5352kY1, KR {
    public static C0767Hj0 O = null;
    public static volatile boolean X = false;
    public static long Y = 0;
    public static String Z = "";
    public static AbstractC1399Nl1 a0 = null;
    public static GE2 b0 = null;
    public static String c0 = "";
    public static AbstractC1399Nl1 d0;
    public final /* synthetic */ int N;
    public static final C0767Hj0 P = new C0767Hj0(1);
    public static final C0767Hj0 Q = new C0767Hj0(2);
    public static final int[] R = {0, 125, 250, 375, 500, 625, 750, 875, 1000};
    public static final C0767Hj0 S = new C0767Hj0(4);
    public static final C0767Hj0 T = new C0767Hj0(5);
    public static final QW U = new QW(1.0f, 1.0f);
    public static final C0767Hj0 V = new C0767Hj0(6);
    public static final C0767Hj0 W = new C0767Hj0(7);
    public static final C0767Hj0 e0 = new C0767Hj0(8);
    public static final C0767Hj0 f0 = new C0767Hj0(9);
    public static final C0767Hj0 g0 = new C0767Hj0(10);
    public static final C0767Hj0 h0 = new C0767Hj0(11);
    public static final C0767Hj0 i0 = new C0767Hj0(12);
    public static final C0767Hj0 j0 = new C0767Hj0(13);
    public static final C0767Hj0 k0 = new C0767Hj0(15);
    public static final C6773qE2 l0 = new Object();
    public static final /* synthetic */ C0767Hj0 m0 = new C0767Hj0(17);

    public /* synthetic */ C0767Hj0(int i) {
        this.N = i;
    }

    public static String A(double d) {
        return String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(d)}, 1));
    }

    public static EnumC7155rm B(String str) {
        Object obj;
        C2980b50 c2980b50 = EnumC7155rm.J0;
        C2957b0 j = AbstractC3637di0.j(c2980b50, c2980b50);
        while (true) {
            if (!j.hasNext()) {
                obj = null;
                break;
            }
            obj = j.next();
            if (TX2.b(((EnumC7155rm) obj).N, str)) {
                break;
            }
        }
        return (EnumC7155rm) obj;
    }

    public static String H(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        String concat = "/data/data/com.termux/files/home".concat("/.maya/jobs");
        sb.append("export MAYA_RUN=" + str + " PYTHONUNBUFFERED=1 MAYA_WAKE=1\n");
        sb.append("mkdir -p \"" + concat + "\" 2>/dev/null\n");
        sb.append("find \"" + concat + "\" -name '*.log' -mtime +2 -delete 2>/dev/null\n");
        sb.append("{ echo $$ > \"" + AbstractC5894mj.n(new StringBuilder("${TMPDIR:-"), "/data/data/com.termux/files/usr", "/tmp}/maya-run-", str, ".pid") + "\"; } 2>/dev/null\n");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("/data/data/com.termux/files/home");
        sb.append("exec > \"" + AbstractC5894mj.k("/.maya/jobs/", str, ".log", sb2) + "\" 2>&1 < /dev/null\n");
        sb.append("__maya_sleep() { unset MAYA_WAKE; for __p in /proc/[0-9]*; do [ \"$__p\" = \"/proc/$$\" ] && continue; grep -qsz -x \"MAYA_WAKE=1\" \"$__p/environ\" && return 0; done; command -v termux-wake-unlock > /dev/null 2>&1 && termux-wake-unlock > /dev/null 2>&1; }\ntrap __maya_sleep EXIT\ncommand -v termux-wake-lock > /dev/null 2>&1 && termux-wake-lock > /dev/null 2>&1\n");
        C9142zi2 c9142zi2 = C9142zi2.a;
        sb.append(C9142zi2.b(str2));
        sb.append("\n__maya_rc=$?\nwait\nexit $__maya_rc\n");
        return sb.toString();
    }

    public static long I(float f, long j, long j2) {
        return HO2.a(((C7891ui1.e(j2) - C7891ui1.e(j)) * f) + C7891ui1.e(j), ((C7891ui1.f(j2) - C7891ui1.f(j)) * f) + C7891ui1.f(j));
    }

    public static InterfaceC2639Zj1 J(InterfaceC2639Zj1 interfaceC2639Zj1, boolean z) {
        if (!z || !(interfaceC2639Zj1 instanceof C2431Xj1)) {
            return interfaceC2639Zj1;
        }
        C2431Xj1 c2431Xj1 = (C2431Xj1) interfaceC2639Zj1;
        double d = c2431Xj1.a;
        return d <= 2.0d ? new C2535Yj1(d, c2431Xj1.b, c2431Xj1.c, true) : interfaceC2639Zj1;
    }

    public static O7 K(C0767Hj0 c0767Hj0, X7 x7, String str, int i, boolean z, int i2, boolean z2, long j, InterfaceC0543Ff0 interfaceC0543Ff0, int i3) {
        boolean z3 = (i3 & 8) != 0 ? false : z;
        int i4 = (i3 & 16) != 0 ? 2 : i2;
        boolean z4 = (i3 & 32) != 0 ? false : z2;
        long j2 = (i3 & 64) != 0 ? 0L : j;
        c0767Hj0.getClass();
        if (x7.b()) {
            return new O7(C1543Ov1.f(), "", str, z3, 0, false, C1543Ov1.a, Collections.singletonMap("X-Maya-Purpose", AbstractC1815Rl1.c(i)), j2, interfaceC0543Ff0, 48);
        }
        return new O7(x7.a.b, x7.b, str, z3, i4, z4, null, null, j2, interfaceC0543Ff0, 192);
    }

    public static InterfaceC2639Zj1 M(int i, Context context, String str, String str2) {
        C2223Vj1 R2 = R(context, str);
        long currentTimeMillis = System.currentTimeMillis();
        if (R2 == null || !TX2.b(R2.a, str2)) {
            return null;
        }
        boolean z = R2.c;
        if (!z && currentTimeMillis - R2.f > 86400000) {
            return null;
        }
        if (z) {
            double d = R2.d;
            if (d <= 0.55d) {
                return z ? new C2535Yj1(d, R2.e, R2.g, 8) : new C2431Xj1(d, R2.e, R2.g);
            }
        }
        if (R2.b == i) {
            return new C2431Xj1(R2.d, R2.e, R2.g);
        }
        return null;
    }

    public static void N(Context context, String str, String str2, InterfaceC2639Zj1 interfaceC2639Zj1) {
        C2223Vj1 c2223Vj1;
        if (interfaceC2639Zj1 instanceof C2535Yj1) {
            C2535Yj1 c2535Yj1 = (C2535Yj1) interfaceC2639Zj1;
            c2223Vj1 = new C2223Vj1(str2, p(), true, c2535Yj1.a, c2535Yj1.b, System.currentTimeMillis(), c2535Yj1.c);
        } else if (!(interfaceC2639Zj1 instanceof C2431Xj1)) {
            if (!(interfaceC2639Zj1 instanceof C2327Wj1)) {
                throw new RuntimeException();
            }
            return;
        } else {
            C2431Xj1 c2431Xj1 = (C2431Xj1) interfaceC2639Zj1;
            c2223Vj1 = new C2223Vj1(str2, p(), false, c2431Xj1.a, c2431Xj1.b, System.currentTimeMillis(), c2431Xj1.c);
        }
        AbstractC8195vw.e(0, context, "ondevice_voice").putString(AbstractC5894mj.s("speed.", str), c2223Vj1.a + "|" + c2223Vj1.b + "|" + (c2223Vj1.c ? 1 : 0) + "|" + Math.round(c2223Vj1.d * 1000.0d) + "|" + c2223Vj1.e + "|" + c2223Vj1.f + "|" + c2223Vj1.g + "|" + c2223Vj1.h).apply();
    }

    public static InterfaceC2639Zj1 O(Context context, String str, String str2) {
        Object rk1;
        InterfaceC2639Zj1 M = M(p(), context, str, str2);
        if (M == null) {
            return null;
        }
        try {
            rk1 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0).getBoolean("voice_low_ram", false));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return J(M, ((Boolean) rk1).booleanValue());
    }

    public static C2223Vj1 R(Context context, String str) {
        boolean z;
        String str2;
        Long l;
        String string = context.getApplicationContext().getSharedPreferences("ondevice_voice", 0).getString("speed.".concat(str), null);
        if (string == null) {
            return null;
        }
        List d02 = AbstractC1564Pa2.d0(string, new char[]{'|'}, 0, 6);
        if (d02.size() < 6 || ((CharSequence) d02.get(0)).length() == 0) {
            return null;
        }
        String str3 = (String) d02.get(0);
        Integer k = AbstractC2292Wa2.k(10, (String) d02.get(1));
        if (k == null) {
            return null;
        }
        int intValue = k.intValue();
        String str4 = (String) d02.get(2);
        if (TX2.b(str4, "1")) {
            z = true;
        } else {
            if (!TX2.b(str4, "0")) {
                return null;
            }
            z = false;
        }
        if (AbstractC2292Wa2.l((String) d02.get(3)) == null) {
            return null;
        }
        double longValue = r0.longValue() / 1000.0d;
        Long l2 = AbstractC2292Wa2.l((String) d02.get(4));
        if (l2 == null) {
            return null;
        }
        long longValue2 = l2.longValue();
        Long l3 = AbstractC2292Wa2.l((String) d02.get(5));
        if (l3 == null) {
            return null;
        }
        long longValue3 = l3.longValue();
        String str5 = (String) SK.N(6, d02);
        long longValue4 = (str5 == null || (l = AbstractC2292Wa2.l(str5)) == null) ? -1L : l.longValue();
        String str6 = (String) SK.N(7, d02);
        if (str6 != null) {
            String str7 = str6.length() > 0 ? str6 : null;
            if (str7 != null) {
                str2 = str7;
                return new C2223Vj1(str3, intValue, z, longValue, longValue2, longValue3, longValue4, str2);
            }
        }
        str2 = "check";
        return new C2223Vj1(str3, intValue, z, longValue, longValue2, longValue3, longValue4, str2);
    }

    public static boolean S(Context context) {
        C3233c6 e = OR2.e(context);
        if (!e.a) {
            return false;
        }
        Set set = AbstractC1508Om2.a;
        if (AbstractC1508Om2.a((EnumC2336Wl2) C4536hI0.w.r(context).p.N.getValue(), EnumC8263wC1.Q)) {
            return TX2.b(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(e.b).toString(), '/'), "maya-plan://agentic") || IW1.g.d(context).s();
        }
        return false;
    }

    public static EnumC2732a6 T(AbstractC3925er2 abstractC3925er2) {
        boolean equals = abstractC3925er2.equals(C2923ar2.a);
        EnumC2732a6 enumC2732a6 = EnumC2732a6.T;
        if (equals) {
            return enumC2732a6;
        }
        if (abstractC3925er2 instanceof C3674dr2) {
            return EnumC2732a6.W;
        }
        if (!(abstractC3925er2 instanceof C3174br2)) {
            if (abstractC3925er2 instanceof C3424cr2) {
                return enumC2732a6;
            }
            throw new RuntimeException();
        }
        int C = AbstractC8195vw.C(((C3174br2) abstractC3925er2).a);
        if (C == 0) {
            return EnumC2732a6.U;
        }
        if (C == 1) {
            return EnumC2732a6.V;
        }
        if (C == 2) {
            return EnumC2732a6.X;
        }
        if (C == 3) {
            return EnumC2732a6.Y;
        }
        if (C == 4) {
            return EnumC2732a6.a0;
        }
        if (C == 5) {
            return EnumC2732a6.Z;
        }
        throw new RuntimeException();
    }

    public static final AbstractBinderC3825eS2 V(PackageInfo packageInfo, AbstractBinderC3825eS2... abstractBinderC3825eS2Arr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        BinderC7332sT2 binderC7332sT2 = new BinderC7332sT2(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < abstractBinderC3825eS2Arr.length; i++) {
            if (abstractBinderC3825eS2Arr[i].equals(binderC7332sT2)) {
                return abstractBinderC3825eS2Arr[i];
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean W(PackageInfo packageInfo) {
        PackageInfo packageInfo2;
        boolean z;
        if (packageInfo == null) {
            packageInfo2 = null;
        } else {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
                packageInfo2 = packageInfo;
                if (packageInfo != null && packageInfo2.signatures != null) {
                    if ((!z ? V(packageInfo2, AbstractC8590xV2.a) : V(packageInfo2, AbstractC8590xV2.a[0])) == null) {
                        return true;
                    }
                }
                return false;
            }
            packageInfo2 = packageInfo;
        }
        z = true;
        if (packageInfo != null) {
            if ((!z ? V(packageInfo2, AbstractC8590xV2.a) : V(packageInfo2, AbstractC8590xV2.a[0])) == null) {
            }
        }
        return false;
    }

    public static int p() {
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

    public static long q(float f, List list) {
        float f2 = 1 - f;
        float f3 = 3 * f2;
        return C7891ui1.i(C7891ui1.i(C7891ui1.i(C7891ui1.j(f2 * f2 * f2, ((C7891ui1) list.get(0)).a), C7891ui1.j(f2 * f3 * f, ((C7891ui1) list.get(1)).a)), C7891ui1.j(f3 * f * f, ((C7891ui1) list.get(2)).a)), C7891ui1.j(f * f * f, ((C7891ui1) list.get(3)).a));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(38:1|(1:3)(1:222)|4|(1:6)|7|(3:9|(1:11)(1:220)|(30:13|14|(1:16)(1:219)|17|18|19|20|(1:22)|23|(1:25)|26|(2:211|(1:(1:214)))|30|31|(1:33)(1:210)|34|(11:36|(3:38|(1:46)(1:42)|(1:44))|47|48|(1:50)(1:208)|51|(1:53)|54|(3:180|(4:183|(2:185|(2:187|(2:189|(2:203|(1:205))(3:195|(1:202)|201))))(1:207)|206|(0))|182)(1:58)|59|(2:61|62)(1:(2:65|66)(2:67|(2:73|(2:79|(2:81|82)(2:83|(2:91|(2:93|94)(3:95|(1:97)(2:169|(1:171)(2:172|(2:174|175)(2:176|177)))|(2:99|100)(1:(2:102|103)(2:(4:105|(4:111|(1:113)(1:152)|(2:115|(1:117))(2:118|(1:120)(2:121|(1:123)(2:124|(1:126)(2:127|(1:129)(2:130|(1:132)(2:133|(1:135)(2:136|(1:138)(2:139|(1:141)(3:142|(1:144)(1:151)|(1:146)(2:147|(2:149|150)))))))))))|(2:109|110))|107|(0))|(2:154|155)(4:156|(1:158)(2:161|(4:163|(1:165)|166|167)(1:168))|159|160)))))(2:89|90)))(2:77|78))(2:71|72))))|209|48|(0)(0)|51|(0)|54|(1:56)|178|180|(0)|182|59|(0)(0)))|221|14|(0)(0)|17|18|19|20|(0)|23|(0)|26|(1:28)|211|(0)|30|31|(0)(0)|34|(0)|209|48|(0)(0)|51|(0)|54|(0)|178|180|(0)|182|59|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x00a0, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r3) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0068, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x0069, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d9, code lost:
    
        if (r0 != false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static AbstractC2983b6 s(int i, Context context, boolean z) {
        String str;
        Object rk1;
        String str2;
        C7266sD0 g;
        String str3;
        String str4;
        boolean z2;
        String str5;
        String E;
        String str6;
        IX2 ix2;
        C1942Sr0 d;
        Object obj;
        boolean z3;
        String str7;
        String str8;
        C0920Iv1 c0920Iv1;
        String str9;
        Z5 z5;
        boolean z4 = (i & 2) != 0 ? true : z;
        long currentTimeMillis = System.currentTimeMillis();
        IW1 d2 = IW1.g.d(context);
        C3233c6 e = OR2.e(context);
        AbstractC3925er2 abstractC3925er2 = (AbstractC3925er2) C5496l8.c.getValue();
        C1543Ov1 c1543Ov1 = C1543Ov1.a;
        if (C1543Ov1.d == null) {
            C1543Ov1.d = context.getApplicationContext();
        }
        if (AbstractC2396Xa2.p(e.c)) {
            C0142Bj d3 = OR2.d(context);
            String str10 = d3 != null ? d3.a : null;
            if (str10 != null) {
                str = str10;
                IX2 N = C8356wZ2.N(context, abstractC3925er2);
                String E2 = d2.E("hunter_tts_api_key");
                String str11 = E2 != null ? "" : E2;
                Object obj2 = C6425oq2.a;
                rk1 = C6425oq2.g(context).getString("conversation_language", null);
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                str2 = (String) rk1;
                UU1 uu1 = IW1.g;
                if (str2 == null) {
                    str2 = "hinglish";
                }
                uu1.getClass();
                g = UU1.g(str2);
                str3 = g.c;
                str4 = g.g;
                if (str4 != null || AbstractC2396Xa2.p(str4)) {
                    str4 = "hi-IN";
                    if (!g.e) {
                        if (str3 != null) {
                        }
                    }
                }
                str3 = str4;
                if (AbstractC6177nr0.g(!str3.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : TK.m(str3, "en-IN"))) {
                    if (!X) {
                        boolean z6 = HunterSttNative.INSTANCE.getAvailable() && C3923er0.o.g(context);
                        if (z6) {
                            X = true;
                        }
                    }
                    z2 = true;
                    Set set = AbstractC1508Om2.a;
                    C2566Yr0 c2566Yr0 = C4536hI0.w;
                    boolean a = AbstractC1508Om2.a((EnumC2336Wl2) c2566Yr0.r(context).p.N.getValue(), EnumC8263wC1.Q);
                    boolean z7 = currentTimeMillis < B7.d.b;
                    C1080Kj1 c1080Kj1 = C1080Kj1.a;
                    str5 = e.h;
                    boolean a2 = AbstractC1508Om2.a((EnumC2336Wl2) c2566Yr0.r(context).p.N.getValue(), EnumC8263wC1.R);
                    E = d2.E("hunter_tts_api_key");
                    if (E == null) {
                        E = "";
                    }
                    boolean z8 = !AbstractC2396Xa2.p(E);
                    EnumC2046Tr0 f = C1080Kj1.f(currentTimeMillis, context, e.b);
                    if ((!str5.equals("hunter_local") || str5.equals("hunter")) && C1080Kj1.b) {
                        str6 = "";
                        ix2 = N;
                        d = C1080Kj1.d(context, str5, a2, z8, false, f, 48);
                        if (d.c instanceof C0668Gk1) {
                            String str12 = d.a;
                            if (str12.equals("hunter_local")) {
                                obj = "hunter";
                            } else {
                                obj = "hunter";
                                if (!str12.equals(obj)) {
                                    z3 = false;
                                    if (z3) {
                                        if (HU2.c(d).a == EnumC2254Vr0.N && (HU2.a(d) || d.i)) {
                                            C5654ll1 e2 = C1080Kj1.e(context);
                                            if (e2 == null || (c0920Iv1 = e2.a) == null || (str7 = c0920Iv1.a) == null) {
                                                C0048Al1 c0048Al1 = C0048Al1.a;
                                                str7 = C0048Al1.g().a;
                                            }
                                            str8 = str7;
                                        } else if (str12.equals(obj)) {
                                            boolean z9 = d.h;
                                        }
                                    }
                                }
                            }
                            z3 = true;
                            if (z3) {
                            }
                        }
                        str8 = str6;
                    } else {
                        ix2 = N;
                        str8 = "";
                        str6 = str8;
                    }
                    C1543Ov1 c1543Ov12 = C1543Ov1.a;
                    AbstractC6829qS2 h = C1543Ov1.h();
                    boolean z10 = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).getBoolean("ultra_granted", false);
                    if (!e.a) {
                        return Y5.a;
                    }
                    if (!a) {
                        return new X5(EnumC2732a6.P);
                    }
                    if ((abstractC3925er2 instanceof C3174br2) && AbstractC2628Zg2.f(((C3174br2) abstractC3925er2).a)) {
                        return new X5(T(abstractC3925er2));
                    }
                    String str13 = e.b;
                    boolean b = TX2.b(AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str13).toString(), '/'), "maya-plan://agentic");
                    if (!b && (ix2 instanceof Lr)) {
                        return new X5(EnumC2732a6.N);
                    }
                    boolean p = AbstractC2396Xa2.p(str13);
                    EnumC2732a6 enumC2732a6 = EnumC2732a6.O;
                    if (p) {
                        return new X5(enumC2732a6);
                    }
                    String str14 = e.c;
                    if (!b && AbstractC2396Xa2.p(str14) && !AbstractC2514Ye0.c(str13)) {
                        return new X5(enumC2732a6);
                    }
                    if (!(abstractC3925er2 instanceof C3424cr2)) {
                        return new X5(T(abstractC3925er2));
                    }
                    EnumC2732a6 enumC2732a62 = EnumC2732a6.T;
                    if (b) {
                        str9 = str6;
                    } else {
                        if (!(ix2 instanceof C1317Mr)) {
                            return ix2 instanceof C1110Kr ? new X5(EnumC2732a6.b0) : new X5(enumC2732a62);
                        }
                        str9 = ((C1317Mr) ix2).b;
                    }
                    if (!z4) {
                        return new X5(EnumC2732a6.R);
                    }
                    if (!z2) {
                        return new X5(EnumC2732a6.S);
                    }
                    if (b) {
                        if (!h.equals(C1855Rv1.b)) {
                            if (h instanceof C2167Uv1 ? true : h instanceof C2271Vv1) {
                                if (h.f(currentTimeMillis)) {
                                    enumC2732a62 = EnumC2732a6.c0;
                                }
                            } else if (h.equals(C1855Rv1.d)) {
                                enumC2732a62 = EnumC2732a6.d0;
                            } else if (h instanceof C2063Tv1) {
                                enumC2732a62 = EnumC2732a6.e0;
                            } else if (h.equals(C1855Rv1.g)) {
                                enumC2732a62 = EnumC2732a6.f0;
                            } else if (h instanceof C2375Wv1) {
                                enumC2732a62 = EnumC2732a6.U;
                            } else if (h instanceof C2583Yv1) {
                                enumC2732a62 = EnumC2732a6.V;
                            } else if (h.equals(C1855Rv1.f)) {
                                enumC2732a62 = EnumC2732a6.X;
                            } else if (h.equals(C1855Rv1.c)) {
                                enumC2732a62 = EnumC2732a6.Y;
                            } else if (h instanceof C2479Xv1) {
                                enumC2732a62 = EnumC2732a6.Z;
                            } else {
                                if (h instanceof C1959Sv1 ? true : h instanceof C2687Zv1) {
                                    enumC2732a62 = EnumC2732a6.W;
                                } else if (!h.equals(C1855Rv1.e)) {
                                    throw new RuntimeException();
                                }
                            }
                            if (enumC2732a62 != null) {
                                return new X5(enumC2732a62);
                            }
                        }
                        enumC2732a62 = null;
                        if (enumC2732a62 != null) {
                        }
                    }
                    if (z7) {
                        return new X5(EnumC2732a6.Q);
                    }
                    W7 w7 = ((C3424cr2) abstractC3925er2).a.a;
                    if (b) {
                        z5 = new Z5(new X7(C3233c6.a(e, "deepseek-flash", str6, 16315), str9, w7, str11, false, str8, z10, 160));
                    } else {
                        if (AbstractC2396Xa2.p(str14)) {
                            if (AbstractC2396Xa2.p(str)) {
                                str = "openrouter/free";
                            }
                            return new Z5(new X7(C3233c6.a(e, str, null, 16379), str9, w7, str11, true, str8, z10, 128));
                        }
                        z5 = new Z5(new X7(e, str9, w7, str11, false, str8, z10, 160));
                    }
                    return z5;
                }
                z2 = false;
                Set set2 = AbstractC1508Om2.a;
                C2566Yr0 c2566Yr02 = C4536hI0.w;
                boolean a3 = AbstractC1508Om2.a((EnumC2336Wl2) c2566Yr02.r(context).p.N.getValue(), EnumC8263wC1.Q);
                if (currentTimeMillis < B7.d.b) {
                }
                C1080Kj1 c1080Kj12 = C1080Kj1.a;
                str5 = e.h;
                boolean a22 = AbstractC1508Om2.a((EnumC2336Wl2) c2566Yr02.r(context).p.N.getValue(), EnumC8263wC1.R);
                E = d2.E("hunter_tts_api_key");
                if (E == null) {
                }
                boolean z82 = !AbstractC2396Xa2.p(E);
                EnumC2046Tr0 f2 = C1080Kj1.f(currentTimeMillis, context, e.b);
                if (str5.equals("hunter_local")) {
                }
                str6 = "";
                ix2 = N;
                d = C1080Kj1.d(context, str5, a22, z82, false, f2, 48);
                if (d.c instanceof C0668Gk1) {
                }
                str8 = str6;
                C1543Ov1 c1543Ov122 = C1543Ov1.a;
                AbstractC6829qS2 h2 = C1543Ov1.h();
                boolean z102 = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).getBoolean("ultra_granted", false);
                if (!e.a) {
                }
            }
        }
        str = "";
        IX2 N2 = C8356wZ2.N(context, abstractC3925er2);
        String E22 = d2.E("hunter_tts_api_key");
        if (E22 != null) {
        }
        Object obj22 = C6425oq2.a;
        rk1 = C6425oq2.g(context).getString("conversation_language", null);
        if (rk1 instanceof RK1) {
        }
        str2 = (String) rk1;
        UU1 uu12 = IW1.g;
        if (str2 == null) {
        }
        uu12.getClass();
        g = UU1.g(str2);
        str3 = g.c;
        str4 = g.g;
        if (str4 != null) {
        }
        str4 = "hi-IN";
        if (!g.e) {
        }
        str3 = str4;
        if (AbstractC6177nr0.g(!str3.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : TK.m(str3, "en-IN"))) {
        }
        z2 = false;
        Set set22 = AbstractC1508Om2.a;
        C2566Yr0 c2566Yr022 = C4536hI0.w;
        boolean a32 = AbstractC1508Om2.a((EnumC2336Wl2) c2566Yr022.r(context).p.N.getValue(), EnumC8263wC1.Q);
        if (currentTimeMillis < B7.d.b) {
        }
        C1080Kj1 c1080Kj122 = C1080Kj1.a;
        str5 = e.h;
        boolean a222 = AbstractC1508Om2.a((EnumC2336Wl2) c2566Yr022.r(context).p.N.getValue(), EnumC8263wC1.R);
        E = d2.E("hunter_tts_api_key");
        if (E == null) {
        }
        boolean z822 = !AbstractC2396Xa2.p(E);
        EnumC2046Tr0 f22 = C1080Kj1.f(currentTimeMillis, context, e.b);
        if (str5.equals("hunter_local")) {
        }
        str6 = "";
        ix2 = N2;
        d = C1080Kj1.d(context, str5, a222, z822, false, f22, 48);
        if (d.c instanceof C0668Gk1) {
        }
        str8 = str6;
        C1543Ov1 c1543Ov1222 = C1543Ov1.a;
        AbstractC6829qS2 h22 = C1543Ov1.h();
        boolean z1022 = context.getApplicationContext().getSharedPreferences("maya_agentic", 0).getBoolean("ultra_granted", false);
        if (!e.a) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:198:0x04e1, code lost:
    
        if (r1 == null) goto L185;
     */
    /* JADX WARN: Type inference failed for: r0v11, types: [zy0, xy0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0310Cz t(C6758qB c6758qB, int i, EnumC2999bA enumC2999bA, MF2 mf2, boolean z, int i2) {
        C0310Cz c0310Cz;
        boolean[] zArr;
        int i3;
        int g;
        int g2;
        KY1 ky1;
        Object obj;
        KY1 ky12;
        int i4;
        Iterator it;
        int v;
        int i5;
        int i6;
        double d;
        double d2;
        int i7;
        double d3;
        ArrayList arrayList;
        Integer num;
        double d4;
        C6758qB c6758qB2 = c6758qB;
        int i8 = i;
        int i9 = 1;
        boolean z2 = (i2 & 16) != 0 ? false : z;
        if (!c6758qB.b() && c6758qB2.f == i8) {
            long longValue = Long.valueOf(System.nanoTime() / 1000000).longValue();
            ArrayList arrayList2 = new ArrayList();
            if (c6758qB2.h == 0) {
                int[] iArr = {500, 470, 530};
                int i10 = 0;
                for (int i11 = 3; i10 < i11; i11 = 3) {
                    arrayList2.add(new C0206Bz(new KY1(iArr[i10], 0, 1000), 9.0d, 18, -1));
                    i10++;
                }
            }
            int i12 = i8 == 0 ? 0 : 9;
            ArrayList arrayList3 = new ArrayList();
            int i13 = i12 + 9;
            while (true) {
                zArr = c6758qB2.c;
                if (i12 >= i13) {
                    break;
                }
                if (zArr[i12]) {
                    arrayList3.add(Integer.valueOf(i12));
                }
                i12++;
            }
            if (zArr[18] && c6758qB.d(i) > 0) {
                arrayList3.add(18);
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Integer num2 = (Integer) it2.next();
                int intValue = num2.intValue();
                Iterator it3 = it2;
                long j = c6758qB2.a[intValue];
                long j2 = c6758qB2.b[intValue];
                boolean z3 = z2;
                C1727Qp1 c1727Qp1 = i8 == i9 ? new C1727Qp1(Long.valueOf(3031040 - j), Long.valueOf(3031040 - j2)) : new C1727Qp1(Long.valueOf(j), Long.valueOf(j2));
                double longValue2 = ((Number) c1727Qp1.N).longValue();
                double longValue3 = ((Number) c1727Qp1.O).longValue();
                int i14 = 0;
                int i15 = 4;
                while (i14 < i15) {
                    long j3 = longValue;
                    double d5 = AbstractC2127Ul1.a[i14] - longValue2;
                    double d6 = AbstractC2127Ul1.b[i14] - longValue3;
                    double hypot = Math.hypot(d5, d6);
                    if (hypot >= 1.0d) {
                        double d7 = d5 / hypot;
                        double d8 = d6 / hypot;
                        double d9 = longValue2 - (d7 * 149708.0d);
                        double d10 = longValue3 - (149708.0d * d8);
                        int[] iArr2 = R;
                        d = longValue2;
                        int i16 = 9;
                        int i17 = 0;
                        while (i17 < i16) {
                            int i18 = iArr2[i17];
                            List list = C3504dB.a;
                            if (C3504dB.c(c6758qB2, i8, i18)) {
                                d2 = d8;
                                i7 = i14;
                                d3 = d7;
                                arrayList = arrayList2;
                                num = num2;
                                d4 = longValue3;
                            } else {
                                d4 = longValue3;
                                i7 = i14;
                                double d11 = d9 - (((i18 * 1794867) / 1000.0d) + 618086);
                                double d12 = d10 - 480870.0d;
                                double hypot2 = Math.hypot(d11, d12);
                                if (hypot2 >= 1.0d) {
                                    double d13 = ((d12 * d8) + (d11 * d7)) / hypot2;
                                    if (d13 >= 0.35d) {
                                        double degrees = Math.toDegrees(Math.atan2(d11, d12));
                                        if (degrees < 0.0d) {
                                            degrees += 360.0d;
                                        }
                                        d2 = d8;
                                        int d14 = AbstractC4078fT0.d(degrees * 100) % 36000;
                                        double d15 = 2 * 5.0d;
                                        d3 = d7;
                                        arrayList = arrayList2;
                                        num = num2;
                                        double sqrt = Math.sqrt((91136 + hypot) * d15) / BU2.d(((1.87890625d * d13) * 14) / 19, 0.2d);
                                        int l = BU2.l(AbstractC4078fT0.d(((Math.sqrt((d15 * hypot2) + (sqrt * sqrt)) * 1.25d) * 1000) / 18432), 150, 1000);
                                        double d16 = (d13 * 2.0d) - ((hypot2 + hypot) / 3031040);
                                        arrayList.add(new C0206Bz(new KY1(i18, d14, l), d16, num.intValue(), i7));
                                        int i19 = (l * 5) / 4;
                                        if (i19 > 1000) {
                                            i19 = 1000;
                                        }
                                        arrayList.add(new C0206Bz(new KY1(i18, d14, i19), d16 - 0.15d, num.intValue(), i7));
                                        i17++;
                                        i16 = 9;
                                        c6758qB2 = c6758qB;
                                        arrayList2 = arrayList;
                                        longValue3 = d4;
                                        i14 = i7;
                                        d8 = d2;
                                        d7 = d3;
                                        num2 = num;
                                        i8 = i;
                                    }
                                }
                                d2 = d8;
                                d3 = d7;
                                arrayList = arrayList2;
                                num = num2;
                            }
                            i17++;
                            i16 = 9;
                            c6758qB2 = c6758qB;
                            arrayList2 = arrayList;
                            longValue3 = d4;
                            i14 = i7;
                            d8 = d2;
                            d7 = d3;
                            num2 = num;
                            i8 = i;
                        }
                    } else {
                        d = longValue2;
                    }
                    c6758qB2 = c6758qB;
                    arrayList2 = arrayList2;
                    i14++;
                    longValue = j3;
                    longValue2 = d;
                    longValue3 = longValue3;
                    num2 = num2;
                    i15 = 4;
                    i8 = i;
                }
                c6758qB2 = c6758qB;
                i8 = i;
                it2 = it3;
                z2 = z3;
                i9 = 1;
            }
            boolean z4 = z2;
            ArrayList arrayList4 = arrayList2;
            long j4 = longValue;
            if (arrayList4.size() > i9) {
                XK.v(arrayList4, new C6108na(14));
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList5 = new ArrayList();
            Iterator it4 = arrayList4.iterator();
            while (it4.hasNext()) {
                Object next = it4.next();
                if (hashSet.add(((C0206Bz) next).a)) {
                    arrayList5.add(next);
                }
            }
            int i20 = enumC2999bA.O;
            List l02 = SK.l0(arrayList5, (i20 * 4) / 5);
            int size = i20 - l02.size();
            ArrayList arrayList6 = new ArrayList(size);
            for (int i21 = 0; i21 < size; i21++) {
                int i22 = 0;
                int g3 = mf2.g(0, 1001);
                int i23 = 0;
                while (true) {
                    List list2 = C3504dB.a;
                    if (C3504dB.c(c6758qB, i, g3) && i23 < 20) {
                        g3 = mf2.g(i22, 1001);
                        i23++;
                        i22 = 0;
                    }
                }
                arrayList6.add(new C0206Bz(new KY1(g3, (mf2.g(-7000, 7001) + 36000) % 36000, mf2.g(350, 1001)), -1.0d, -1, -1));
            }
            Iterator it5 = SK.d0(arrayList6, l02).iterator();
            C0310Cz c0310Cz2 = null;
            int i24 = 0;
            while (it5.hasNext()) {
                C0206Bz c0206Bz = (C0206Bz) it5.next();
                if (Boolean.FALSE.booleanValue()) {
                    break;
                }
                if (i24 > 0 && Long.valueOf(System.nanoTime() / 1000000).longValue() - j4 > enumC2999bA.P) {
                    break;
                }
                List list3 = C3504dB.a;
                AbstractC3253cB a = C3504dB.a(c6758qB, i, c0206Bz.a, false);
                C2752aB c2752aB = a instanceof C2752aB ? (C2752aB) a : null;
                if (c2752aB != null) {
                    i24++;
                    C6758qB c6758qB3 = c2752aB.a;
                    int i25 = c6758qB3.g;
                    if (i25 == i) {
                        i6 = 100000;
                    } else {
                        int i26 = 1 - i;
                        if (i25 == i26) {
                            i6 = -100000;
                        } else {
                            MY1 my1 = c2752aB.b;
                            int size2 = my1.c.size() * 100;
                            int C = AbstractC8195vw.C(my1.h);
                            if (C == 0) {
                                i4 = 0;
                            } else if (C == 1) {
                                i4 = 50;
                            } else if (C == 2) {
                                i4 = 160;
                            } else if (C != 3) {
                                if (C != 4 && C != 5) {
                                    throw new RuntimeException();
                                }
                                i4 = -40;
                            } else {
                                i4 = -5;
                            }
                            int i27 = size2 + i4;
                            if (my1.f) {
                                List list4 = my1.g;
                                if ((list4 instanceof Collection) && list4.isEmpty()) {
                                    it = it5;
                                    i5 = 0;
                                } else {
                                    Iterator it6 = list4.iterator();
                                    i5 = 0;
                                    while (it6.hasNext()) {
                                        int intValue2 = ((Number) it6.next()).intValue();
                                        Iterator it7 = it5;
                                        if ((intValue2 < 9 ? 0 : intValue2 < 18 ? 1 : 2) == i && (i5 = i5 + 1) < 0) {
                                            TK.r();
                                            throw null;
                                        }
                                        it5 = it7;
                                    }
                                    it = it5;
                                }
                                i27 -= (60 * i5) + 150;
                            } else {
                                it = it5;
                            }
                            int size3 = i27 - (my1.d.size() * 45);
                            if (my1.i) {
                                size3 -= 30;
                            }
                            v = size3 + (my1.j ? (v(c6758qB3, i) * 6) + 25 : v(c6758qB3, i26) * (-9));
                            if (c0310Cz2 != null || v > c0310Cz2.c) {
                                KY1 ky13 = c0206Bz.a;
                                c0310Cz2 = new C0310Cz(ky13, ky13, v, c2752aB.b, c0206Bz.c, c0206Bz.d, i24);
                            }
                            it5 = it;
                        }
                    }
                    it = it5;
                    v = i6;
                    if (c0310Cz2 != null) {
                    }
                    KY1 ky132 = c0206Bz.a;
                    c0310Cz2 = new C0310Cz(ky132, ky132, v, c2752aB.b, c0206Bz.c, c0206Bz.d, i24);
                    it5 = it;
                }
            }
            c0310Cz = null;
            if (c0310Cz2 == null) {
                C8954yy0 it8 = BU2.u(new C8704xy0(0, 1000, 1), 25).iterator();
                while (true) {
                    if (!it8.P) {
                        obj = null;
                        break;
                    }
                    obj = it8.next();
                    int intValue3 = ((Number) obj).intValue();
                    List list5 = C3504dB.a;
                    if (!C3504dB.c(c6758qB, i, intValue3)) {
                        break;
                    }
                }
                Integer num3 = (Integer) obj;
                if (num3 != null) {
                    i3 = 0;
                    ky12 = new KY1(num3.intValue(), 0, 600);
                } else {
                    i3 = 0;
                    ky12 = null;
                }
                c0310Cz2 = ky12 != null ? new C0310Cz(ky12, ky12, 0, null, -1, -1, 0) : null;
            } else {
                i3 = 0;
            }
            KY1 ky14 = c0310Cz2.b;
            if (z4) {
                ky1 = ky14;
            } else {
                int i28 = enumC2999bA.Q;
                if (i28 <= 0) {
                    g = i3;
                } else {
                    int i29 = -i28;
                    int i30 = i28 + 1;
                    g = (mf2.g(i29, i30) + mf2.g(i29, i30)) / 2;
                }
                int i31 = (((g + ky14.b) % 36000) + 36000) % 36000;
                int i32 = enumC2999bA.R;
                if (i32 <= 0) {
                    g2 = i3;
                } else {
                    int i33 = -i32;
                    int i34 = i32 + 1;
                    g2 = (mf2.g(i33, i34) + mf2.g(i33, i34)) / 2;
                }
                ky1 = new KY1(ky14.a, i31, BU2.l(g2 + ky14.c, 80, 1000));
            }
            return new C0310Cz(ky1, c0310Cz2.b, c0310Cz2.c, c0310Cz2.d, c0310Cz2.e, c0310Cz2.f, i24);
        }
        c0310Cz = null;
        return c0310Cz;
    }

    public static Object u(int i, int i2, long j, CS cs, Context context, boolean z) {
        boolean z2 = (i2 & 2) != 0 ? true : z;
        if ((i2 & 4) != 0) {
            i = 3;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            int i4 = i3 < 1 ? 1 : i3;
            int i5 = 2;
            long j2 = 0;
            if (2 <= i4) {
                while (true) {
                    j2 += YP2.a[BU2.l(i5 - 2, 0, 1)];
                    if (i5 == i4) {
                        break;
                    }
                    i5++;
                }
            }
            j = 3000 + (i4 * 15000) + j2;
        }
        return KX2.h(AbstractC7349sY.b, new R7(i3, j, null, context, z2), cs);
    }

    public static int v(C6758qB c6758qB, int i) {
        int i2 = i == 0 ? 0 : 9;
        int i3 = i2 + 9;
        int i4 = 0;
        while (i2 < i3) {
            if (c6758qB.c[i2]) {
                long j = Long.MAX_VALUE;
                for (int i5 = 0; i5 < 4; i5++) {
                    long j2 = c6758qB.a[i2] - AbstractC2127Ul1.a[i5];
                    long j3 = c6758qB.b[i2] - AbstractC2127Ul1.b[i5];
                    long j4 = (j3 * j3) + (j2 * j2);
                    long j5 = 0;
                    if (j4 > 0) {
                        j5 = 1 << ((65 - Long.numberOfLeadingZeros(j4)) / 2);
                        while (true) {
                            long j6 = ((j4 / j5) + j5) >> 1;
                            if (j6 >= j5) {
                                break;
                            }
                            j5 = j6;
                        }
                    }
                    j = Math.min(j, j5);
                }
                if (j < 819200) {
                    i4 += ((int) ((819200 - j) / 163840)) + 1;
                }
            }
            i2++;
        }
        return i4;
    }

    public static void w(Context context, boolean z, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            interfaceC0439Ef0 = C0995Jo0.Q;
        }
        if (HunterSttNative.INSTANCE.getAvailable()) {
            Context applicationContext = context.getApplicationContext();
            new Thread(new RunnableC2971b3(applicationContext, 2), "hstt-retire").start();
            C3923er0.o.d(applicationContext, z, new C5746m8(applicationContext, interfaceC0439Ef0, 2));
        }
    }

    public static UL0 x(C0767Hj0 c0767Hj0, String str) {
        boolean z;
        Object rk1;
        long currentTimeMillis = System.currentTimeMillis();
        c0767Hj0.getClass();
        C7131rg c7131rg = C7131rg.a;
        boolean z2 = false;
        if (!C7131rg.b.c()) {
            return new UL0(z2);
        }
        boolean z3 = true;
        if (!C7131rg.b.e()) {
            return new UL0(z3);
        }
        TL0 tl0 = TL0.a;
        boolean z4 = TL0.b.c;
        boolean d = C7131rg.b.d();
        boolean a = TL0.a(currentTimeMillis);
        boolean z5 = AbstractC4812iO1.b;
        boolean z6 = AbstractC4812iO1.a(AbstractC0389Ds2.a.get()) && AbstractC4812iO1.b;
        if (ZL0.b(str) == VL0.O && !z4 && !d && !a && !z6) {
            try {
                rk1 = Boolean.valueOf(C2172Uw2.z() && C2172Uw2.t());
            } catch (Throwable th) {
                rk1 = new RK1(th);
            }
            Object obj = Boolean.FALSE;
            if (rk1 instanceof RK1) {
                rk1 = obj;
            }
            if (((Boolean) rk1).booleanValue()) {
                C2172Uw2 c2172Uw2 = C2172Uw2.a;
                if (C2172Uw2.K("GUARD private-proof") == EnumC2668Zq2.OWNER) {
                    z = true;
                    return new UL0(true, true, z4, d, z, a, z6);
                }
            }
        }
        z = false;
        return new UL0(true, true, z4, d, z, a, z6);
    }

    public static String z(J40 j40) {
        if (j40 instanceof I40) {
            return ((I40) j40).a.h;
        }
        if (!(j40 instanceof H40)) {
            throw new RuntimeException();
        }
        C0920Iv1 c0920Iv1 = ((H40) j40).a;
        return "plain-" + c0920Iv1.g + "-" + c0920Iv1.c.size();
    }

    public C1221Lt C(Context context) {
        C1221Lt c1221Lt = C1221Lt.j;
        if (c1221Lt == null) {
            synchronized (this) {
                c1221Lt = C1221Lt.j;
                if (c1221Lt == null) {
                    c1221Lt = new C1221Lt(context.getApplicationContext());
                    C1221Lt.j = c1221Lt;
                }
            }
        }
        return c1221Lt;
    }

    public C6719q10 D(Context context) {
        C6719q10 c6719q10 = C6719q10.d;
        if (c6719q10 == null) {
            synchronized (this) {
                c6719q10 = C6719q10.d;
                if (c6719q10 == null) {
                    c6719q10 = new C6719q10(context.getApplicationContext());
                    C6719q10.d = c6719q10;
                }
            }
        }
        return c6719q10;
    }

    public C5735m50 E(Context context) {
        C5735m50 c5735m50 = C5735m50.i;
        if (c5735m50 == null) {
            synchronized (this) {
                c5735m50 = C5735m50.i;
                if (c5735m50 == null) {
                    c5735m50 = new C5735m50(context.getApplicationContext());
                    C5735m50.i = c5735m50;
                }
            }
        }
        return c5735m50;
    }

    public C7996v80 F(Context context) {
        C7996v80 c7996v80 = C7996v80.c;
        if (c7996v80 == null) {
            synchronized (this) {
                c7996v80 = C7996v80.c;
                if (c7996v80 == null) {
                    c7996v80 = new C7996v80(context.getApplicationContext().getSharedPreferences("maya_face_lock", 0));
                    C7996v80.c = c7996v80;
                }
            }
        }
        return c7996v80;
    }

    public synchronized long G(Context context, AbstractC1399Nl1 abstractC1399Nl1, C3672dr0 c3672dr0) {
        if (Y != 0 && a0 == abstractC1399Nl1 && TX2.b(Z, c3672dr0.a)) {
            return Y;
        }
        long j = Y;
        if (j != 0) {
            HunterSttNative.nativeClose(j);
            Y = 0L;
        }
        abstractC1399Nl1.getClass();
        long nativeOpen = HunterSttNative.nativeOpen(new File(abstractC1399Nl1.c(context), "model.onnx").getAbsolutePath(), 2);
        if (nativeOpen != 0) {
            Y = nativeOpen;
            Z = c3672dr0.a;
            a0 = abstractC1399Nl1;
        }
        return nativeOpen;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object L(E40 e40, J40 j40, Object obj, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        C3145bk1 c3145bk1;
        int i;
        D40 d40;
        if (cs instanceof C3145bk1) {
            c3145bk1 = (C3145bk1) cs;
            int i2 = c3145bk1.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3145bk1.S = i2 - Integer.MIN_VALUE;
                C3145bk1 c3145bk12 = c3145bk1;
                Object obj2 = c3145bk12.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3145bk12.S;
                if (i != 0) {
                    LX2.c(obj2);
                    C7741u7 c7741u7 = new C7741u7(interfaceC0439Ef0, 9);
                    c3145bk12.S = 1;
                    obj2 = ((GA1) e40).j(j40, obj, 45000L, 20000L, c7741u7, c3145bk12);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj2);
                }
                d40 = (D40) obj2;
                if (!(d40 instanceof B40)) {
                    return (InterfaceC2639Zj1) ((B40) d40).a;
                }
                if (TX2.b(d40, A40.a)) {
                    return new C2327Wj1("the voice did not load in 45 s", null);
                }
                if (!(d40 instanceof C40)) {
                    throw new RuntimeException();
                }
                C40 c40 = (C40) d40;
                return new C2327Wj1(c40.a.b(), c40.a);
            }
        }
        c3145bk1 = new C3145bk1(this, cs);
        C3145bk1 c3145bk122 = c3145bk1;
        Object obj22 = c3145bk122.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3145bk122.S;
        if (i != 0) {
        }
        d40 = (D40) obj22;
        if (!(d40 instanceof B40)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object P(CS cs, Context context, String str) {
        C4760iB1 c4760iB1;
        int i;
        C8683xt c8683xt;
        String str2;
        if (cs instanceof C4760iB1) {
            c4760iB1 = (C4760iB1) cs;
            int i2 = c4760iB1.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c4760iB1.T = i2 - Integer.MIN_VALUE;
                Object obj = c4760iB1.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4760iB1.T;
                if (i != 0) {
                    LX2.c(obj);
                    String obj2 = AbstractC1564Pa2.s0(str).toString();
                    if (!AbstractC2396Xa2.p(obj2)) {
                        return obj2;
                    }
                    UG ug = UG.T;
                    c4760iB1.Q = context;
                    c4760iB1.T = 1;
                    obj = ug.Q(c4760iB1, context, false);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    context = c4760iB1.Q;
                    LX2.c(obj);
                }
                c8683xt = (C8683xt) obj;
                if (c8683xt != null && (str2 = c8683xt.k) != null) {
                    if (!(!AbstractC2396Xa2.p(str2))) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        return str2;
                    }
                }
                String string = C3737e62.b.s(context).a.getString("handle", "");
                return string != null ? string : "";
            }
        }
        c4760iB1 = new C4760iB1(this, cs);
        Object obj3 = c4760iB1.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4760iB1.T;
        if (i != 0) {
        }
        c8683xt = (C8683xt) obj3;
        if (c8683xt != null) {
            if (!(!AbstractC2396Xa2.p(str2))) {
            }
            if (str2 != null) {
            }
        }
        String string2 = C3737e62.b.s(context).a.getString("handle", "");
        return string2 != null ? string2 : "";
    }

    public List Q(int i, int i2) {
        C5229k32 c5229k32 = C5229k32.c;
        C1727Qp1 b = WZ2.b(i);
        long a = b == null ? HO2.a((0 * 0.75f) + 0.55f, 10.45f) : HO2.a(((Number) b.N).floatValue() + 0.5f, (9 - ((Number) b.O).intValue()) + 0.5f);
        C1727Qp1 b2 = WZ2.b(i2);
        long a2 = b2 == null ? HO2.a((0 * 0.75f) + 0.55f, 10.45f) : HO2.a(((Number) b2.N).floatValue() + 0.5f, (9 - ((Number) b2.O).intValue()) + 0.5f);
        long h = C7891ui1.h(a2, a);
        float e = BU2.e((float) Math.sqrt((C7891ui1.f(h) * C7891ui1.f(h)) + (C7891ui1.e(h) * C7891ui1.e(h))), 0.01f);
        long a3 = HO2.a((-C7891ui1.f(h)) / e, C7891ui1.e(h) / e);
        float h2 = BU2.h((e * 0.08f) + 0.55f, 1.3f) * (i % 2 == 0 ? 1.0f : -1.0f);
        return TK.m(new C7891ui1(a), new C7891ui1(C7891ui1.i(I(0.33f, a, a2), C7891ui1.j(h2, a3))), new C7891ui1(C7891ui1.h(I(0.66f, a, a2), C7891ui1.j(h2, a3))), new C7891ui1(a2));
    }

    public String U(String str) {
        Object rk1;
        if (ZL0.b(str) == VL0.N) {
            return null;
        }
        try {
            rk1 = ZL0.a(str, x(this, str));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a = SK1.a(rk1);
        XL0 xl0 = XL0.REFUSED;
        if (a != null) {
            rk1 = xl0;
        }
        XL0 xl02 = (XL0) rk1;
        XL0 xl03 = XL0.REFUSED_UI;
        if (xl02 != xl0 && xl02 != xl03 && xl02 != XL0.OPEN) {
            TL0 tl0 = TL0.a;
            TL0.c = true;
        }
        if (xl02 != xl0 && xl02 != xl03) {
            return null;
        }
        File file = W5.a;
        IB0.l("APPLOCK worker tool=", str, " verdict=", xl02.N);
        return XZ2.e(str, xl02);
    }

    @Override // defpackage.InterfaceC6184nt
    public PW a() {
        return U;
    }

    @Override // defpackage.GM1
    public Object apply(Object obj) {
        switch (this.N) {
            case 12:
                Cursor cursor = (Cursor) obj;
                C7230s40 c7230s40 = IM1.R;
                ArrayList arrayList = new ArrayList();
                while (cursor.moveToNext()) {
                    String string = cursor.getString(1);
                    if (string == null) {
                        throw new NullPointerException("Null backendName");
                    }
                    EnumC7763uC1 b = AbstractC8013vC1.b(cursor.getInt(2));
                    String string2 = cursor.getString(3);
                    arrayList.add(new C2125Ul(string, string2 == null ? null : Base64.decode(string2, 0), b));
                }
                return arrayList;
            default:
                return (byte[]) obj;
        }
    }

    @Override // defpackage.InterfaceC8199vx
    public InterfaceC5814mP c() {
        return null;
    }

    @Override // defpackage.InterfaceC6184nt
    public long d() {
        return 9205357640488583168L;
    }

    @Override // defpackage.InterfaceC0195Bw0
    public void e(WD0 wd0) {
        wd0.b();
    }

    @Override // defpackage.InterfaceC8199vx
    public void f(InterfaceC5814mP interfaceC5814mP) {
    }

    @Override // defpackage.KR
    public long g(long j, long j2) {
        float min = Math.min(C5716m02.d(j2) / C5716m02.d(j), C5716m02.b(j2) / C5716m02.b(j));
        return AbstractC5102jY2.a(min, min);
    }

    @Override // defpackage.InterfaceC6184nt
    public HD0 getLayoutDirection() {
        return HD0.N;
    }

    @Override // defpackage.InterfaceC8199vx
    public void h() {
    }

    @Override // defpackage.InterfaceC2421Xh
    public void i(PW pw, int i, int[] iArr, HD0 hd0, int[] iArr2) {
        AbstractC3385ci.c(i, iArr, iArr2, false);
    }

    @Override // defpackage.InterfaceC5352kY1
    public AbstractC3661do1 j(long j, HD0 hd0, PW pw) {
        float T2 = pw.T(SG.a);
        return new C3161bo1(new WF1(-T2, 0.0f, C5716m02.d(j) + T2, C5716m02.b(j)));
    }

    @Override // defpackage.InterfaceC8199vx
    public Rect k() {
        return new Rect();
    }

    @Override // defpackage.InterfaceC8199vx
    public void l(int i) {
    }

    @Override // defpackage.InterfaceC8199vx
    public InterfaceFutureC8790yJ0 m(int i, int i2, ArrayList arrayList) {
        return OJ2.f(Collections.emptyList());
    }

    @Override // defpackage.InterfaceC8199vx
    public void n(C4083fU1 c4083fU1) {
    }

    public void o(int i, TO to) {
        to.d0(1341526411);
        if ((i & 1) == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            AbstractC6793qJ2.e(to, new C0339Dg0(context, null), C0589Fq2.a);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5234k5(this, i, 8);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:1|(2:3|(18:5|6|7|(1:(1:10)(2:57|58))(2:59|(2:61|62)(2:63|(1:65)(1:66)))|11|(2:13|(3:15|(1:17)(2:19|(1:21)(2:22|(2:24|25)))|18))|27|28|29|30|(1:32)|33|34|35|36|(1:38)(2:41|(3:43|(1:45)(1:47)|46)(2:48|(1:50)(2:51|52)))|39|40))|67|6|7|(0)(0)|11|(0)|27|28|29|30|(0)|33|34|35|36|(0)(0)|39|40) */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00df, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e0, code lost:
    
        r10 = new defpackage.RK1(r10);
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0103 A[Catch: all -> 0x01b6, TRY_ENTER, TryCatch #0 {all -> 0x01b6, blocks: (B:35:0x00f7, B:38:0x0103, B:39:0x01ac, B:41:0x013a, B:43:0x013e, B:46:0x015d, B:48:0x0186, B:50:0x018a, B:51:0x01b0, B:52:0x01b5), top: B:34:0x00f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013a A[Catch: all -> 0x01b6, TryCatch #0 {all -> 0x01b6, blocks: (B:35:0x00f7, B:38:0x0103, B:39:0x01ac, B:41:0x013a, B:43:0x013e, B:46:0x015d, B:48:0x0186, B:50:0x018a, B:51:0x01b0, B:52:0x01b5), top: B:34:0x00f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object r(Context context, E40 e40, J40 j40, Object obj, CS cs) {
        C2894ak1 c2894ak1;
        int i;
        C0767Hj0 c0767Hj0;
        InterfaceC2639Zj1 interfaceC2639Zj1;
        Object rk1;
        String str;
        InterfaceC2639Zj1 c2431Xj1;
        if (cs instanceof C2894ak1) {
            c2894ak1 = (C2894ak1) cs;
            int i2 = c2894ak1.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2894ak1.W = i2 - Integer.MIN_VALUE;
                C2894ak1 c2894ak12 = c2894ak1;
                Object obj2 = c2894ak12.U;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2894ak12.W;
                if (i != 0) {
                    LX2.c(obj2);
                    InterfaceC0772Hk1 b = SO2.b(context);
                    if (b instanceof C0564Fk1) {
                        return new C2327Wj1("not on this phone: ".concat(AT0.o(((C0564Fk1) b).a).toLowerCase(Locale.ROOT)), null);
                    }
                    b.equals(C0668Gk1.a);
                    c2894ak12.Q = this;
                    c2894ak12.R = context;
                    c2894ak12.S = e40;
                    c2894ak12.T = j40;
                    c2894ak12.W = 1;
                    obj2 = L(e40, j40, obj, C3395ck1.V, c2894ak12);
                    if (obj2 == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c0767Hj0 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j40 = c2894ak12.T;
                    e40 = c2894ak12.S;
                    context = c2894ak12.R;
                    c0767Hj0 = c2894ak12.Q;
                    LX2.c(obj2);
                }
                interfaceC2639Zj1 = (InterfaceC2639Zj1) obj2;
                if (e40 == GA1.a) {
                    long j = GA1.k;
                    if (j > 0) {
                        if (interfaceC2639Zj1 instanceof C2535Yj1) {
                            C2535Yj1 c2535Yj1 = (C2535Yj1) interfaceC2639Zj1;
                            c2431Xj1 = new C2535Yj1(c2535Yj1.a, c2535Yj1.b, j, c2535Yj1.d);
                        } else if (interfaceC2639Zj1 instanceof C2431Xj1) {
                            C2431Xj1 c2431Xj12 = (C2431Xj1) interfaceC2639Zj1;
                            c2431Xj1 = new C2431Xj1(c2431Xj12.a, c2431Xj12.b, j);
                        } else if (!(interfaceC2639Zj1 instanceof C2327Wj1)) {
                            throw new RuntimeException();
                        }
                        interfaceC2639Zj1 = c2431Xj1;
                    }
                }
                String b2 = j40.b();
                c0767Hj0.getClass();
                N(context, b2, z(j40), interfaceC2639Zj1);
                rk1 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0).getBoolean("voice_low_ram", false));
                Object obj3 = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj3;
                }
                InterfaceC2639Zj1 J = J(interfaceC2639Zj1, ((Boolean) rk1).booleanValue());
                File file = W5.a;
                if (!(interfaceC2639Zj1 instanceof C2535Yj1)) {
                    str = "TTS-LOCAL speed pack=" + j40.b() + " usable rtf=" + A(((C2535Yj1) interfaceC2639Zj1).a) + " first_ms=" + ((C2535Yj1) interfaceC2639Zj1).b + " load_ms=" + ((C2535Yj1) interfaceC2639Zj1).c;
                } else if (interfaceC2639Zj1 instanceof C2431Xj1) {
                    str = "TTS-LOCAL speed pack=" + j40.b() + " TOO SLOW rtf=" + A(((C2431Xj1) interfaceC2639Zj1).a) + " first_ms=" + ((C2431Xj1) interfaceC2639Zj1).b + " load_ms=" + ((C2431Xj1) interfaceC2639Zj1).c + " limit=0.55" + (J instanceof C2535Yj1 ? " - let past by the licence" : "");
                } else {
                    if (!(interfaceC2639Zj1 instanceof C2327Wj1)) {
                        throw new RuntimeException();
                    }
                    str = "TTS-LOCAL speed pack=" + j40.b() + " failed " + AbstractC1564Pa2.p0(120, ((C2327Wj1) interfaceC2639Zj1).a);
                }
                W5.c(str);
                return J;
            }
        }
        c2894ak1 = new C2894ak1(this, cs);
        C2894ak1 c2894ak122 = c2894ak1;
        Object obj22 = c2894ak122.U;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2894ak122.W;
        if (i != 0) {
        }
        interfaceC2639Zj1 = (InterfaceC2639Zj1) obj22;
        if (e40 == GA1.a) {
        }
        String b22 = j40.b();
        c0767Hj0.getClass();
        N(context, b22, z(j40), interfaceC2639Zj1);
        rk1 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0).getBoolean("voice_low_ram", false));
        Object obj32 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
        }
        InterfaceC2639Zj1 J2 = J(interfaceC2639Zj1, ((Boolean) rk1).booleanValue());
        File file2 = W5.a;
        if (!(interfaceC2639Zj1 instanceof C2535Yj1)) {
        }
        W5.c(str);
        return J2;
    }

    public String toString() {
        switch (this.N) {
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "AbsoluteArrangement#Right";
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return "Empty";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x002e, code lost:
    
        if (r2.equalsIgnoreCase("deepseek-flash") == false) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C6527pF2 y(X7 x7, InterfaceC0543Ff0 interfaceC0543Ff0) {
        int i;
        String str;
        C3233c6 c3233c6 = x7.a;
        String obj = AbstractC1564Pa2.s0(c3233c6.g).toString();
        if (obj.length() == 0) {
            String f = x7.f();
            if (AbstractC1564Pa2.x(c3233c6.b.toLowerCase(Locale.ROOT), "api.deepseek.com", false)) {
                str = "deepseek-flash";
            }
            str = null;
            if (str == null) {
                str = "";
            }
            obj = str;
        }
        if (obj.length() == 0) {
            return null;
        }
        if (AbstractC2396Xa2.p(c3233c6.g)) {
            YK1.e("AGENTIC eyes: none saved - using ", obj, " on the brain's own server", interfaceC0543Ff0);
        }
        W7 w7 = x7.c;
        if (!w7.d) {
            interfaceC0543Ff0.l("AGENTIC eyes: model '" + obj + "' is set but rule pack " + w7 + " has no eyes entries - off this session");
            return null;
        }
        int[] D = AbstractC8195vw.D(2);
        int length = D.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                i = 0;
                break;
            }
            i = D[i2];
            if (YK1.a(i).equals(c3233c6.m)) {
                break;
            }
            i2++;
        }
        return new C6527pF2(K(this, x7, obj, 3, false, i == 0 ? 1 : i, AbstractC2396Xa2.m(obj, ":free", false) || obj.equals("openrouter/free"), 0L, interfaceC0543Ff0, 64), w7, false, 8);
    }
}
