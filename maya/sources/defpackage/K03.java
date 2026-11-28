package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public abstract class K03 {
    public static volatile String a = "";
    public static volatile long b;

    /* JADX WARN: Removed duplicated region for block: B:26:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z, TO to, int i, int i2) {
        boolean z2;
        int i3;
        Object Q;
        C0767Hj0 c0767Hj0;
        Object k;
        Object k2;
        Object k3;
        Object k4;
        Object Q2;
        boolean g;
        Object Q3;
        String obj;
        String str;
        boolean z3;
        C5276kF1 v;
        to.d0(-1126124396);
        int i4 = (i & 14) == 0 ? (to.i(interfaceC0439Ef0) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i4 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i4 |= 384;
        } else if ((i & 896) == 0) {
            z2 = z;
            i4 |= to.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            i3 = i4;
            if ((i3 & 731) == 146 || !to.F()) {
                boolean z4 = i5 == 0 ? false : z2;
                Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
                to.b0(1230112668);
                Q = to.Q();
                c0767Hj0 = OO.a;
                C7562tO2 c7562tO2 = C7562tO2.d0;
                if (Q == c0767Hj0) {
                    Q = AbstractC6454oy.c(RQ2.b(context, "android.permission.READ_CONTACTS") == 0, c7562tO2, to);
                }
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
                k = AbstractC2628Zg2.k(1230115295, to, false);
                if (k == c0767Hj0) {
                    k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                    to.l0(k);
                }
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
                k2 = AbstractC2628Zg2.k(1230117092, to, false);
                if (k2 == c0767Hj0) {
                    k2 = AbstractC6217o03.g(H30.N, c7562tO2);
                    to.l0(k2);
                }
                InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
                k3 = AbstractC2628Zg2.k(1230119900, to, false);
                if (k3 == c0767Hj0) {
                    k3 = AbstractC6217o03.g("", c7562tO2);
                    to.l0(k3);
                }
                InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
                k4 = AbstractC2628Zg2.k(1230124230, to, false);
                if (k4 == c0767Hj0) {
                    k4 = AbstractC5894mj.f(to);
                }
                C6986r52 c6986r52 = (C6986r52) k4;
                to.r(false);
                H2 h2 = new H2(6);
                to.b0(1230129491);
                Q2 = to.Q();
                if (Q2 == c0767Hj0) {
                    Q2 = new C6975r3(interfaceC1367Nd1, 24);
                    to.l0(Q2);
                }
                to.r(false);
                C6315oP0 r = AbstractC2819aR2.r(h2, (InterfaceC0543Ff0) Q2, to, 56);
                C6315oP0 r2 = AbstractC2819aR2.r(new H2(7), new A1(interfaceC0439Ef0, context, interfaceC0543Ff0), to, 8);
                Boolean bool = (Boolean) interfaceC1367Nd1.getValue();
                bool.getClass();
                AbstractC6793qJ2.e(to, new VQ(null, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd13, context), bool);
                String str2 = (String) interfaceC1367Nd14.getValue();
                List list = (List) interfaceC1367Nd13.getValue();
                to.b0(1230183053);
                g = to.g(str2) | to.g(list);
                Q3 = to.Q();
                if (!g || Q3 == c0767Hj0) {
                    obj = AbstractC1564Pa2.s0((String) interfaceC1367Nd14.getValue()).toString();
                    if (obj.length() != 0) {
                        Q3 = (List) interfaceC1367Nd13.getValue();
                    } else {
                        StringBuilder sb = new StringBuilder();
                        int length = obj.length();
                        for (int i6 = 0; i6 < length; i6++) {
                            char charAt = obj.charAt(i6);
                            if (Character.isDigit(charAt)) {
                                sb.append(charAt);
                            }
                        }
                        String sb2 = sb.toString();
                        List list2 = (List) interfaceC1367Nd13.getValue();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : list2) {
                            C3067bR c3067bR = (C3067bR) obj2;
                            if (AbstractC1564Pa2.x(c3067bR.a, obj, true)) {
                                str = obj;
                            } else {
                                if (sb2.length() > 0) {
                                    StringBuilder sb3 = new StringBuilder();
                                    String str3 = c3067bR.b;
                                    int length2 = str3.length();
                                    int i7 = 0;
                                    while (i7 < length2) {
                                        String str4 = obj;
                                        char charAt2 = str3.charAt(i7);
                                        if (Character.isDigit(charAt2)) {
                                            sb3.append(charAt2);
                                        }
                                        i7++;
                                        obj = str4;
                                    }
                                    str = obj;
                                    if (!AbstractC1564Pa2.x(sb3.toString(), sb2, false)) {
                                    }
                                } else {
                                    str = obj;
                                }
                                obj = str;
                            }
                            arrayList.add(obj2);
                            obj = str;
                        }
                        Q3 = arrayList;
                    }
                    to.l0(Q3);
                }
                to.r(false);
                AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(227682524, to, new C2665Zq(z4, c6986r52, interfaceC0543Ff0, interfaceC0439Ef0, interfaceC1367Nd13)), null, AbstractC1416Np2.o(-1560187298, to, new C5476l3(interfaceC0439Ef0, 8)), null, AbstractC1416Np2.o(946910176, to, new C3671dr(z4, 2)), AbstractC1416Np2.o(52975265, to, new ZQ((List) Q3, z4, c6986r52, interfaceC1367Nd1, r, r2, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC0543Ff0, interfaceC0439Ef0)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, (i3 & 14) | 1772592, 0, 16276);
                z3 = z4;
            } else {
                to.V();
                z3 = z2;
            }
            v = to.v();
            if (v == null) {
                v.d = new C0879Il0(interfaceC0439Ef0, interfaceC0543Ff0, z3, i, i2, 2);
                return;
            }
            return;
        }
        z2 = z;
        i3 = i4;
        if ((i3 & 731) == 146) {
        }
        if (i5 == 0) {
        }
        Context context2 = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(1230112668);
        Q = to.Q();
        c0767Hj0 = OO.a;
        C7562tO2 c7562tO22 = C7562tO2.d0;
        if (Q == c0767Hj0) {
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) Q;
        k = AbstractC2628Zg2.k(1230115295, to, false);
        if (k == c0767Hj0) {
        }
        InterfaceC1367Nd1 interfaceC1367Nd122 = (InterfaceC1367Nd1) k;
        k2 = AbstractC2628Zg2.k(1230117092, to, false);
        if (k2 == c0767Hj0) {
        }
        InterfaceC1367Nd1 interfaceC1367Nd132 = (InterfaceC1367Nd1) k2;
        k3 = AbstractC2628Zg2.k(1230119900, to, false);
        if (k3 == c0767Hj0) {
        }
        InterfaceC1367Nd1 interfaceC1367Nd142 = (InterfaceC1367Nd1) k3;
        k4 = AbstractC2628Zg2.k(1230124230, to, false);
        if (k4 == c0767Hj0) {
        }
        C6986r52 c6986r522 = (C6986r52) k4;
        to.r(false);
        H2 h22 = new H2(6);
        to.b0(1230129491);
        Q2 = to.Q();
        if (Q2 == c0767Hj0) {
        }
        to.r(false);
        C6315oP0 r3 = AbstractC2819aR2.r(h22, (InterfaceC0543Ff0) Q2, to, 56);
        C6315oP0 r22 = AbstractC2819aR2.r(new H2(7), new A1(interfaceC0439Ef0, context2, interfaceC0543Ff0), to, 8);
        Boolean bool2 = (Boolean) interfaceC1367Nd15.getValue();
        bool2.getClass();
        AbstractC6793qJ2.e(to, new VQ(null, interfaceC1367Nd15, interfaceC1367Nd122, interfaceC1367Nd132, context2), bool2);
        String str22 = (String) interfaceC1367Nd142.getValue();
        List list3 = (List) interfaceC1367Nd132.getValue();
        to.b0(1230183053);
        g = to.g(str22) | to.g(list3);
        Q3 = to.Q();
        if (!g) {
        }
        obj = AbstractC1564Pa2.s0((String) interfaceC1367Nd142.getValue()).toString();
        if (obj.length() != 0) {
        }
        to.l0(Q3);
        to.r(false);
        AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(227682524, to, new C2665Zq(z4, c6986r522, interfaceC0543Ff0, interfaceC0439Ef0, interfaceC1367Nd132)), null, AbstractC1416Np2.o(-1560187298, to, new C5476l3(interfaceC0439Ef0, 8)), null, AbstractC1416Np2.o(946910176, to, new C3671dr(z4, 2)), AbstractC1416Np2.o(52975265, to, new ZQ((List) Q3, z4, c6986r522, interfaceC1367Nd15, r3, r22, interfaceC1367Nd122, interfaceC1367Nd132, interfaceC1367Nd142, interfaceC0543Ff0, interfaceC0439Ef0)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, (i3 & 14) | 1772592, 0, 16276);
        z3 = z4;
        v = to.v();
        if (v == null) {
        }
    }

    public static final void b(C3067bR c3067bR, boolean z, boolean z2, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        long b2;
        String upperCase;
        long j;
        to.d0(1834508753);
        if ((i & 14) == 0) {
            i2 = (to.g(c3067bR) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 o = a.o(androidx.compose.foundation.a.e(d.d(c9113zb1, 1.0f), false, null, null, interfaceC0439Ef0, 7), 0.0f, 10, 1);
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z3 = to.a instanceof InterfaceC1693Qh;
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, b3);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 f = LZ2.f(d.l(c9113zb1, 34), AbstractC6304oM1.a);
            if (z2) {
                C1589Ph.a.a();
                b2 = C1589Ph.c().k;
            } else {
                C1589Ph.a.a();
                b2 = ZK.b(0.16f, C1589Ph.c().k);
            }
            InterfaceC0216Cb1 b4 = androidx.compose.foundation.a.b(f, b2, PO2.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b4);
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, e);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            if (z2) {
                upperCase = "✓";
            } else {
                Character F = AbstractC1564Pa2.F(c3067bR.a);
                upperCase = F != null ? String.valueOf(F.charValue()).toUpperCase(Locale.ROOT) : "?";
            }
            if (z2) {
                C1589Ph.a.a();
                j = C1589Ph.c().p;
            } else {
                C1589Ph.a.a();
                j = C1589Ph.c().k;
            }
            AbstractC2020Tk2.b(upperCase, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
            to.r(true);
            AbstractC8216w03.a(to, d.p(c9113zb1, 12));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i5 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, a2);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(c3067bR.a, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(16.0f, 24.0f, C3370ce0.R, 0.0f), to, 0, 0, 65530);
            c1589Ph.a();
            AbstractC2020Tk2.b(c3067bR.b, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
            to.r(true);
            to.b0(-1599794953);
            if (z && z2) {
                String g = p13.g(R.string.settings_safety_contacts_selected, to);
                c1589Ph.a();
                AbstractC2020Tk2.b(g, null, C1589Ph.c().k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
            }
            to.r(false);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2816aR(c3067bR, z, z2, interfaceC0439Ef0, i);
        }
    }

    public static final String c(String str) {
        String obj = AbstractC1564Pa2.s0(str).toString();
        StringBuilder sb = new StringBuilder();
        int length = obj.length();
        for (int i = 0; i < length; i++) {
            char charAt = obj.charAt(i);
            if (Character.isDigit(charAt)) {
                sb.append(charAt);
            }
        }
        String sb2 = sb.toString();
        if (sb2.length() == 0) {
            return "";
        }
        if (AbstractC2396Xa2.u(obj, "+", false)) {
            sb2 = "+".concat(sb2);
        }
        return sb2;
    }

    public static OI0 d() {
        return UG.g0(TK.m(new ZK(e().f), new ZK(e().s)), 0.0f, 0.0f, 14);
    }

    public static O31 e() {
        C1589Ph.a.a();
        return C1589Ph.c();
    }

    public static long f() {
        return e().k;
    }

    public static long g() {
        return e().p;
    }

    public static long h() {
        return e().q;
    }
}
