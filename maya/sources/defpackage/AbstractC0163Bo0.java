package defpackage;

import android.content.res.Configuration;
import android.net.Uri;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.regex.Pattern;

/* renamed from: Bo0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0163Bo0 {
    public static final List a = TK.m(new C7420sp2("⛈️", "Thunderstorm", M03.t0()), new C7420sp2("🌩️", "Thunderstorm", M03.t0()), new C7420sp2("🌧️", "Rain", M03.Q()), new C7420sp2("🌦️", "Showers", M03.Q()), new C7420sp2("❄️", "Snow", M03.A0()), new C7420sp2("🌫️", "Fog", M03.A0()), new C7420sp2("☀️", "Clear", M03.w0()), new C7420sp2("⛅", "Partly cloudy", M03.A0()), new C7420sp2("☁️", "Cloudy", M03.A0()));

    public static final void a(long j, boolean z, TO to, int i) {
        int i2;
        to.d0(-1862786432);
        int i3 = (i & 14) == 0 ? (to.f(j) ? 4 : 2) | i : i;
        if ((i & 112) == 0) {
            i3 |= to.h(z) ? 32 : 16;
        }
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
            i2 = i;
        } else {
            C3696dx0 e = BX2.e(0, to, "spotlight");
            C2945ax0 a2 = BX2.a(e, 0.85f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(4200, 0, AbstractC5473l20.a, 2), 2, 4), "breathe", to, 29112, 0);
            C2945ax0 a3 = BX2.a(e, 0.0f, 1.0f, AbstractC4833iT2.m(AbstractC4833iT2.q(11000, 0, AbstractC5473l20.d, 2), 0, 6), "drift", to, 29112, 0);
            to.b0(-1512557041);
            Object Q = to.Q();
            Object obj = Q;
            if (Q == OO.a) {
                ArrayList arrayList = new ArrayList(14);
                for (int i4 = 0; i4 < 14; i4++) {
                    DE1.N.getClass();
                    AbstractC5713m0 abstractC5713m0 = DE1.O;
                    arrayList.add(new C7420sp2(Float.valueOf(abstractC5713m0.d()), Float.valueOf(abstractC5713m0.d()), Float.valueOf((abstractC5713m0.d() * 1.6f) + 1.1f)));
                }
                to.l0(arrayList);
                obj = arrayList;
            }
            to.r(false);
            i2 = i;
            FY2.a(d.c, new C7664to0(z, j, (List) obj, a2, a3), to, 6);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7914uo0(i2, j, z);
        }
    }

    public static final void b(long j, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        int i2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        C0767Hj0 c0767Hj0;
        int i3;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        C6315oP0 c6315oP0;
        boolean z;
        InterfaceC1367Nd1 interfaceC1367Nd13;
        TO to2 = to;
        to2.d0(-1016675071);
        if ((i & 14) == 0) {
            i2 = (to2.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to2.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to2.i(interfaceC0959Jf0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i2;
        if ((i4 & 731) == 146 && to.F()) {
            to.V();
        } else {
            to2.b0(-2048598755);
            Object Q = to.Q();
            C0767Hj0 c0767Hj02 = OO.a;
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q == c0767Hj02) {
                Q = AbstractC6217o03.g("", c7562tO2);
                to2.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) Q;
            Object k = AbstractC2628Zg2.k(-2048596955, to2, false);
            if (k == c0767Hj02) {
                k = AbstractC6217o03.g(null, c7562tO2);
                to2.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k;
            to2.r(false);
            H2 h2 = new H2(1);
            to2.b0(-2048592372);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj02) {
                Q2 = new E80(interfaceC1367Nd15, 9);
                to2.l0(Q2);
            }
            to2.r(false);
            C6315oP0 r = AbstractC2819aR2.r(h2, (InterfaceC0543Ff0) Q2, to2, 56);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
            int i5 = to2.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to2, d);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z2 = to2.a instanceof InterfaceC1693Qh;
            if (!z2) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to2.O) {
                to2.m(c0995Jo0);
            } else {
                to.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to2, c6060nO, a2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to2, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to2, i5, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to2, c6060nO4, h);
            to2.b0(1845247192);
            if (((Uri) interfaceC1367Nd15.getValue()) != null) {
                InterfaceC0216Cb1 f = LZ2.f(c9113zb1, AbstractC6304oM1.b(999));
                C1589Ph c1589Ph = C1589Ph.a;
                c1589Ph.a();
                InterfaceC0216Cb1 b = a.b(f, ZK.b(0.42f, C1589Ph.c().i), PO2.a);
                to2.b0(1845254036);
                Object Q3 = to.Q();
                if (Q3 == c0767Hj02) {
                    Q3 = new C8750y90(interfaceC1367Nd15, 12);
                    to2.l0(Q3);
                }
                to2.r(false);
                InterfaceC0216Cb1 e = a.e(b, false, null, null, (InterfaceC0439Ef0) Q3, 7);
                float f2 = X51.c;
                float f3 = X51.b;
                InterfaceC0216Cb1 n2 = androidx.compose.foundation.layout.a.n(e, f2, f3);
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to2, 48);
                int i6 = to2.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to2, n2);
                if (!z2) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to2.O) {
                    to2.m(c0995Jo0);
                } else {
                    to.o0();
                }
                YQ2.c(to2, c6060nO, b2);
                YQ2.c(to2, c6060nO2, n3);
                if (to2.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                    AbstractC4244g8.n(i6, to2, i6, c6060nO3);
                }
                YQ2.c(to2, c6060nO4, h3);
                interfaceC1367Nd1 = interfaceC1367Nd15;
                AbstractC0699Gs0.a(M03.R(), null, d.l(c9113zb1, 14), j, to, ((i4 << 9) & 7168) | 432, 0);
                AbstractC8216w03.a(to2, d.p(c9113zb1, f3));
                String g = p13.g(R.string.shell_home_image_attached, to2);
                C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                i3 = i4;
                c0767Hj0 = c0767Hj02;
                c6315oP0 = r;
                interfaceC1367Nd12 = interfaceC1367Nd14;
                AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
                to2 = to;
                z = true;
                to2.r(true);
                AbstractC8216w03.a(to2, d.f(c9113zb1, f3));
            } else {
                interfaceC1367Nd1 = interfaceC1367Nd15;
                c0767Hj0 = c0767Hj02;
                i3 = i4;
                interfaceC1367Nd12 = interfaceC1367Nd14;
                c6315oP0 = r;
                z = true;
            }
            to2.r(false);
            String str = (String) interfaceC1367Nd12.getValue();
            to2.b0(1845280363);
            Object Q4 = to.Q();
            C0767Hj0 c0767Hj03 = c0767Hj0;
            if (Q4 == c0767Hj03) {
                interfaceC1367Nd13 = interfaceC1367Nd12;
                Q4 = new E80(interfaceC1367Nd13, 8);
                to2.l0(Q4);
            } else {
                interfaceC1367Nd13 = interfaceC1367Nd12;
            }
            InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) Q4;
            to2.r(false);
            to2.b0(1845281543);
            int i7 = i3;
            boolean z3 = ((i7 & 896) == 256 ? z : false) | ((i7 & 112) == 32 ? z : false);
            Object Q5 = to.Q();
            if (z3 || Q5 == c0767Hj03) {
                C6246o8 c6246o8 = new C6246o8(17, interfaceC0959Jf0, interfaceC0543Ff0, interfaceC1367Nd13, interfaceC1367Nd1, false);
                to2.l0(c6246o8);
                Q5 = c6246o8;
            }
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q5;
            to2.r(false);
            boolean z4 = ((Uri) interfaceC1367Nd1.getValue()) != null ? z : false;
            C4885ih c4885ih = new C4885ih(c6315oP0, 13);
            C1589Ph c1589Ph2 = C1589Ph.a;
            c1589Ph2.a();
            long b3 = ZK.b(0.42f, C1589Ph.c().i);
            c1589Ph2.a();
            N03.a(str, interfaceC0543Ff02, interfaceC0439Ef0, j, z4, c4885ih, null, false, 0, false, b3, ZK.b(0.55f, C1589Ph.c().j), to, ((i7 << 9) & 7168) | 48, 0, 960);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0730Ha(j, interfaceC0543Ff0, interfaceC0959Jf0, i);
        }
    }

    public static final void c(String str, int i, C1854Rv0 c1854Rv0, String str2, TO to, int i2) {
        int i3;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        boolean z;
        boolean z2;
        int i4;
        C3841eW2 c3841eW2;
        C0995Jo0 c0995Jo0;
        C0995Jo0 c0995Jo02;
        C9113zb1 c9113zb1;
        int i5;
        boolean z3;
        to.d0(-2091468417);
        if ((i2 & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.g(c1854Rv0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= to.g(str2) ? 2048 : 1024;
        }
        int i6 = i3;
        if ((i6 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb12 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb12, 1.0f);
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b = AbstractC8553xM1.b(c7562tO2, C7363sb1.X, to, 0);
            int i7 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
            KO.f.getClass();
            C0995Jo0 c0995Jo03 = JO.b;
            boolean z4 = to.a instanceof InterfaceC1693Qh;
            if (!z4) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo03);
            } else {
                to.o0();
            }
            C6060nO c6060nO3 = JO.f;
            YQ2.c(to, c6060nO3, b);
            C6060nO c6060nO4 = JO.e;
            YQ2.c(to, c6060nO4, n);
            C6060nO c6060nO5 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO5);
            }
            C6060nO c6060nO6 = JO.d;
            YQ2.c(to, c6060nO6, h);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C3841eW2 c3841eW22 = AbstractC3385ci.c;
            C7547tL a2 = AbstractC7047rL.a(c3841eW22, C7363sb1.a0, to, 0);
            int i8 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
            if (!z4) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo03);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO3, a2);
            YQ2.c(to, c6060nO4, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                AbstractC4244g8.n(i8, to, i8, c6060nO5);
            }
            YQ2.c(to, c6060nO6, h2);
            int hour = LocalTime.now().getHour();
            String g = p13.g(hour < 5 ? R.string.shell_home_greet_late : hour < 12 ? R.string.shell_home_greet_morning : hour < 17 ? R.string.shell_home_greet_afternoon : hour < 21 ? R.string.shell_home_greet_evening : R.string.shell_home_greet_night, to);
            C6655pl2 E = C1779Rc1.E();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, E, to, 0, 0, 65530);
            to.b0(735056958);
            String g2 = AbstractC2396Xa2.p(str) ? p13.g(R.string.shell_home_name_fallback, to) : str;
            to.r(false);
            C6655pl2 A = C1779Rc1.A();
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, A, to, 0, 0, 65530);
            to.b0(735062659);
            if (!AbstractC2396Xa2.p(str2)) {
                AbstractC8216w03.a(to, d.f(c9113zb12, X51.b));
            }
            to.r(false);
            to.b0(735065675);
            if (!AbstractC2396Xa2.p(str2)) {
                C8803yM1 b2 = AbstractC8553xM1.b(c7562tO2, C7363sb1.Y, to, 48);
                int i9 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb12);
                if (!z4) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    c0995Jo02 = c0995Jo03;
                    to.m(c0995Jo02);
                } else {
                    c0995Jo02 = c0995Jo03;
                    to.o0();
                }
                YQ2.c(to, c6060nO3, b2);
                YQ2.c(to, c6060nO4, n3);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                    AbstractC4244g8.n(i9, to, i9, c6060nO5);
                }
                YQ2.c(to, c6060nO6, h3);
                to.b0(-1774761380);
                if (c1854Rv0 != null) {
                    c1589Ph.a();
                    c6060nO = c6060nO3;
                    c3841eW2 = c3841eW22;
                    c6060nO2 = c6060nO4;
                    i5 = i6;
                    c9113zb1 = c9113zb12;
                    z3 = false;
                    AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb12, 14), C1589Ph.c().q, to, ((i6 >> 6) & 14) | 432, 0);
                    AbstractC8216w03.a(to, d.p(c9113zb1, X51.b));
                } else {
                    c6060nO = c6060nO3;
                    c9113zb1 = c9113zb12;
                    c6060nO2 = c6060nO4;
                    i5 = i6;
                    z3 = false;
                    c3841eW2 = c3841eW22;
                }
                to.r(z3);
                C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
                c1589Ph.a();
                c9113zb12 = c9113zb1;
                z = z3;
                i4 = 48;
                c0995Jo0 = c0995Jo02;
                AbstractC2020Tk2.b(str2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, (i5 >> 9) & 14, 0, 65530);
                z2 = true;
                to.r(true);
            } else {
                c6060nO = c6060nO3;
                c6060nO2 = c6060nO4;
                z = false;
                z2 = true;
                i4 = 48;
                c3841eW2 = c3841eW22;
                c0995Jo0 = c0995Jo03;
            }
            to.r(z);
            to.r(z2);
            AbstractC8216w03.a(to, d.p(c9113zb12, X51.c));
            C7547tL a3 = AbstractC7047rL.a(c3841eW2, C7363sb1.c0, to, i4);
            int i10 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb12);
            if (!z4) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, a3);
            YQ2.c(to, c6060nO2, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                AbstractC4244g8.n(i10, to, i10, c6060nO5);
            }
            YQ2.c(to, c6060nO6, h4);
            to.b0(735094275);
            if (i > 0) {
                C1854Rv0 a4 = AX2.a();
                String valueOf = String.valueOf(i);
                String g3 = p13.g(R.string.shell_home_energy, to);
                c1589Ph.a();
                P03.a(a4, valueOf, null, g3, C1589Ph.c().m, null, to, 0, 36);
            }
            AbstractC8232w42.k(to, z, z2, z2);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C1249Ma(str, i, c1854Rv0, str2, i2, 3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:160:0x0227, code lost:
    
        if (r4 == r3) goto L180;
     */
    /* JADX WARN: Removed duplicated region for block: B:238:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0928  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x094a  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0ab0  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x090e  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x07eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(EnumC5732m41 enumC5732m41, EnumC5732m41 enumC5732m412, List list, EnumC1463Ob1 enumC1463Ob1, boolean z, float f, boolean z2, boolean z3, String str, EnumC0392Dt1 enumC0392Dt1, String str2, int i, EnumC0576Fn1 enumC0576Fn1, EnumC1719Qn1 enumC1719Qn1, C0795Hq0 c0795Hq0, boolean z4, String str3, C7450sx0 c7450sx0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff0, boolean z5, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        C0767Hj0 c0767Hj0;
        Object obj;
        String str4;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        int i8;
        char c;
        C6060nO c6060nO;
        C1854Rv0 c1854Rv0;
        C0995Jo0 c0995Jo0;
        boolean z6;
        boolean z7;
        int i9;
        int i10;
        String f2;
        C0995Jo0 c0995Jo02;
        Object Q;
        float f3;
        String str5 = "";
        C0767Hj0 c0767Hj02 = OO.a;
        to.d0(-1165637916);
        if ((i2 & 14) == 0) {
            i5 = (to.g(enumC5732m41) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 112) == 0) {
            i5 |= to.g(enumC5732m412) ? 32 : 16;
        }
        if ((i2 & 7168) == 0) {
            i5 |= to.g(enumC1463Ob1) ? 2048 : 1024;
        }
        if ((i2 & 57344) == 0) {
            i5 |= to.h(z) ? 16384 : 8192;
        }
        if ((i2 & 458752) == 0) {
            i5 |= to.d(f) ? 131072 : 65536;
        }
        if ((i2 & 3670016) == 0) {
            i5 |= to.h(z2) ? 1048576 : 524288;
        }
        if ((i2 & 29360128) == 0) {
            i5 |= to.h(z3) ? 8388608 : 4194304;
        }
        if ((i2 & 234881024) == 0) {
            i5 |= to.g(str) ? 67108864 : 33554432;
        }
        if ((i2 & 1879048192) == 0) {
            i5 |= to.g(enumC0392Dt1) ? 536870912 : 268435456;
        }
        int i11 = i5;
        if ((i3 & 14) == 0) {
            i6 = i3 | (to.g(str2) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 112) == 0) {
            i6 |= to.e(i) ? 32 : 16;
        }
        if ((i3 & 896) == 0) {
            i6 |= to.g(enumC0576Fn1) ? 256 : 128;
        }
        if ((i3 & 7168) == 0) {
            i6 |= to.g(enumC1719Qn1) ? 2048 : 1024;
        }
        if ((i3 & 57344) == 0) {
            i6 |= to.g(c0795Hq0) ? 16384 : 8192;
        }
        if ((i3 & 458752) == 0) {
            i6 |= to.h(z4) ? 131072 : 65536;
        }
        if ((i3 & 3670016) == 0) {
            i6 |= to.g(str3) ? 1048576 : 524288;
        }
        if ((i3 & 234881024) == 0) {
            i6 |= to.i(interfaceC0439Ef0) ? 67108864 : 33554432;
        }
        if ((i3 & 1879048192) == 0) {
            i6 |= to.i(interfaceC0543Ff0) ? 536870912 : 268435456;
        }
        if ((i4 & 14) == 0) {
            i7 = i4 | (to.h(z5) ? 4 : 2);
        } else {
            i7 = i4;
        }
        if ((i4 & 112) == 0) {
            i7 |= to.i(interfaceC0439Ef02) ? 32 : 16;
        }
        if ((i4 & 896) == 0) {
            i7 |= to.i(interfaceC0543Ff02) ? 256 : 128;
        }
        if ((i4 & 7168) == 0) {
            i7 |= to.i(interfaceC0959Jf0) ? 2048 : 1024;
        }
        int i12 = i7;
        to.X();
        if ((i2 & 1) != 0 && !to.D()) {
            to.V();
        }
        to.s();
        boolean z8 = (enumC5732m41 == EnumC5732m41.N || enumC5732m41 == EnumC5732m41.R) ? false : true;
        C0912It1 h = HR2.h(enumC0392Dt1);
        to.b0(307150203);
        boolean z9 = (i11 & 234881024) == 67108864;
        Object Q2 = to.Q();
        if (z9) {
            c0767Hj0 = c0767Hj02;
        } else {
            c0767Hj0 = c0767Hj02;
        }
        C3577dT0 a2 = YV2.a(Pattern.compile("(-?\\d+)\\s*°").matcher(str), 0, str);
        String concat = (a2 == null || (str4 = (String) ((C3076bT0) a2.a()).get(1)) == null) ? null : str4.concat("°");
        C3577dT0 a3 = YV2.a(Pattern.compile("rh:(\\d+)").matcher(str), 0, str);
        String str6 = a3 != null ? (String) ((C3076bT0) a3.a()).get(1) : null;
        Iterator it = a.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (AbstractC1564Pa2.x(str, (CharSequence) ((C7420sp2) obj).N, false)) {
                    break;
                }
            }
        }
        C7420sp2 c7420sp2 = (C7420sp2) obj;
        C1727Qp1 c1727Qp1 = c7420sp2 != null ? new C1727Qp1(c7420sp2.O, c7420sp2.P) : new C1727Qp1(null, M03.A0());
        IA2 ia2 = new IA2(concat, (String) c1727Qp1.N, str6, (C1854Rv0) c1727Qp1.O);
        to.l0(ia2);
        Q2 = ia2;
        IA2 ia22 = (IA2) Q2;
        Object k = AbstractC2628Zg2.k(307173095, to, false);
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(Float.valueOf(0.0f), c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(307174822, to, false);
        if (k2 == c0767Hj0) {
            k2 = IB0.f(0, c7562tO2, to);
        }
        InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k2;
        Object k3 = AbstractC2628Zg2.k(307176583, to, false);
        if (k3 == c0767Hj0) {
            k3 = AbstractC6217o03.g(Float.valueOf(0.0f), c7562tO2);
            to.l0(k3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k3;
        Object k4 = AbstractC2628Zg2.k(307178279, to, false);
        if (k4 == c0767Hj0) {
            k4 = AbstractC6217o03.g(Float.valueOf(0.0f), c7562tO2);
            to.l0(k4);
        }
        InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k4;
        to.r(false);
        int floatValue = (int) (((Number) interfaceC1367Nd15.getValue()).floatValue() - ((Number) interfaceC1367Nd13.getValue()).floatValue());
        if (floatValue < 0) {
            floatValue = 0;
        }
        if (((Number) interfaceC1367Nd16.getValue()).floatValue() > 0.0f) {
            interfaceC1367Nd1 = interfaceC1367Nd15;
            i8 = (int) ((((Number) interfaceC1367Nd13.getValue()).floatValue() + ((Number) interfaceC1367Nd14.getValue()).intValue()) - ((Number) interfaceC1367Nd16.getValue()).floatValue());
            if (i8 < 0) {
                i8 = 0;
            }
            interfaceC1367Nd12 = interfaceC1367Nd16;
        } else {
            interfaceC1367Nd1 = interfaceC1367Nd15;
            interfaceC1367Nd12 = interfaceC1367Nd16;
            i8 = 0;
        }
        to.b0(307190602);
        Object Q3 = to.Q();
        if (Q3 == c0767Hj0) {
            Q3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
            to.l0(Q3);
        }
        InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) Q3;
        to.r(false);
        Integer valueOf = Integer.valueOf(floatValue);
        Integer valueOf2 = Integer.valueOf(i8);
        to.b0(307193090);
        boolean e = to.e(floatValue) | to.e(i8);
        Object Q4 = to.Q();
        if (e || Q4 == c0767Hj0) {
            Q4 = new C8164vo0(floatValue, i8, interfaceC1367Nd17, null);
            to.l0(Q4);
        }
        to.r(false);
        AbstractC6793qJ2.f(valueOf, valueOf2, (InterfaceC0959Jf0) Q4, to);
        PW pw = (PW) to.l(AbstractC3560dP.f);
        J92 a4 = AbstractC1881Sc.a(pw.y0(floatValue), ((Boolean) interfaceC1367Nd17.getValue()).booleanValue() ? AbstractC4833iT2.q(300, 0, null, 6) : AbstractC4833iT2.n(), "orbTop", to, 448, 8);
        J92 a5 = AbstractC1881Sc.a(pw.y0(i8), ((Boolean) interfaceC1367Nd17.getValue()).booleanValue() ? AbstractC4833iT2.q(300, 0, null, 6) : AbstractC4833iT2.n(), "orbBottom", to, 448, 8);
        C9113zb1 c9113zb1 = C9113zb1.b;
        FillElement fillElement = d.c;
        to.b0(307208824);
        Object Q5 = to.Q();
        if (Q5 == c0767Hj0) {
            Q5 = new C5726m3(interfaceC1367Nd13, interfaceC1367Nd14, 4);
            to.l0(Q5);
        }
        to.r(false);
        InterfaceC0216Cb1 d = androidx.compose.ui.layout.a.d(fillElement, (InterfaceC0543Ff0) Q5);
        C2657Zo c2657Zo = C7363sb1.O;
        I61 e2 = AbstractC5426kr.e(c2657Zo, false);
        int i13 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, d);
        KO.f.getClass();
        C0995Jo0 c0995Jo03 = JO.b;
        InterfaceC1693Qh interfaceC1693Qh = to.a;
        if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo03);
        } else {
            to.o0();
        }
        C6060nO c6060nO2 = JO.f;
        YQ2.c(to, c6060nO2, e2);
        C6060nO c6060nO3 = JO.e;
        YQ2.c(to, c6060nO3, n);
        C6060nO c6060nO4 = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i13))) {
            AbstractC4244g8.n(i13, to, i13, c6060nO4);
        }
        C6060nO c6060nO5 = JO.d;
        YQ2.c(to, c6060nO5, h2);
        int i14 = (i11 >> 27) & 14;
        int i15 = i11 >> 6;
        int i16 = i15 & 112;
        AbstractC8824yR2.b(enumC0392Dt1, enumC1463Ob1, z8, to, i14 | i16);
        I61 e3 = AbstractC5426kr.e(C7363sb1.S, false);
        int i17 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h3 = CP0.h(to, fillElement);
        if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo03);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO2, e3);
        YQ2.c(to, c6060nO3, n2);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i17))) {
            AbstractC4244g8.n(i17, to, i17, c6060nO4);
        }
        YQ2.c(to, c6060nO5, h3);
        a(h.d, z8, to, 0);
        to.b0(-1458015072);
        boolean h4 = to.h(z8) | ((i6 & 234881024) == 67108864);
        Object Q6 = to.Q();
        if (h4 || Q6 == c0767Hj0) {
            c = 4;
            Q6 = new C2145Uq(4, interfaceC0439Ef0, z8);
            to.l0(Q6);
        } else {
            c = 4;
        }
        to.r(false);
        boolean z10 = z8;
        long j = h.a;
        C0767Hj0 c0767Hj03 = c0767Hj0;
        InterfaceC1367Nd1 interfaceC1367Nd18 = interfaceC1367Nd12;
        InterfaceC1367Nd1 interfaceC1367Nd19 = interfaceC1367Nd1;
        AbstractC8324wR2.d(enumC0392Dt1, enumC5732m412, enumC1463Ob1, f, fillElement, z4, str3, (InterfaceC0439Ef0) Q6, AbstractC1416Np2.o(1858139302, to, new C8414wo0(a4, a5, enumC0392Dt1, enumC5732m412, enumC1463Ob1, f, j, enumC0576Fn1, enumC1719Qn1, c0795Hq0, z3, z10, interfaceC0439Ef0)), to, i14 | 100687872 | (i11 & 112) | ((i11 >> 3) & 896) | (i15 & 7168) | (i6 & 458752) | (i6 & 3670016));
        to.r(true);
        Float valueOf3 = Float.valueOf(0.0f);
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        C1727Qp1 c1727Qp12 = new C1727Qp1(valueOf3, new ZK(ZK.b(0.78f, C1589Ph.c().f)));
        Float valueOf4 = Float.valueOf(0.18f);
        c1589Ph.a();
        C1727Qp1 c1727Qp13 = new C1727Qp1(valueOf4, new ZK(ZK.b(0.1f, C1589Ph.c().f)));
        C1727Qp1 c1727Qp14 = new C1727Qp1(Float.valueOf(0.45f), new ZK(ZK.g));
        Float valueOf5 = Float.valueOf(0.62f);
        c1589Ph.a();
        C1727Qp1 c1727Qp15 = new C1727Qp1(valueOf5, new ZK(ZK.b(0.3f, C1589Ph.c().f)));
        Float valueOf6 = Float.valueOf(1.0f);
        c1589Ph.a();
        AbstractC5426kr.a(a.a(fillElement, UG.h0(new C1727Qp1[]{c1727Qp12, c1727Qp13, c1727Qp14, c1727Qp15, new C1727Qp1(valueOf6, new ZK(ZK.b(0.88f, C1589Ph.c().f)))}, 0.0f, 14), null, 6), to, 0);
        InterfaceC0216Cb1 o = androidx.compose.foundation.layout.a.o(XT2.b(fillElement), X51.e, 0.0f, 2);
        C2449Xo c2449Xo = C7363sb1.b0;
        C3841eW2 c3841eW2 = AbstractC3385ci.c;
        C7547tL a6 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 48);
        int i18 = to.P;
        InterfaceC3431ct1 n3 = to.n();
        InterfaceC0216Cb1 h5 = CP0.h(to, o);
        if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
            AbstractC7216s03.c();
            throw null;
        }
        to.f0();
        if (to.O) {
            to.m(c0995Jo03);
        } else {
            to.o0();
        }
        YQ2.c(to, c6060nO2, a6);
        YQ2.c(to, c6060nO3, n3);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i18))) {
            c6060nO = c6060nO4;
            AbstractC4244g8.n(i18, to, i18, c6060nO);
        } else {
            c6060nO = c6060nO4;
        }
        YQ2.c(to, c6060nO5, h5);
        float f4 = X51.b;
        AbstractC8216w03.a(to, d.f(c9113zb1, f4));
        if (!z2) {
            if (z3 && z10) {
                c1854Rv0 = M03.a0();
            } else if (z) {
                c1854Rv0 = YR2.a;
                if (c1854Rv0 == null) {
                    C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Videocam", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i19 = AbstractC8936yt2.a;
                    c0995Jo0 = c0995Jo03;
                    L62 l62 = new L62(ZK.b);
                    C0622Fz c0622Fz = new C0622Fz(3, false);
                    c0622Fz.l(17.0f, 10.5f);
                    c0622Fz.q(7.0f);
                    c0622Fz.g(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                    c0622Fz.h(4.0f);
                    c0622Fz.g(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                    c0622Fz.r(10.0f);
                    c0622Fz.g(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                    c0622Fz.i(12.0f);
                    c0622Fz.g(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                    c0622Fz.r(-3.5f);
                    c0622Fz.k(2.29f, 2.29f);
                    c0622Fz.g(0.63f, 0.63f, 1.71f, 0.18f, 1.71f, -0.71f);
                    c0622Fz.q(8.91f);
                    c0622Fz.g(0.0f, -0.89f, -1.08f, -1.34f, -1.71f, -0.71f);
                    c0622Fz.j(17.0f, 10.5f);
                    c0622Fz.e();
                    C1750Qv0.a(c1750Qv0, c0622Fz.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c1854Rv0 = c1750Qv0.b();
                    YR2.a = c1854Rv0;
                    if (z2) {
                        to.b0(2048933016);
                        to.r(false);
                    } else {
                        if (z3 && z10) {
                            f2 = AT0.f(to, -1457924557, R.string.shell_home_mic_muted, to, false);
                            c(str2, i, c1854Rv0, f2, to, i6 & 126);
                            to.b0(-1457908008);
                            if (z5) {
                                c0995Jo02 = c0995Jo0;
                            } else {
                                InterfaceC0216Cb1 d2 = AbstractC4244g8.d(c9113zb1, f4, to, c9113zb1, 1.0f);
                                I61 e4 = AbstractC5426kr.e(c2657Zo, false);
                                int i20 = to.P;
                                InterfaceC3431ct1 n4 = to.n();
                                InterfaceC0216Cb1 h6 = CP0.h(to, d2);
                                if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                                    AbstractC7216s03.c();
                                    throw null;
                                }
                                to.f0();
                                if (to.O) {
                                    c0995Jo02 = c0995Jo0;
                                    to.m(c0995Jo02);
                                } else {
                                    c0995Jo02 = c0995Jo0;
                                    to.o0();
                                }
                                YQ2.c(to, c6060nO2, e4);
                                YQ2.c(to, c6060nO3, n4);
                                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i20))) {
                                    AbstractC4244g8.n(i20, to, i20, c6060nO);
                                }
                                YQ2.c(to, c6060nO5, h6);
                                MJ2.b(interfaceC0439Ef02, to, 14 & (i12 >> 3));
                                to.r(true);
                            }
                            to.r(false);
                            InterfaceC0216Cb1 f5 = d.f(c9113zb1, f4);
                            to.b0(-1457896112);
                            Q = to.Q();
                            if (Q == c0767Hj03) {
                                Q = new E80(interfaceC1367Nd19, 10);
                                to.l0(Q);
                            }
                            to.r(false);
                            AbstractC8216w03.a(to, androidx.compose.ui.layout.a.d(f5, (InterfaceC0543Ff0) Q));
                            if (1.0f > 0.0d) {
                                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                            }
                            AbstractC8216w03.a(to, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true));
                            InterfaceC0216Cb1 d3 = d.d(c9113zb1, 1.0f);
                            to.b0(-1457882739);
                            Object Q7 = to.Q();
                            if (Q7 == c0767Hj03) {
                                Q7 = new E80(interfaceC1367Nd18, 11);
                                to.l0(Q7);
                            }
                            to.r(false);
                            InterfaceC0216Cb1 d4 = androidx.compose.ui.layout.a.d(d3, (InterfaceC0543Ff0) Q7);
                            C7547tL a7 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 48);
                            int i21 = to.P;
                            InterfaceC3431ct1 n5 = to.n();
                            InterfaceC0216Cb1 h7 = CP0.h(to, d4);
                            if (!(interfaceC1693Qh instanceof InterfaceC1693Qh)) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to.f0();
                            if (to.O) {
                                to.m(c0995Jo02);
                            } else {
                                to.o0();
                            }
                            YQ2.c(to, c6060nO2, a7);
                            YQ2.c(to, c6060nO3, n5);
                            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i21))) {
                                AbstractC4244g8.n(i21, to, i21, c6060nO);
                            }
                            YQ2.c(to, c6060nO5, h7);
                            WeakHashMap weakHashMap = C6273oE2.v;
                            boolean booleanValue = ((Boolean) C0555Fi0.h(to).c.d.getValue()).booleanValue();
                            float f6 = X51.c;
                            AbstractC8216w03.a(to, d.f(c9113zb1, f6));
                            g(enumC0392Dt1, interfaceC0543Ff0, to, i14 | ((i6 >> 24) & 112));
                            AbstractC8216w03.a(to, d.f(c9113zb1, f6));
                            to.b0(560378016);
                            if (!booleanValue) {
                                f(ia22, enumC1463Ob1, to, i16);
                                AbstractC8216w03.a(to, d.f(c9113zb1, f6));
                            }
                            to.r(false);
                            EnumC7733u5 i22 = AbstractC8324wR2.i(to);
                            AbstractC8324wR2.a(i22, null, to, 0);
                            to.b0(560393475);
                            if (i22 != null) {
                                AbstractC8216w03.a(to, d.f(c9113zb1, f4));
                            }
                            to.r(false);
                            b(j, interfaceC0543Ff02, interfaceC0959Jf0, to, (i12 >> 3) & 1008);
                            if (booleanValue) {
                                f3 = f4;
                            } else {
                                f3 = JZ2.i() ? 8 : 34;
                            }
                            AbstractC8216w03.a(to, d.f(c9113zb1, f3));
                            to.r(true);
                            to.r(true);
                            to.r(true);
                            C5276kF1 v = to.v();
                            if (v != null) {
                                v.d = new C8664xo0(enumC5732m41, enumC5732m412, list, enumC1463Ob1, z, f, z2, z3, str, enumC0392Dt1, str2, i, enumC0576Fn1, enumC1719Qn1, c0795Hq0, z4, str3, c7450sx0, interfaceC0439Ef0, interfaceC0543Ff0, z5, interfaceC0439Ef02, interfaceC0543Ff02, interfaceC0959Jf0, i2, i3, i4);
                                return;
                            }
                            return;
                        }
                        to.b0(-1457915802);
                        to.b0(1049797669);
                        int ordinal = enumC5732m41.ordinal();
                        if (ordinal != 0) {
                            if (ordinal == 1) {
                                z7 = false;
                                i9 = -231279180;
                                i10 = R.string.shell_home_state_connecting;
                            } else if (ordinal == 2) {
                                z7 = false;
                                i9 = -231276237;
                                i10 = R.string.shell_home_state_listening;
                            } else if (ordinal == 3) {
                                z7 = false;
                                i9 = -231273358;
                                i10 = R.string.shell_home_state_speaking;
                            } else {
                                if (ordinal != 4) {
                                    throw AbstractC5894mj.e(-232510784, to, false);
                                }
                                i9 = -231270609;
                                i10 = R.string.shell_home_state_error;
                                z7 = false;
                            }
                            str5 = AT0.f(to, i9, i10, to, z7);
                        } else {
                            to.b0(1420235806);
                            to.r(false);
                        }
                        if (z && (!AbstractC2396Xa2.p(str5))) {
                            to.b0(-231267012);
                            str5 = p13.h(R.string.shell_home_state_with_sharing, new Object[]{str5}, to);
                            z6 = false;
                            to.r(false);
                        } else {
                            z6 = false;
                            if (z) {
                                str5 = AT0.f(to, -231264463, R.string.shell_home_state_sharing, to, false);
                            } else {
                                to.b0(-231262396);
                                to.r(false);
                            }
                        }
                        to.r(z6);
                        to.r(z6);
                    }
                    f2 = str5;
                    c(str2, i, c1854Rv0, f2, to, i6 & 126);
                    to.b0(-1457908008);
                    if (z5) {
                    }
                    to.r(false);
                    InterfaceC0216Cb1 f52 = d.f(c9113zb1, f4);
                    to.b0(-1457896112);
                    Q = to.Q();
                    if (Q == c0767Hj03) {
                    }
                    to.r(false);
                    AbstractC8216w03.a(to, androidx.compose.ui.layout.a.d(f52, (InterfaceC0543Ff0) Q));
                    if (1.0f > 0.0d) {
                    }
                }
            }
            c0995Jo0 = c0995Jo03;
            if (z2) {
            }
            f2 = str5;
            c(str2, i, c1854Rv0, f2, to, i6 & 126);
            to.b0(-1457908008);
            if (z5) {
            }
            to.r(false);
            InterfaceC0216Cb1 f522 = d.f(c9113zb1, f4);
            to.b0(-1457896112);
            Q = to.Q();
            if (Q == c0767Hj03) {
            }
            to.r(false);
            AbstractC8216w03.a(to, androidx.compose.ui.layout.a.d(f522, (InterfaceC0543Ff0) Q));
            if (1.0f > 0.0d) {
            }
        }
        c0995Jo0 = c0995Jo03;
        c1854Rv0 = null;
        if (z2) {
        }
        f2 = str5;
        c(str2, i, c1854Rv0, f2, to, i6 & 126);
        to.b0(-1457908008);
        if (z5) {
        }
        to.r(false);
        InterfaceC0216Cb1 f5222 = d.f(c9113zb1, f4);
        to.b0(-1457896112);
        Q = to.Q();
        if (Q == c0767Hj03) {
        }
        to.r(false);
        AbstractC8216w03.a(to, androidx.compose.ui.layout.a.d(f5222, (InterfaceC0543Ff0) Q));
        if (1.0f > 0.0d) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e(InterfaceC0216Cb1 interfaceC0216Cb1, C1854Rv0 c1854Rv0, String str, String str2, String str3, C1854Rv0 c1854Rv02, String str4, InterfaceC1063Kf0 interfaceC1063Kf0, TO to, int i, int i2) {
        int i3;
        C1854Rv0 c1854Rv03;
        int i4;
        String str5;
        int i5;
        InterfaceC1063Kf0 interfaceC1063Kf02;
        C1854Rv0 c1854Rv04;
        InterfaceC1063Kf0 interfaceC1063Kf03;
        C5276kF1 v;
        to.d0(-1055499620);
        if ((i & 14) == 0) {
            i3 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(c1854Rv0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.g(str) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= to.g(str2) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= to.g(str3) ? 16384 : 8192;
        }
        int i6 = i2 & 32;
        if (i6 != 0) {
            i3 |= 196608;
        } else if ((458752 & i) == 0) {
            c1854Rv03 = c1854Rv02;
            i3 |= to.g(c1854Rv03) ? 131072 : 65536;
            i4 = i2 & 64;
            if (i4 == 0) {
                i3 |= 1572864;
            } else if ((3670016 & i) == 0) {
                str5 = str4;
                i3 |= to.g(str5) ? 1048576 : 524288;
                i5 = i2 & 128;
                if (i5 != 0) {
                    i3 |= 12582912;
                } else if ((29360128 & i) == 0) {
                    interfaceC1063Kf02 = interfaceC1063Kf0;
                    i3 |= to.i(interfaceC1063Kf02) ? 8388608 : 4194304;
                    if ((i3 & 23967451) == 4793490 || !to.F()) {
                        C1854Rv0 c1854Rv05 = i6 == 0 ? null : c1854Rv03;
                        String str6 = i4 == 0 ? null : str5;
                        InterfaceC1063Kf0 interfaceC1063Kf04 = i5 == 0 ? null : interfaceC1063Kf02;
                        InterfaceC0216Cb1 k = interfaceC0216Cb1.k(d.b);
                        C1589Ph c1589Ph = C1589Ph.a;
                        c1589Ph.a();
                        long b = ZK.b(0.42f, C1589Ph.c().h);
                        c1589Ph.a();
                        float f = X51.c;
                        HR2.b(k, null, null, b, new ZK(ZK.b(0.55f, C1589Ph.c().j)), 0, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(-1792089524, to, new C7217s1(interfaceC1063Kf04, str2, str3, str6, c1854Rv0, str, c1854Rv05, 7)), to, 12779520, 6);
                        c1854Rv04 = c1854Rv05;
                        str5 = str6;
                        interfaceC1063Kf03 = interfaceC1063Kf04;
                    } else {
                        to.V();
                        c1854Rv04 = c1854Rv03;
                        interfaceC1063Kf03 = interfaceC1063Kf02;
                    }
                    v = to.v();
                    if (v == null) {
                        v.d = new C5497l80(interfaceC0216Cb1, c1854Rv0, str, str2, str3, c1854Rv04, str5, interfaceC1063Kf03, i, i2);
                        return;
                    }
                    return;
                }
                interfaceC1063Kf02 = interfaceC1063Kf0;
                if ((i3 & 23967451) == 4793490) {
                }
                if (i6 == 0) {
                }
                if (i4 == 0) {
                }
                if (i5 == 0) {
                }
                InterfaceC0216Cb1 k2 = interfaceC0216Cb1.k(d.b);
                C1589Ph c1589Ph2 = C1589Ph.a;
                c1589Ph2.a();
                long b2 = ZK.b(0.42f, C1589Ph.c().h);
                c1589Ph2.a();
                float f2 = X51.c;
                HR2.b(k2, null, null, b2, new ZK(ZK.b(0.55f, C1589Ph.c().j)), 0, new C9169zp1(f2, f2, f2, f2), AbstractC1416Np2.o(-1792089524, to, new C7217s1(interfaceC1063Kf04, str2, str3, str6, c1854Rv0, str, c1854Rv05, 7)), to, 12779520, 6);
                c1854Rv04 = c1854Rv05;
                str5 = str6;
                interfaceC1063Kf03 = interfaceC1063Kf04;
                v = to.v();
                if (v == null) {
                }
            }
            str5 = str4;
            i5 = i2 & 128;
            if (i5 != 0) {
            }
            interfaceC1063Kf02 = interfaceC1063Kf0;
            if ((i3 & 23967451) == 4793490) {
            }
            if (i6 == 0) {
            }
            if (i4 == 0) {
            }
            if (i5 == 0) {
            }
            InterfaceC0216Cb1 k22 = interfaceC0216Cb1.k(d.b);
            C1589Ph c1589Ph22 = C1589Ph.a;
            c1589Ph22.a();
            long b22 = ZK.b(0.42f, C1589Ph.c().h);
            c1589Ph22.a();
            float f22 = X51.c;
            HR2.b(k22, null, null, b22, new ZK(ZK.b(0.55f, C1589Ph.c().j)), 0, new C9169zp1(f22, f22, f22, f22), AbstractC1416Np2.o(-1792089524, to, new C7217s1(interfaceC1063Kf04, str2, str3, str6, c1854Rv0, str, c1854Rv05, 7)), to, 12779520, 6);
            c1854Rv04 = c1854Rv05;
            str5 = str6;
            interfaceC1063Kf03 = interfaceC1063Kf04;
            v = to.v();
            if (v == null) {
            }
        }
        c1854Rv03 = c1854Rv02;
        i4 = i2 & 64;
        if (i4 == 0) {
        }
        str5 = str4;
        i5 = i2 & 128;
        if (i5 != 0) {
        }
        interfaceC1063Kf02 = interfaceC1063Kf0;
        if ((i3 & 23967451) == 4793490) {
        }
        if (i6 == 0) {
        }
        if (i4 == 0) {
        }
        if (i5 == 0) {
        }
        InterfaceC0216Cb1 k222 = interfaceC0216Cb1.k(d.b);
        C1589Ph c1589Ph222 = C1589Ph.a;
        c1589Ph222.a();
        long b222 = ZK.b(0.42f, C1589Ph.c().h);
        c1589Ph222.a();
        float f222 = X51.c;
        HR2.b(k222, null, null, b222, new ZK(ZK.b(0.55f, C1589Ph.c().j)), 0, new C9169zp1(f222, f222, f222, f222), AbstractC1416Np2.o(-1792089524, to, new C7217s1(interfaceC1063Kf04, str2, str3, str6, c1854Rv0, str, c1854Rv05, 7)), to, 12779520, 6);
        c1854Rv04 = c1854Rv05;
        str5 = str6;
        interfaceC1063Kf03 = interfaceC1063Kf04;
        v = to.v();
        if (v == null) {
        }
    }

    public static final void f(IA2 ia2, EnumC1463Ob1 enumC1463Ob1, TO to, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        to.d0(-131650382);
        if ((i & 14) == 0) {
            i2 = (to.g(ia2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(enumC1463Ob1) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            LocalDate now = LocalDate.now();
            DayOfWeek dayOfWeek = now.getDayOfWeek();
            TextStyle textStyle = TextStyle.SHORT;
            Locale locale = Locale.ENGLISH;
            String displayName = dayOfWeek.getDisplayName(textStyle, locale);
            String displayName2 = now.getMonth().getDisplayName(textStyle, locale);
            InterfaceC0216Cb1 h = androidx.compose.foundation.layout.a.h(d.d(C9113zb1.b, 1.0f));
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(X51.c), C7363sb1.X, to, 0);
            int i6 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, h);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, b);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO);
            }
            YQ2.c(to, JO.d, h2);
            AM1 am1 = AM1.a;
            InterfaceC0216Cb1 a2 = am1.a(true);
            C1854Rv0 c1854Rv0 = ia2.d;
            String g = p13.g(R.string.shell_home_card_weather, to);
            String str = ia2.a;
            if (str == null) {
                str = "—";
            }
            to.b0(-995986106);
            String str2 = ia2.b;
            if (str2 == null) {
                str2 = p13.g(R.string.shell_home_card_no_data, to);
            }
            to.r(false);
            String str3 = ia2.c;
            e(a2, c1854Rv0, g, str, str2, str3 != null ? M03.Q() : null, str3 != null ? str3.concat("%") : null, null, to, 0, 128);
            InterfaceC0216Cb1 a3 = am1.a(true);
            C1854Rv0 c1854Rv02 = VX2.a;
            if (c1854Rv02 == null) {
                C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.CalendarToday", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i7 = AbstractC8936yt2.a;
                L62 l62 = new L62(ZK.b);
                C0622Fz c0622Fz = new C0622Fz(3, false);
                c0622Fz.l(20.0f, 3.0f);
                c0622Fz.i(-1.0f);
                c0622Fz.j(19.0f, 2.0f);
                c0622Fz.g(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                c0622Fz.n(-1.0f, 0.45f, -1.0f, 1.0f);
                c0622Fz.r(1.0f);
                c0622Fz.j(7.0f, 3.0f);
                c0622Fz.j(7.0f, 2.0f);
                c0622Fz.g(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                c0622Fz.n(-1.0f, 0.45f, -1.0f, 1.0f);
                c0622Fz.r(1.0f);
                c0622Fz.j(4.0f, 3.0f);
                c0622Fz.g(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                c0622Fz.r(16.0f);
                c0622Fz.g(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                c0622Fz.i(16.0f);
                c0622Fz.g(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                c0622Fz.j(22.0f, 5.0f);
                c0622Fz.g(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                IB0.j(c0622Fz, 19.0f, 21.0f, 5.0f, 21.0f);
                c0622Fz.g(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                c0622Fz.j(4.0f, 8.0f);
                c0622Fz.i(16.0f);
                c0622Fz.r(12.0f);
                c0622Fz.g(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                c0622Fz.e();
                C1750Qv0.a(c1750Qv0, c0622Fz.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c1854Rv02 = c1750Qv0.b();
                VX2.a = c1854Rv02;
            }
            e(a3, c1854Rv02, p13.g(R.string.shell_home_card_today, to), String.valueOf(now.getDayOfMonth()), AbstractC3830eU.j(displayName, ", ", displayName2), null, null, null, to, 0, 224);
            InterfaceC0216Cb1 a4 = am1.a(true);
            C1854Rv0 d = RP2.d();
            String g2 = p13.g(R.string.shell_home_card_mood, to);
            int ordinal = enumC1463Ob1.ordinal();
            if (ordinal == 0) {
                i3 = 2;
                i4 = R.string.shell_home_mood_loving;
            } else if (ordinal != 1) {
                i3 = 2;
                if (ordinal == 2) {
                    i4 = R.string.shell_home_mood_angry;
                } else {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                    i4 = R.string.shell_home_mood_sulky;
                }
            } else {
                i3 = 2;
                i4 = R.string.shell_home_mood_happy;
            }
            String g3 = p13.g(i4, to);
            int ordinal2 = enumC1463Ob1.ordinal();
            if (ordinal2 == 0) {
                i5 = R.string.shell_home_mood_cap_loving;
            } else if (ordinal2 == 1) {
                i5 = R.string.shell_home_mood_cap_happy;
            } else if (ordinal2 == i3) {
                i5 = R.string.shell_home_mood_cap_angry;
            } else {
                if (ordinal2 != 3) {
                    throw new RuntimeException();
                }
                i5 = R.string.shell_home_mood_cap_sulky;
            }
            e(a4, d, g2, g3, p13.g(i5, to), null, null, AbstractC1416Np2.o(-548332905, to, new I4(enumC1463Ob1, 11)), to, 12582912, 96);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(ia2, enumC1463Ob1, i, 22);
        }
    }

    public static final void g(EnumC0392Dt1 enumC0392Dt1, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        List m;
        to.d0(-1322114246);
        if ((i & 14) == 0) {
            i2 = (to.g(enumC0392Dt1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            int ordinal = enumC0392Dt1.ordinal();
            if (ordinal == 1) {
                m = TK.m(new C4772iE1(R.string.shell_home_qa_focus, AbstractC7835uU1.c(), "Focus mode shuru karo, mujhe kaam karna hai"), new C4772iE1(R.string.shell_home_qa_tasks, M03.x0(), "Aaj ke mere tasks bata"), new C4772iE1(R.string.shell_home_qa_news, AbstractC7542tJ2.e(), "Aaj ki important news sunao"), new C4772iE1(R.string.shell_home_qa_study, M03.u0(), "Padhai me meri help karo"), new C4772iE1(R.string.shell_home_qa_reminder, M03.k0(), "Ek reminder set karni hai"));
            } else if (ordinal != 2) {
                m = ordinal != 3 ? TK.m(new C4772iE1(R.string.shell_home_qa_music, M03.b0(), "Koi pyaara gaana bajao"), new C4772iE1(R.string.shell_home_qa_study, M03.u0(), "Padhai me meri help karo"), new C4772iE1(R.string.shell_home_qa_journal, MN2.b(), "Mujhe vent karna hai, sun na"), new C4772iE1(R.string.shell_home_qa_automation, AbstractC9086zU2.e(), "Mere liye ek routine set karo"), new C4772iE1(R.string.shell_home_qa_smarthome, AbstractC3082bU2.c(), "Ghar ke devices ka status batao"), new C4772iE1(R.string.shell_home_qa_reminder, M03.k0(), "Ek reminder set karni hai"), new C4772iE1(R.string.shell_home_qa_gossip, IY2.e(), "Kuch masaledaar gossip sunao")) : TK.m(new C4772iE1(R.string.shell_home_qa_tasks, M03.x0(), "Aaj ke mere tasks bata do"), new C4772iE1(R.string.shell_home_qa_focus, AbstractC7835uU1.c(), "Focus mode shuru karo, kaam karna hai"), new C4772iE1(R.string.shell_home_qa_reminder, M03.k0(), "Ek reminder set karna hai"), new C4772iE1(R.string.shell_home_qa_news, AbstractC7542tJ2.e(), "Aaj ki important news batao"), new C4772iE1(R.string.shell_home_qa_study, M03.u0(), "Ek cheez samajhni hai, madad karo"), new C4772iE1(R.string.shell_home_qa_automation, AbstractC9086zU2.e(), "Mere liye ek routine set karo"));
            } else {
                C1854Rv0 c1854Rv0 = HT2.a;
                if (c1854Rv0 == null) {
                    C1750Qv0 c1750Qv0 = new C1750Qv0("Rounded.Whatshot", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    int i3 = AbstractC8936yt2.a;
                    L62 l62 = new L62(ZK.b);
                    C0622Fz a2 = AbstractC6454oy.a(17.09f, 4.56f);
                    a2.g(-0.7f, -1.03f, -1.5f, -1.99f, -2.4f, -2.85f);
                    a2.g(-0.35f, -0.34f, -0.94f, -0.02f, -0.84f, 0.46f);
                    a2.g(0.19f, 0.94f, 0.39f, 2.18f, 0.39f, 3.29f);
                    a2.g(0.0f, 2.06f, -1.35f, 3.73f, -3.41f, 3.73f);
                    a2.g(-1.54f, 0.0f, -2.8f, -0.93f, -3.35f, -2.26f);
                    a2.g(-0.1f, -0.2f, -0.14f, -0.32f, -0.2f, -0.54f);
                    a2.g(-0.11f, -0.42f, -0.66f, -0.55f, -0.9f, -0.18f);
                    a2.g(-0.18f, 0.27f, -0.35f, 0.54f, -0.51f, 0.83f);
                    a2.f(4.68f, 9.08f, 4.0f, 11.46f, 4.0f, 14.0f);
                    a2.g(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
                    a2.n(8.0f, -3.58f, 8.0f, -8.0f);
                    a2.g(0.0f, -3.49f, -1.08f, -6.73f, -2.91f, -9.44f);
                    a2.e();
                    a2.l(11.71f, 19.0f);
                    a2.g(-1.78f, 0.0f, -3.22f, -1.4f, -3.22f, -3.14f);
                    a2.g(0.0f, -1.62f, 1.05f, -2.76f, 2.81f, -3.12f);
                    a2.g(1.47f, -0.3f, 2.98f, -0.93f, 4.03f, -1.92f);
                    a2.g(0.28f, -0.26f, 0.74f, -0.14f, 0.82f, 0.23f);
                    a2.g(0.23f, 1.02f, 0.35f, 2.08f, 0.35f, 3.15f);
                    a2.g(0.01f, 2.65f, -2.14f, 4.8f, -4.79f, 4.8f);
                    a2.e();
                    C1750Qv0.a(c1750Qv0, a2.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                    c1854Rv0 = c1750Qv0.b();
                    HT2.a = c1854Rv0;
                }
                m = TK.m(new C4772iE1(R.string.shell_home_qa_roast, c1854Rv0, "Mujhe ek savage roast sunao"), new C4772iE1(R.string.shell_home_qa_music, M03.b0(), "Koi mast gaana bajao"), new C4772iE1(R.string.shell_home_qa_vent, MN2.b(), "Mujhe vent karna hai, sun"), new C4772iE1(R.string.shell_home_qa_study, M03.u0(), "Padhai me meri help karo"), new C4772iE1(R.string.shell_home_qa_gossip, IY2.e(), "Kuch interesting gossip sunao"), new C4772iE1(R.string.shell_home_qa_reminder, M03.k0(), "Ek reminder set karni hai"));
            }
            float f = X51.b;
            float f2 = 2;
            TY2.b(d.d(C9113zb1.b, 1.0f), null, null, false, AbstractC3385ci.g(f), null, null, false, new C5734m5(m, ((((Configuration) to.l(AndroidCompositionLocals_androidKt.a)).screenWidthDp - (X51.e * f2)) - (f2 * f)) / 3.0f, interfaceC0543Ff0, 2), to, 6, 238);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C9164zo0(enumC0392Dt1, interfaceC0543Ff0, i, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0112, code lost:
    
        if (defpackage.TX2.b(r34.Q(), java.lang.Integer.valueOf(r10)) == false) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(boolean z, long j, C7450sx0 c7450sx0, TO to, int i) {
        int i2;
        C6060nO c6060nO;
        C6060nO c6060nO2;
        C6060nO c6060nO3;
        boolean z2;
        to.d0(1257198251);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c7450sx0) ? 256 : 128;
        }
        int i3 = i2;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C3696dx0 e = BX2.e(0, to, "talkFab");
            float f = z ? 1.05f : 1.0f;
            XT xt = AbstractC5473l20.a;
            C2945ax0 a2 = BX2.a(e, 1.0f, f, AbstractC4833iT2.m(AbstractC4833iT2.q(1400, 0, xt, 2), 2, 4), "pulse", to, 28728, 0);
            C2945ax0 a3 = BX2.a(e, 0.1f, z ? 0.26f : 0.1f, AbstractC4833iT2.m(AbstractC4833iT2.q(1400, 0, xt, 2), 2, 4), "halo", to, 28728, 0);
            C2657Zo c2657Zo = C7363sb1.S;
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 l = d.l(c9113zb1, 84);
            I61 e2 = AbstractC5426kr.e(c2657Zo, false);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, l);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            boolean z3 = to.a instanceof InterfaceC1693Qh;
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            C6060nO c6060nO4 = JO.f;
            YQ2.c(to, c6060nO4, e2);
            C6060nO c6060nO5 = JO.e;
            YQ2.c(to, c6060nO5, n);
            C6060nO c6060nO6 = JO.g;
            if (to.O) {
                c6060nO = c6060nO5;
            } else {
                c6060nO = c6060nO5;
            }
            AbstractC4244g8.n(i4, to, i4, c6060nO6);
            C6060nO c6060nO7 = JO.d;
            YQ2.c(to, c6060nO7, h);
            FillElement fillElement = d.c;
            to.b0(-810732689);
            boolean g = ((i3 & 112) == 32) | to.g(a3) | ((i3 & 14) == 4);
            Object Q = to.Q();
            Object obj = OO.a;
            if (g || Q == obj) {
                Q = new C4866ic(j, z, a3);
                to.l0(Q);
            }
            to.r(false);
            FY2.a(fillElement, (InterfaceC0543Ff0) Q, to, 6);
            boolean i5 = JZ2.i();
            InterfaceC0216Cb1 k = AbstractC5353kY2.b(d.l(c9113zb1, i5 ? 66 : 64), ((Number) a2.Q.getValue()).floatValue()).k(i5 ? JZ2.g(c9113zb1, EnumC6528pG.R, 66) : a.b(LZ2.f(c9113zb1, AbstractC6304oM1.a), j, PO2.a));
            to.b0(-810711224);
            boolean z4 = (i3 & 896) == 256;
            Object Q2 = to.Q();
            if (z4 || Q2 == obj) {
                Q2 = new D4(c7450sx0, 6);
                to.l0(Q2);
            }
            to.r(false);
            InterfaceC0216Cb1 e3 = a.e(k, false, null, null, (InterfaceC0439Ef0) Q2, 7);
            I61 e4 = AbstractC5426kr.e(c2657Zo, false);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, e3);
            if (!z3) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO4, e4);
            C6060nO c6060nO8 = c6060nO;
            YQ2.c(to, c6060nO8, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                c6060nO2 = c6060nO6;
                AbstractC4244g8.n(i6, to, i6, c6060nO2);
                c6060nO3 = c6060nO7;
            } else {
                c6060nO3 = c6060nO7;
                c6060nO2 = c6060nO6;
            }
            YQ2.c(to, c6060nO3, h2);
            if (i5) {
                to.b0(485507872);
                float f2 = 40;
                InterfaceC0216Cb1 l2 = d.l(c9113zb1, f2);
                EnumC6528pG enumC6528pG = EnumC6528pG.V;
                InterfaceC0216Cb1 g2 = JZ2.g(l2, enumC6528pG, f2);
                I61 e5 = AbstractC5426kr.e(c2657Zo, false);
                int i7 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h3 = CP0.h(to, g2);
                if (!z3) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(interfaceC0439Ef0);
                } else {
                    to.o0();
                }
                YQ2.c(to, c6060nO4, e5);
                YQ2.c(to, c6060nO8, n3);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                    AbstractC4244g8.n(i7, to, i7, c6060nO2);
                }
                YQ2.c(to, c6060nO3, h3);
                z2 = true;
                AbstractC0699Gs0.a(z ? M03.s0() : M03.Z(), p13.g(z ? R.string.shell_home_talk_stop : R.string.shell_home_talk_start, to), d.l(c9113zb1, 24), enumC6528pG.a().d, to, 384, 0);
                to.r(true);
                to.r(false);
            } else {
                z2 = true;
                to.b0(486178681);
                AbstractC0699Gs0.a(z ? M03.s0() : M03.Z(), p13.g(z ? R.string.shell_home_talk_stop : R.string.shell_home_talk_start, to), d.l(c9113zb1, 26), ZK.d, to, 3456, 0);
                to.r(false);
            }
            to.r(z2);
            to.r(z2);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0059Ao0(z, j, c7450sx0, i);
        }
    }
}
