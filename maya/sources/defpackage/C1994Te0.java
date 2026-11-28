package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.getmaya.android.core.MayaForegroundService;
import java.util.List;
import java.util.Set;

/* renamed from: Te0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1994Te0 {
    public static F82 d;
    public static final M92 f;
    public static final M92 g;
    public static final C1994Te0 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final Object c = new Object();
    public static volatile String e = "";

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, Te0] */
    static {
        M92 b2 = AbstractC8066vP2.b(0);
        f = b2;
        g = b2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:7:0x002c. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x03e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0386  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0324  */
    /* JADX WARN: Type inference failed for: r15v5, types: [vd2, Jf0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(CS cs, Context context, String str) {
        C1266Me0 c1266Me0;
        int i;
        Context context2;
        C1994Te0 c1994Te0;
        String str2;
        C4536hI0 r;
        Object e2;
        Context context3;
        C1994Te0 c1994Te02;
        EnumC4787iI0 enumC4787iI0;
        int i2;
        EnumC2336Wl2 enumC2336Wl2;
        int i3;
        C1994Te0 c1994Te03;
        EnumC2336Wl2 enumC2336Wl22;
        String str3;
        int i4;
        V41 v41;
        Context context4;
        int i5;
        EnumC2336Wl2 enumC2336Wl23;
        boolean z;
        C1994Te0 c1994Te04;
        Context context5;
        C1994Te0 c1994Te05;
        V41 v412;
        boolean z2;
        int i6;
        int i7;
        C0851Ie0 c2;
        Context context6;
        long currentTimeMillis;
        C1994Te0 c1994Te06;
        EnumC8263wC1 enumC8263wC1;
        C0589Fq2 c0589Fq2;
        Context context7;
        int i8;
        int i9;
        int i10;
        C0851Ie0 c0851Ie0;
        V41 v413;
        C1994Te0 c1994Te07;
        String str4;
        Context context8;
        SharedPreferences sharedPreferences;
        boolean z3;
        String str5;
        C1994Te0 c1994Te08;
        Context context9;
        String str6;
        SharedPreferences sharedPreferences2;
        int i11;
        C4905im c4905im;
        M92 m92;
        Object value;
        C6906qm c6906qm;
        int i12;
        boolean z4;
        boolean z5;
        C1266Me0 c1266Me02;
        Object obj;
        boolean z6;
        int i13;
        C2098Ue0 c2098Ue0;
        C1266Me0 c1266Me03;
        Object obj2;
        long j;
        C1994Te0 c1994Te09 = a;
        if (cs instanceof C1266Me0) {
            C1266Me0 c1266Me04 = (C1266Me0) cs;
            int i14 = c1266Me04.d0;
            if ((i14 & Integer.MIN_VALUE) != 0) {
                c1266Me04.d0 = i14 - Integer.MIN_VALUE;
                c1266Me0 = c1266Me04;
                Object obj3 = c1266Me0.c0;
                Object obj4 = EnumC7579tT.N;
                i = c1266Me0.d0;
                EnumC5732m41 enumC5732m41 = EnumC5732m41.O;
                EnumC8263wC1 enumC8263wC12 = EnumC8263wC1.P;
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                switch (i) {
                    case 0:
                        LX2.c(obj3);
                        c1266Me0.Q = c1994Te09;
                        context2 = context;
                        c1266Me0.R = context2;
                        c1266Me0.S = str;
                        c1266Me0.d0 = 1;
                        if (AbstractC4040fJ2.d(4000L, c1266Me0) == obj4) {
                            return obj4;
                        }
                        c1994Te0 = c1994Te09;
                        str2 = str;
                        r = C4536hI0.w.r(context2);
                        C1682Qe0 c1682Qe0 = new C1682Qe0(r, null);
                        c1266Me0.Q = c1994Te0;
                        c1266Me0.R = context2;
                        c1266Me0.S = str2;
                        c1266Me0.T = r;
                        c1266Me0.d0 = 2;
                        e2 = AbstractC6067nP2.e(20000L, c1682Qe0, c1266Me0);
                        if (e2 != obj4) {
                            return obj4;
                        }
                        C1994Te0 c1994Te010 = c1994Te0;
                        context3 = context2;
                        obj3 = e2;
                        c1994Te02 = c1994Te010;
                        enumC4787iI0 = (EnumC4787iI0) obj3;
                        if (enumC4787iI0 != null && (enumC4787iI0 == EnumC4787iI0.O || enumC4787iI0 == EnumC4787iI0.Q)) {
                            C1890Se0 c1890Se0 = new C1890Se0(r, null);
                            c1266Me0.Q = c1994Te02;
                            c1266Me0.R = context3;
                            c1266Me0.S = str2;
                            c1266Me0.T = null;
                            i2 = 3;
                            c1266Me0.d0 = 3;
                            obj3 = AbstractC6067nP2.e(1500L, c1890Se0, c1266Me0);
                            if (obj3 == obj4) {
                                return obj4;
                            }
                            enumC2336Wl2 = (EnumC2336Wl2) obj3;
                            if (enumC2336Wl2 != null) {
                                IW1 d2 = IW1.g.d(context3);
                                c1266Me0.Q = c1994Te02;
                                c1266Me0.R = context3;
                                c1266Me0.S = str2;
                                c1266Me0.T = enumC2336Wl2;
                                i3 = 4;
                                c1266Me0.d0 = 4;
                                Object i15 = AbstractC7070rQ2.i(d2.f, c1266Me0);
                                if (i15 == obj4) {
                                    return obj4;
                                }
                                c1994Te03 = c1994Te02;
                                enumC2336Wl22 = enumC2336Wl2;
                                obj3 = i15;
                                str3 = str2;
                                V41 v414 = (V41) obj3;
                                boolean a2 = AbstractC3211c03.a(context3);
                                int i16 = !AbstractC4088fV2.f(context3).b() ? 1 : 0;
                                i4 = !AbstractC1508Om2.a(enumC2336Wl22, enumC8263wC12) ? 2 : v414.U ? i2 : (!a2 || v414.Y) ? i16 != 0 ? 5 : 0 : i3;
                                if (i4 != 0) {
                                    if (MayaForegroundService.E5.N.getValue() != enumC5732m41) {
                                        C1994Te0 c1994Te011 = c1994Te03;
                                        v41 = v414;
                                        context4 = context3;
                                        i5 = i16;
                                        enumC2336Wl23 = enumC2336Wl22;
                                        z = a2;
                                        c1994Te04 = c1994Te011;
                                        if (MayaForegroundService.E5.N.getValue() == enumC5732m41) {
                                        }
                                        c1994Te04.getClass();
                                        c2 = c(context4);
                                        SharedPreferences sharedPreferences3 = context4.getSharedPreferences("maya_free_character", 0);
                                        context6 = context4;
                                        currentTimeMillis = System.currentTimeMillis();
                                        if (i7 == 0) {
                                        }
                                        c1994Te06 = c1994Te04;
                                        enumC8263wC1 = enumC8263wC12;
                                        c0589Fq2 = c0589Fq22;
                                        context7 = context6;
                                        i8 = i7;
                                        i9 = i8;
                                        i10 = i5;
                                        c0851Ie0 = c2;
                                        v413 = v41;
                                        c1994Te07 = c1994Te06;
                                        str4 = str3;
                                        context8 = context7;
                                        boolean z7 = z;
                                        sharedPreferences = sharedPreferences3;
                                        z3 = z7;
                                        c4905im = C4905im.a;
                                        C6656pm c6656pm = C6656pm.a;
                                        c1266Me0.Q = c1994Te07;
                                        c1266Me0.R = context8;
                                        c1266Me0.S = str4;
                                        c1266Me0.T = enumC2336Wl23;
                                        c1266Me0.U = v413;
                                        c1266Me0.V = c0851Ie0;
                                        c1266Me0.W = sharedPreferences;
                                        c1266Me0.X = c4905im;
                                        c1266Me0.Y = z3;
                                        c1266Me0.Z = i10;
                                        c1266Me0.a0 = i9;
                                        c1266Me0.d0 = 7;
                                        obj3 = c6656pm.a(context8, c1266Me0);
                                        if (obj3 == obj4) {
                                        }
                                        c4905im.getClass();
                                        c6906qm = (C6906qm) SK.M(C4905im.b(str4, (List) obj3));
                                        if (c6906qm == null) {
                                        }
                                        if (c6906qm == null) {
                                        }
                                        z4 = v413.U;
                                        if (i10 == 0) {
                                        }
                                        if (c6906qm == null) {
                                        }
                                        if (c6906qm == null) {
                                        }
                                        z6 = true;
                                        if (c6906qm == null) {
                                        }
                                        if (i9 != 0) {
                                        }
                                        boolean z8 = c0851Ie0.a;
                                        if (AbstractC1508Om2.a(enumC2336Wl23, enumC8263wC1)) {
                                        }
                                        if (i13 != 0) {
                                        }
                                        c1994Te07.getClass();
                                        d(context8, c2098Ue0, c6906qm);
                                        if (c2098Ue0.a) {
                                        }
                                        return c0589Fq2;
                                    }
                                    ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
                                    c1266Me0.Q = c1994Te03;
                                    c1266Me0.R = context3;
                                    c1266Me0.S = str3;
                                    c1266Me0.T = enumC2336Wl22;
                                    c1266Me0.U = v414;
                                    c1266Me0.Y = a2;
                                    c1266Me0.Z = i16;
                                    c1266Me0.d0 = 5;
                                    C1994Te0 c1994Te012 = c1994Te03;
                                    if (AbstractC6067nP2.e(30000L, abstractC8122vd2, c1266Me0) == obj4) {
                                        return obj4;
                                    }
                                    context5 = context3;
                                    c1994Te05 = c1994Te012;
                                    v412 = v414;
                                    z2 = a2;
                                    i6 = i16;
                                    enumC2336Wl23 = enumC2336Wl22;
                                    context4 = context5;
                                    z = z2;
                                    V41 v415 = v412;
                                    i5 = i6;
                                    c1994Te04 = c1994Te05;
                                    v41 = v415;
                                    i7 = MayaForegroundService.E5.N.getValue() == enumC5732m41 ? 1 : 0;
                                    c1994Te04.getClass();
                                    c2 = c(context4);
                                    SharedPreferences sharedPreferences32 = context4.getSharedPreferences("maya_free_character", 0);
                                    context6 = context4;
                                    currentTimeMillis = System.currentTimeMillis();
                                    if (i7 == 0 || !c2.a) {
                                        c1994Te06 = c1994Te04;
                                        enumC8263wC1 = enumC8263wC12;
                                        c0589Fq2 = c0589Fq22;
                                        context7 = context6;
                                        i8 = i7;
                                    } else {
                                        enumC8263wC1 = enumC8263wC12;
                                        str5 = "catalog_at";
                                        c0589Fq2 = c0589Fq22;
                                        long j2 = sharedPreferences32.getLong(str5, 0L);
                                        if (j2 <= 0 || currentTimeMillis < j2 || currentTimeMillis - j2 >= 21600000) {
                                            C6656pm c6656pm2 = C6656pm.a;
                                            c1266Me0.Q = c1994Te04;
                                            c1266Me0.R = context6;
                                            c1266Me0.S = str3;
                                            c1266Me0.T = enumC2336Wl23;
                                            c1266Me0.U = v41;
                                            c1266Me0.V = c2;
                                            c1266Me0.W = sharedPreferences32;
                                            c1266Me0.Y = z;
                                            c1266Me0.Z = i5;
                                            c1266Me0.a0 = i7;
                                            c1266Me0.b0 = currentTimeMillis;
                                            c1266Me0.d0 = 6;
                                            int i17 = i7;
                                            C1994Te0 c1994Te013 = c1994Te04;
                                            obj3 = KX2.h(AbstractC7349sY.b, new C6406om(context6, null), c1266Me0);
                                            if (obj3 == obj4) {
                                                return obj4;
                                            }
                                            c1994Te08 = c1994Te013;
                                            context9 = context6;
                                            str6 = str3;
                                            sharedPreferences2 = sharedPreferences32;
                                            i11 = i17;
                                            if (!(obj3 instanceof C5406km)) {
                                                sharedPreferences2.edit().putLong(str5, currentTimeMillis).apply();
                                                do {
                                                    m92 = f;
                                                    value = m92.getValue();
                                                } while (!m92.h(value, new Integer(((Number) value).intValue() + 1)));
                                            }
                                            i10 = i5;
                                            c0851Ie0 = c2;
                                            v413 = v41;
                                            c1994Te07 = c1994Te08;
                                            i9 = i11;
                                            str4 = str6;
                                            z3 = z;
                                            sharedPreferences = sharedPreferences2;
                                            context8 = context9;
                                            c4905im = C4905im.a;
                                            C6656pm c6656pm3 = C6656pm.a;
                                            c1266Me0.Q = c1994Te07;
                                            c1266Me0.R = context8;
                                            c1266Me0.S = str4;
                                            c1266Me0.T = enumC2336Wl23;
                                            c1266Me0.U = v413;
                                            c1266Me0.V = c0851Ie0;
                                            c1266Me0.W = sharedPreferences;
                                            c1266Me0.X = c4905im;
                                            c1266Me0.Y = z3;
                                            c1266Me0.Z = i10;
                                            c1266Me0.a0 = i9;
                                            c1266Me0.d0 = 7;
                                            obj3 = c6656pm3.a(context8, c1266Me0);
                                            if (obj3 == obj4) {
                                                return obj4;
                                            }
                                            c4905im.getClass();
                                            c6906qm = (C6906qm) SK.M(C4905im.b(str4, (List) obj3));
                                            boolean z9 = c6906qm == null && AbstractC0570Fm.e(AbstractC0570Fm.d(context8, c6906qm));
                                            if (c6906qm == null) {
                                                i12 = sharedPreferences.getInt("tries_" + c6906qm.a, 0);
                                            } else {
                                                i12 = 0;
                                            }
                                            z4 = v413.U;
                                            z5 = i10 == 0;
                                            String str7 = c6906qm == null ? c6906qm.a : null;
                                            if (c6906qm == null) {
                                                c1994Te07.getClass();
                                                try {
                                                    j = context8.getFilesDir().getUsableSpace();
                                                } catch (Throwable unused) {
                                                    j = 0;
                                                }
                                                int i18 = c6906qm.k;
                                                obj = obj4;
                                                c1266Me02 = c1266Me0;
                                                if (i18 < 1) {
                                                    i18 = 1;
                                                }
                                                if (j < i18 * 2097152) {
                                                    z6 = false;
                                                    boolean z10 = c6906qm == null && ((Set) C0362Dm.d.getValue()).contains(c6906qm.a);
                                                    boolean z11 = i9 != 0;
                                                    boolean z82 = c0851Ie0.a;
                                                    i13 = AbstractC1508Om2.a(enumC2336Wl23, enumC8263wC1) ? 2 : z4 ? 3 : (!z3 || v413.Y) ? z5 ? 5 : 0 : 4;
                                                    if (i13 != 0) {
                                                        c2098Ue0 = new C2098Ue0(false, i13);
                                                    } else {
                                                        int i19 = (str7 == null || AbstractC2396Xa2.p(str7)) ? 6 : z9 ? 7 : i12 >= 1 ? 8 : !z6 ? 9 : z10 ? 10 : z11 ? 11 : !z82 ? 12 : c0851Ie0.b ? 13 : 1;
                                                        c2098Ue0 = new C2098Ue0(i19 == 1, i19);
                                                    }
                                                    c1994Te07.getClass();
                                                    d(context8, c2098Ue0, c6906qm);
                                                    if (c2098Ue0.a && c6906qm != null) {
                                                        c1266Me03 = c1266Me02;
                                                        c1266Me03.Q = null;
                                                        c1266Me03.R = null;
                                                        c1266Me03.S = null;
                                                        c1266Me03.T = null;
                                                        c1266Me03.U = null;
                                                        c1266Me03.V = null;
                                                        c1266Me03.W = null;
                                                        c1266Me03.X = null;
                                                        c1266Me03.d0 = 8;
                                                        obj2 = obj;
                                                        if (c1994Te07.b(context8, c6906qm, i12, c1266Me03) == obj2) {
                                                            return obj2;
                                                        }
                                                    }
                                                    return c0589Fq2;
                                                }
                                            } else {
                                                c1266Me02 = c1266Me0;
                                                obj = obj4;
                                            }
                                            z6 = true;
                                            if (c6906qm == null) {
                                            }
                                            if (i9 != 0) {
                                            }
                                            boolean z822 = c0851Ie0.a;
                                            if (AbstractC1508Om2.a(enumC2336Wl23, enumC8263wC1)) {
                                            }
                                            if (i13 != 0) {
                                            }
                                            c1994Te07.getClass();
                                            d(context8, c2098Ue0, c6906qm);
                                            if (c2098Ue0.a) {
                                                c1266Me03 = c1266Me02;
                                                c1266Me03.Q = null;
                                                c1266Me03.R = null;
                                                c1266Me03.S = null;
                                                c1266Me03.T = null;
                                                c1266Me03.U = null;
                                                c1266Me03.V = null;
                                                c1266Me03.W = null;
                                                c1266Me03.X = null;
                                                c1266Me03.d0 = 8;
                                                obj2 = obj;
                                                if (c1994Te07.b(context8, c6906qm, i12, c1266Me03) == obj2) {
                                                }
                                            }
                                            return c0589Fq2;
                                        }
                                        context7 = context6;
                                        i8 = i7;
                                        c1994Te06 = c1994Te04;
                                    }
                                    i9 = i8;
                                    i10 = i5;
                                    c0851Ie0 = c2;
                                    v413 = v41;
                                    c1994Te07 = c1994Te06;
                                    str4 = str3;
                                    context8 = context7;
                                    boolean z72 = z;
                                    sharedPreferences = sharedPreferences32;
                                    z3 = z72;
                                    c4905im = C4905im.a;
                                    C6656pm c6656pm32 = C6656pm.a;
                                    c1266Me0.Q = c1994Te07;
                                    c1266Me0.R = context8;
                                    c1266Me0.S = str4;
                                    c1266Me0.T = enumC2336Wl23;
                                    c1266Me0.U = v413;
                                    c1266Me0.V = c0851Ie0;
                                    c1266Me0.W = sharedPreferences;
                                    c1266Me0.X = c4905im;
                                    c1266Me0.Y = z3;
                                    c1266Me0.Z = i10;
                                    c1266Me0.a0 = i9;
                                    c1266Me0.d0 = 7;
                                    obj3 = c6656pm32.a(context8, c1266Me0);
                                    if (obj3 == obj4) {
                                    }
                                    c4905im.getClass();
                                    c6906qm = (C6906qm) SK.M(C4905im.b(str4, (List) obj3));
                                    if (c6906qm == null) {
                                    }
                                    if (c6906qm == null) {
                                    }
                                    z4 = v413.U;
                                    if (i10 == 0) {
                                    }
                                    if (c6906qm == null) {
                                    }
                                    if (c6906qm == null) {
                                    }
                                    z6 = true;
                                    if (c6906qm == null) {
                                    }
                                    if (i9 != 0) {
                                    }
                                    boolean z8222 = c0851Ie0.a;
                                    if (AbstractC1508Om2.a(enumC2336Wl23, enumC8263wC1)) {
                                    }
                                    if (i13 != 0) {
                                    }
                                    c1994Te07.getClass();
                                    d(context8, c2098Ue0, c6906qm);
                                    if (c2098Ue0.a) {
                                    }
                                    return c0589Fq2;
                                }
                                d(context3, new C2098Ue0(false, i4), null);
                            }
                        }
                        return c0589Fq22;
                    case 1:
                        str2 = c1266Me0.S;
                        Context context10 = c1266Me0.R;
                        c1994Te0 = c1266Me0.Q;
                        LX2.c(obj3);
                        context2 = context10;
                        r = C4536hI0.w.r(context2);
                        C1682Qe0 c1682Qe02 = new C1682Qe0(r, null);
                        c1266Me0.Q = c1994Te0;
                        c1266Me0.R = context2;
                        c1266Me0.S = str2;
                        c1266Me0.T = r;
                        c1266Me0.d0 = 2;
                        e2 = AbstractC6067nP2.e(20000L, c1682Qe02, c1266Me0);
                        if (e2 != obj4) {
                        }
                        break;
                    case 2:
                        C4536hI0 c4536hI0 = (C4536hI0) c1266Me0.T;
                        String str8 = c1266Me0.S;
                        context3 = c1266Me0.R;
                        c1994Te02 = c1266Me0.Q;
                        LX2.c(obj3);
                        r = c4536hI0;
                        str2 = str8;
                        enumC4787iI0 = (EnumC4787iI0) obj3;
                        if (enumC4787iI0 != null) {
                            C1890Se0 c1890Se02 = new C1890Se0(r, null);
                            c1266Me0.Q = c1994Te02;
                            c1266Me0.R = context3;
                            c1266Me0.S = str2;
                            c1266Me0.T = null;
                            i2 = 3;
                            c1266Me0.d0 = 3;
                            obj3 = AbstractC6067nP2.e(1500L, c1890Se02, c1266Me0);
                            if (obj3 == obj4) {
                            }
                            enumC2336Wl2 = (EnumC2336Wl2) obj3;
                            if (enumC2336Wl2 != null) {
                            }
                            break;
                        }
                        return c0589Fq22;
                    case 3:
                        str2 = c1266Me0.S;
                        Context context11 = c1266Me0.R;
                        C1994Te0 c1994Te014 = c1266Me0.Q;
                        LX2.c(obj3);
                        c1994Te02 = c1994Te014;
                        context3 = context11;
                        i2 = 3;
                        enumC2336Wl2 = (EnumC2336Wl2) obj3;
                        if (enumC2336Wl2 != null) {
                        }
                        return c0589Fq22;
                    case 4:
                        EnumC2336Wl2 enumC2336Wl24 = (EnumC2336Wl2) c1266Me0.T;
                        String str9 = c1266Me0.S;
                        context3 = c1266Me0.R;
                        C1994Te0 c1994Te015 = c1266Me0.Q;
                        LX2.c(obj3);
                        str3 = str9;
                        c1994Te03 = c1994Te015;
                        i2 = 3;
                        i3 = 4;
                        enumC2336Wl22 = enumC2336Wl24;
                        V41 v4142 = (V41) obj3;
                        boolean a22 = AbstractC3211c03.a(context3);
                        int i162 = !AbstractC4088fV2.f(context3).b() ? 1 : 0;
                        if (!AbstractC1508Om2.a(enumC2336Wl22, enumC8263wC12)) {
                        }
                        if (i4 != 0) {
                        }
                        break;
                    case 5:
                        i6 = c1266Me0.Z;
                        boolean z12 = c1266Me0.Y;
                        v412 = c1266Me0.U;
                        enumC2336Wl22 = (EnumC2336Wl2) c1266Me0.T;
                        str3 = c1266Me0.S;
                        context5 = c1266Me0.R;
                        c1994Te05 = c1266Me0.Q;
                        LX2.c(obj3);
                        z2 = z12;
                        enumC2336Wl23 = enumC2336Wl22;
                        context4 = context5;
                        z = z2;
                        V41 v4152 = v412;
                        i5 = i6;
                        c1994Te04 = c1994Te05;
                        v41 = v4152;
                        if (MayaForegroundService.E5.N.getValue() == enumC5732m41) {
                        }
                        c1994Te04.getClass();
                        c2 = c(context4);
                        SharedPreferences sharedPreferences322 = context4.getSharedPreferences("maya_free_character", 0);
                        context6 = context4;
                        currentTimeMillis = System.currentTimeMillis();
                        if (i7 == 0) {
                        }
                        c1994Te06 = c1994Te04;
                        enumC8263wC1 = enumC8263wC12;
                        c0589Fq2 = c0589Fq22;
                        context7 = context6;
                        i8 = i7;
                        i9 = i8;
                        i10 = i5;
                        c0851Ie0 = c2;
                        v413 = v41;
                        c1994Te07 = c1994Te06;
                        str4 = str3;
                        context8 = context7;
                        boolean z722 = z;
                        sharedPreferences = sharedPreferences322;
                        z3 = z722;
                        c4905im = C4905im.a;
                        C6656pm c6656pm322 = C6656pm.a;
                        c1266Me0.Q = c1994Te07;
                        c1266Me0.R = context8;
                        c1266Me0.S = str4;
                        c1266Me0.T = enumC2336Wl23;
                        c1266Me0.U = v413;
                        c1266Me0.V = c0851Ie0;
                        c1266Me0.W = sharedPreferences;
                        c1266Me0.X = c4905im;
                        c1266Me0.Y = z3;
                        c1266Me0.Z = i10;
                        c1266Me0.a0 = i9;
                        c1266Me0.d0 = 7;
                        obj3 = c6656pm322.a(context8, c1266Me0);
                        if (obj3 == obj4) {
                        }
                        c4905im.getClass();
                        c6906qm = (C6906qm) SK.M(C4905im.b(str4, (List) obj3));
                        if (c6906qm == null) {
                        }
                        if (c6906qm == null) {
                        }
                        z4 = v413.U;
                        if (i10 == 0) {
                        }
                        if (c6906qm == null) {
                        }
                        if (c6906qm == null) {
                        }
                        z6 = true;
                        if (c6906qm == null) {
                        }
                        if (i9 != 0) {
                        }
                        boolean z82222 = c0851Ie0.a;
                        if (AbstractC1508Om2.a(enumC2336Wl23, enumC8263wC1)) {
                        }
                        if (i13 != 0) {
                        }
                        c1994Te07.getClass();
                        d(context8, c2098Ue0, c6906qm);
                        if (c2098Ue0.a) {
                        }
                        return c0589Fq2;
                    case 6:
                        long j3 = c1266Me0.b0;
                        int i20 = c1266Me0.a0;
                        i5 = c1266Me0.Z;
                        z = c1266Me0.Y;
                        sharedPreferences2 = c1266Me0.W;
                        c2 = c1266Me0.V;
                        v41 = c1266Me0.U;
                        enumC2336Wl23 = (EnumC2336Wl2) c1266Me0.T;
                        String str10 = c1266Me0.S;
                        Context context12 = c1266Me0.R;
                        c1994Te08 = c1266Me0.Q;
                        LX2.c(obj3);
                        enumC8263wC1 = enumC8263wC12;
                        str6 = str10;
                        i11 = i20;
                        str5 = "catalog_at";
                        c0589Fq2 = c0589Fq22;
                        context9 = context12;
                        currentTimeMillis = j3;
                        if (!(obj3 instanceof C5406km)) {
                        }
                        i10 = i5;
                        c0851Ie0 = c2;
                        v413 = v41;
                        c1994Te07 = c1994Te08;
                        i9 = i11;
                        str4 = str6;
                        z3 = z;
                        sharedPreferences = sharedPreferences2;
                        context8 = context9;
                        c4905im = C4905im.a;
                        C6656pm c6656pm3222 = C6656pm.a;
                        c1266Me0.Q = c1994Te07;
                        c1266Me0.R = context8;
                        c1266Me0.S = str4;
                        c1266Me0.T = enumC2336Wl23;
                        c1266Me0.U = v413;
                        c1266Me0.V = c0851Ie0;
                        c1266Me0.W = sharedPreferences;
                        c1266Me0.X = c4905im;
                        c1266Me0.Y = z3;
                        c1266Me0.Z = i10;
                        c1266Me0.a0 = i9;
                        c1266Me0.d0 = 7;
                        obj3 = c6656pm3222.a(context8, c1266Me0);
                        if (obj3 == obj4) {
                        }
                        c4905im.getClass();
                        c6906qm = (C6906qm) SK.M(C4905im.b(str4, (List) obj3));
                        if (c6906qm == null) {
                        }
                        if (c6906qm == null) {
                        }
                        z4 = v413.U;
                        if (i10 == 0) {
                        }
                        if (c6906qm == null) {
                        }
                        if (c6906qm == null) {
                        }
                        z6 = true;
                        if (c6906qm == null) {
                        }
                        if (i9 != 0) {
                        }
                        boolean z822222 = c0851Ie0.a;
                        if (AbstractC1508Om2.a(enumC2336Wl23, enumC8263wC1)) {
                        }
                        if (i13 != 0) {
                        }
                        c1994Te07.getClass();
                        d(context8, c2098Ue0, c6906qm);
                        if (c2098Ue0.a) {
                        }
                        return c0589Fq2;
                    case 7:
                        i9 = c1266Me0.a0;
                        i10 = c1266Me0.Z;
                        z3 = c1266Me0.Y;
                        c4905im = c1266Me0.X;
                        sharedPreferences = c1266Me0.W;
                        c0851Ie0 = c1266Me0.V;
                        v413 = c1266Me0.U;
                        enumC2336Wl23 = (EnumC2336Wl2) c1266Me0.T;
                        str4 = c1266Me0.S;
                        context8 = c1266Me0.R;
                        c1994Te07 = c1266Me0.Q;
                        LX2.c(obj3);
                        enumC8263wC1 = enumC8263wC12;
                        c0589Fq2 = c0589Fq22;
                        c4905im.getClass();
                        c6906qm = (C6906qm) SK.M(C4905im.b(str4, (List) obj3));
                        if (c6906qm == null) {
                        }
                        if (c6906qm == null) {
                        }
                        z4 = v413.U;
                        if (i10 == 0) {
                        }
                        if (c6906qm == null) {
                        }
                        if (c6906qm == null) {
                        }
                        z6 = true;
                        if (c6906qm == null) {
                        }
                        if (i9 != 0) {
                        }
                        boolean z8222222 = c0851Ie0.a;
                        if (AbstractC1508Om2.a(enumC2336Wl23, enumC8263wC1)) {
                        }
                        if (i13 != 0) {
                        }
                        c1994Te07.getClass();
                        d(context8, c2098Ue0, c6906qm);
                        if (c2098Ue0.a) {
                        }
                        return c0589Fq2;
                    case 8:
                        LX2.c(obj3);
                        c0589Fq2 = c0589Fq22;
                        return c0589Fq2;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c1266Me0 = new DS(cs);
        Object obj32 = c1266Me0.c0;
        Object obj42 = EnumC7579tT.N;
        i = c1266Me0.d0;
        EnumC5732m41 enumC5732m412 = EnumC5732m41.O;
        EnumC8263wC1 enumC8263wC122 = EnumC8263wC1.P;
        C0589Fq2 c0589Fq222 = C0589Fq2.a;
        switch (i) {
        }
    }

    public static C0851Ie0 c(Context context) {
        Network activeNetwork;
        try {
            Object systemService = context.getSystemService("connectivity");
            NetworkCapabilities networkCapabilities = null;
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null) {
                networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
            }
            if (connectivityManager != null && networkCapabilities != null) {
                return new C0851Ie0(networkCapabilities.hasCapability(12) && networkCapabilities.hasCapability(16), !(networkCapabilities.hasCapability(11) && !connectivityManager.isActiveNetworkMetered()));
            }
            return new C0851Ie0(false, true);
        } catch (Throwable unused) {
            return new C0851Ie0(false, true);
        }
    }

    public static void d(Context context, C2098Ue0 c2098Ue0, C6906qm c6906qm) {
        String str;
        String str2;
        boolean z = c2098Ue0.a;
        String str3 = z ? "fetch" : "skip";
        switch (c2098Ue0.b) {
            case 1:
                str = "first_try_unmetered";
                break;
            case 2:
                str = "not_free";
                break;
            case 3:
                str = "orb_chosen";
                break;
            case 4:
                str = "low_ram";
                break;
            case 5:
                str = "battery_saver";
                break;
            case 6:
                str = "no_free_character";
                break;
            case 7:
                str = "already_installed";
                break;
            case 8:
                str = "already_tried";
                break;
            case 9:
                str = "low_storage";
                break;
            case 10:
                str = "download_in_progress";
                break;
            case 11:
                str = "session_starting";
                break;
            case 12:
                str = "offline";
                break;
            case TYPE_UINT32_VALUE:
                str = "metered";
                break;
            default:
                throw null;
        }
        if (c6906qm == null || (str2 = c6906qm.a) == null) {
            str2 = "-";
        }
        StringBuilder o = AbstractC8195vw.o("decided=", str3, " why=", str, " char=");
        o.append(str2);
        String sb = o.toString();
        String str4 = sb + " day=" + (System.currentTimeMillis() / 86400000);
        SharedPreferences sharedPreferences = context.getSharedPreferences("maya_free_character", 0);
        String str5 = "";
        if (z || !TX2.b(sharedPreferences.getString("last_said", ""), str4)) {
            sharedPreferences.edit().putString("last_said", str4).apply();
            if (c6906qm != null) {
                str5 = " mb=" + c6906qm.k;
            }
            e("AVATAR free fetch " + sb + str5);
        }
    }

    public static void e(String str) {
        try {
            W5.c(str);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:1|(2:3|(10:5|6|(1:(4:9|10|11|12)(2:83|84))(2:85|(2:87|88)(8:89|90|91|(6:93|94|(3:96|97|98)|101|(7:103|(1:104)|107|(1:115)|111|(1:113)|114)|117)(13:121|122|123|124|125|126|127|128|129|130|131|132|(1:134)(1:135))|53|(2:73|74)|55|(8:57|(1:58)|61|(1:70)|65|(1:67)|68|69)(1:72)))|13|14|(1:16)(2:40|(1:42)(3:43|44|(1:46)(3:47|(1:49)|50)))|(2:36|37)|18|(7:20|(1:21)|24|(1:32)|28|(1:30)|31)|34))|155|6|(0)(0)|13|14|(0)(0)|(0)|18|(0)|34|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01a9, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01ca A[Catch: all -> 0x01a9, TRY_ENTER, TryCatch #3 {all -> 0x01a9, blocks: (B:14:0x01a6, B:16:0x01ca, B:40:0x01d7, B:42:0x01db, B:43:0x01e4, B:46:0x01ea, B:47:0x01f1, B:49:0x01f5), top: B:13:0x01a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01d7 A[Catch: all -> 0x01a9, TryCatch #3 {all -> 0x01a9, blocks: (B:14:0x01a6, B:16:0x01ca, B:40:0x01d7, B:42:0x01db, B:43:0x01e4, B:46:0x01ea, B:47:0x01f1, B:49:0x01f5), top: B:13:0x01a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x028f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Context context, C6906qm c6906qm, int i, CS cs) {
        C1163Le0 c1163Le0;
        int i2;
        ?? obj;
        String str;
        C1994Te0 c1994Te0;
        boolean z;
        C1994Te0 c1994Te02;
        boolean z2;
        InterfaceC1090Km interfaceC1090Km;
        Q7 q7;
        Object value;
        InterfaceC1090Km interfaceC1090Km2;
        UG1 ug1;
        Object value2;
        UG1 ug12;
        int i3;
        Object value3;
        Context context2 = context;
        C6906qm c6906qm2 = c6906qm;
        if (cs instanceof C1163Le0) {
            c1163Le0 = (C1163Le0) cs;
            int i4 = c1163Le0.X;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c1163Le0.X = i4 - Integer.MIN_VALUE;
                Object obj2 = c1163Le0.V;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = c1163Le0.X;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i2 != 0) {
                    LX2.c(obj2);
                    C0362Dm c0362Dm = C0362Dm.a;
                    if (!C0362Dm.b(c6906qm2.a)) {
                        d(context2, new C2098Ue0(false, 10), c6906qm2);
                        return c0589Fq2;
                    }
                    obj = new Object();
                    obj.N = "cancelled";
                    try {
                        C1163Le0 c1163Le02 = c1163Le0;
                        boolean commit = context2.getSharedPreferences("maya_free_character", 0).edit().putInt("tries_" + c6906qm2.a, i + 1).putLong("tried_at_" + c6906qm2.a, System.currentTimeMillis()).commit();
                        if (commit) {
                            try {
                                C0021Ae2 c0021Ae2 = C1401Nm.a;
                                q7 = new Q7(context2, 4);
                                c1994Te02 = this;
                                try {
                                    try {
                                        c1163Le02.Q = c1994Te02;
                                        c1163Le02.R = context2;
                                        c1163Le02.S = c6906qm2;
                                        c1163Le02.T = obj;
                                    } catch (C0955Je0 unused) {
                                        z2 = commit;
                                        interfaceC1090Km = null;
                                        z = z2;
                                        c1994Te0 = c1994Te02;
                                        interfaceC1090Km2 = interfaceC1090Km;
                                        ug12 = obj;
                                        if (interfaceC1090Km2 != null) {
                                        }
                                        if (z) {
                                        }
                                        C0362Dm c0362Dm2 = C0362Dm.a;
                                        C0362Dm.a(c6906qm2.a);
                                        if (z) {
                                        }
                                        return c0589Fq2;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                }
                                try {
                                    c1163Le02.U = commit;
                                    c1163Le02.X = 1;
                                    z2 = commit;
                                    interfaceC1090Km = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    z2 = commit;
                                    z = z2;
                                    c1994Te0 = c1994Te02;
                                    str = " installed=";
                                    ug1 = obj;
                                    if (z) {
                                    }
                                    C0362Dm c0362Dm3 = C0362Dm.a;
                                    C0362Dm.a(c6906qm2.a);
                                    if (!z) {
                                    }
                                }
                            } catch (C0955Je0 unused2) {
                                c1994Te02 = this;
                            } catch (Throwable th3) {
                                th = th3;
                                c1994Te02 = this;
                            }
                            try {
                                obj2 = KX2.h(AbstractC7349sY.b, new C1297Mm(context2, c6906qm2, q7, null), c1163Le02);
                                if (obj2 == enumC7579tT) {
                                    return enumC7579tT;
                                }
                                z = z2;
                                c1994Te0 = c1994Te02;
                                obj = obj;
                            } catch (C0955Je0 unused3) {
                                z = z2;
                                c1994Te0 = c1994Te02;
                                interfaceC1090Km2 = interfaceC1090Km;
                                ug12 = obj;
                                if (interfaceC1090Km2 != null) {
                                }
                                if (z) {
                                }
                                C0362Dm c0362Dm22 = C0362Dm.a;
                                C0362Dm.a(c6906qm2.a);
                                if (z) {
                                }
                                return c0589Fq2;
                            } catch (Throwable th4) {
                                th = th4;
                                z = z2;
                                c1994Te0 = c1994Te02;
                                str = " installed=";
                                ug1 = obj;
                                if (z) {
                                }
                                C0362Dm c0362Dm32 = C0362Dm.a;
                                C0362Dm.a(c6906qm2.a);
                                if (!z) {
                                }
                            }
                        } else {
                            try {
                                e("AVATAR free fetch aborted why=attempt_not_saved char=" + c6906qm2.a);
                                if (commit) {
                                    try {
                                        context2.getSharedPreferences("maya_free_character", 0).edit().putString("result_" + c6906qm2.a, (String) obj.N).apply();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                C0362Dm c0362Dm4 = C0362Dm.a;
                                C0362Dm.a(c6906qm2.a);
                                if (commit) {
                                    M92 m92 = f;
                                    do {
                                        value = m92.getValue();
                                    } while (!m92.h(value, new Integer(((Number) value).intValue() + 1)));
                                    String str2 = e;
                                    if (!TX2.b(obj.N, "cancelled") || !(!AbstractC2396Xa2.p(str2))) {
                                        str2 = null;
                                    }
                                    e("AVATAR free fetch result=" + obj.N + " char=" + c6906qm2.a + " installed=0" + (str2 != null ? " why=".concat(str2) : ""));
                                }
                                return c0589Fq2;
                            } catch (Throwable th5) {
                                th = th5;
                                c1994Te0 = this;
                                z = commit;
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        str = " installed=";
                        c1994Te0 = this;
                        z = false;
                        ug1 = obj;
                    }
                    str = " installed=";
                    ug1 = obj;
                    if (z) {
                        try {
                            c1994Te0.getClass();
                            context2.getSharedPreferences("maya_free_character", 0).edit().putString("result_" + c6906qm2.a, (String) ug1.N).apply();
                        } catch (Throwable unused5) {
                        }
                    }
                    C0362Dm c0362Dm322 = C0362Dm.a;
                    C0362Dm.a(c6906qm2.a);
                    if (!z) {
                        throw th;
                    }
                    M92 m922 = f;
                    do {
                        value2 = m922.getValue();
                    } while (!m922.h(value2, new Integer(((Number) value2).intValue() + 1)));
                    String str3 = e;
                    if (!TX2.b(ug1.N, "cancelled") || !(!AbstractC2396Xa2.p(str3))) {
                        str3 = null;
                    }
                    String str4 = "AVATAR free fetch result=" + ug1.N + " char=" + c6906qm2.a + str + 0 + (str3 != null ? " why=".concat(str3) : "");
                    c1994Te0.getClass();
                    e(str4);
                    throw th;
                }
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z3 = c1163Le0.U;
                UG1 ug13 = c1163Le0.T;
                C6906qm c6906qm3 = c1163Le0.S;
                Context context3 = c1163Le0.R;
                C1994Te0 c1994Te03 = c1163Le0.Q;
                try {
                    LX2.c(obj2);
                    z = z3;
                    obj = ug13;
                    c6906qm2 = c6906qm3;
                    context2 = context3;
                    c1994Te0 = c1994Te03;
                    interfaceC1090Km = null;
                } catch (C0955Je0 unused6) {
                    z = z3;
                    obj = ug13;
                    c6906qm2 = c6906qm3;
                    context2 = context3;
                    c1994Te0 = c1994Te03;
                    interfaceC1090Km = null;
                    interfaceC1090Km2 = interfaceC1090Km;
                    ug12 = obj;
                    if (interfaceC1090Km2 != null) {
                    }
                    if (z) {
                    }
                    C0362Dm c0362Dm222 = C0362Dm.a;
                    C0362Dm.a(c6906qm2.a);
                    if (z) {
                    }
                    return c0589Fq2;
                } catch (Throwable th7) {
                    th = th7;
                    z = z3;
                    ug1 = ug13;
                    c6906qm2 = c6906qm3;
                    context2 = context3;
                    c1994Te0 = c1994Te03;
                    str = " installed=";
                }
                interfaceC1090Km2 = (InterfaceC1090Km) obj2;
                ug12 = obj;
                if (interfaceC1090Km2 != null) {
                    ug12.N = "stopped_metered";
                    i3 = AbstractC0570Fm.d(context2, c6906qm2).size();
                } else if (interfaceC1090Km2 instanceof C0778Hm) {
                    ug12.N = "done";
                    i3 = ((C0778Hm) interfaceC1090Km2).a;
                } else if (interfaceC1090Km2 instanceof C0986Jm) {
                    ug12.N = "failed";
                    i3 = ((C0986Jm) interfaceC1090Km2).b;
                } else {
                    if (interfaceC1090Km2 instanceof C0882Im) {
                        ug12.N = "failed";
                    }
                    i3 = 0;
                }
                if (z) {
                    try {
                        c1994Te0.getClass();
                        context2.getSharedPreferences("maya_free_character", 0).edit().putString("result_" + c6906qm2.a, (String) ug12.N).apply();
                    } catch (Throwable unused7) {
                    }
                }
                C0362Dm c0362Dm2222 = C0362Dm.a;
                C0362Dm.a(c6906qm2.a);
                if (z) {
                    M92 m923 = f;
                    do {
                        value3 = m923.getValue();
                    } while (!m923.h(value3, new Integer(((Number) value3).intValue() + 1)));
                    String str5 = e;
                    if (!TX2.b(ug12.N, "cancelled") || !(!AbstractC2396Xa2.p(str5))) {
                        str5 = null;
                    }
                    String str6 = "AVATAR free fetch result=" + ug12.N + " char=" + c6906qm2.a + " installed=" + i3 + (str5 != null ? " why=".concat(str5) : "");
                    c1994Te0.getClass();
                    e(str6);
                }
                return c0589Fq2;
            }
        }
        c1163Le0 = new C1163Le0(this, cs);
        Object obj22 = c1163Le0.V;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = c1163Le0.X;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i2 != 0) {
        }
        interfaceC1090Km2 = (InterfaceC1090Km) obj22;
        ug12 = obj;
        if (interfaceC1090Km2 != null) {
        }
        if (z) {
        }
        C0362Dm c0362Dm22222 = C0362Dm.a;
        C0362Dm.a(c6906qm2.a);
        if (z) {
        }
        return c0589Fq22;
    }
}
