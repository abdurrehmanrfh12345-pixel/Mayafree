package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.location.Location;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class HP2 {
    public static final int[] a = {-13749194, -43691, -11470213, -918900, -9658113, -34362, -7607811, -1644826, -9735552, -37266, -9830508, -91, -6503681, -27937, -5963777, -1};

    public static final void a(Set set, InterfaceC0439Ef0 interfaceC0439Ef0, L80 l80, TO to, int i) {
        to.d0(-628246941);
        Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
        to.b0(108578995);
        Object Q = to.Q();
        C0767Hj0 c0767Hj0 = OO.a;
        C7562tO2 c7562tO2 = C7562tO2.d0;
        if (Q == c0767Hj0) {
            Q = AbstractC6217o03.g(null, c7562tO2);
            to.l0(Q);
        }
        InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
        Object k = AbstractC2628Zg2.k(108581127, to, false);
        if (k == c0767Hj0) {
            k = AbstractC6217o03.g(set, c7562tO2);
            to.l0(k);
        }
        InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k;
        Object k2 = AbstractC2628Zg2.k(108582850, to, false);
        if (k2 == c0767Hj0) {
            k2 = AbstractC6217o03.g("", c7562tO2);
            to.l0(k2);
        }
        to.r(false);
        AbstractC6793qJ2.e(to, new C8746y80(null, interfaceC1367Nd1, context), C0589Fq2.a);
        AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(1975956763, to, new A80(l80, interfaceC1367Nd12, 0)), null, AbstractC1416Np2.o(358516313, to, new C5476l3(interfaceC0439Ef0, 9)), null, AbstractC3051bN.c, AbstractC1416Np2.o(79839286, to, new F80((InterfaceC1367Nd1) k2, interfaceC1367Nd1, interfaceC1367Nd12, 0)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, ((i >> 3) & 14) | 1772592, 0, 16276);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) set, interfaceC0439Ef0, (Object) l80, i, 20);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(C8584xU0 c8584xU0, KU0 ku0, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        boolean z;
        boolean z2;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        to.d0(-274128715);
        if ((i & 14) == 0) {
            i2 = (to.i(c8584xU0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(ku0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Context applicationContext = context.getApplicationContext();
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            ((C3810eP) Q).getClass();
            to.b0(-124765583);
            Object Q2 = to.Q();
            if (Q2 == c0767Hj0) {
                Q2 = C7996v80.b.F(applicationContext);
                to.l0(Q2);
            }
            C7996v80 c7996v80 = (C7996v80) Q2;
            to.r(false);
            InterfaceC1367Nd1 b = AbstractC6217o03.b(C8246w80.d, to);
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(Y80.f, to);
            to.b0(-124759689);
            Object Q3 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q3 == c0767Hj0) {
                Q3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(Q3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q3;
            Object k = AbstractC2628Zg2.k(-124757651, to, false);
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-124756020, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC5717m03.i(0);
                to.l0(k2);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k2;
            Object k3 = AbstractC2628Zg2.k(-124752901, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-124750707, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(-124748948, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC5717m03.i(0);
                to.l0(k5);
            }
            C2663Zp1 c2663Zp12 = (C2663Zp1) k5;
            to.r(false);
            AbstractC6793qJ2.f((U80) d.getValue(), Integer.valueOf(c2663Zp1.h()), new K80(null, interfaceC1367Nd13, interfaceC1367Nd14, c2663Zp12, applicationContext), to);
            c7996v80.getClass();
            List m = TK.m(EnumC7246s80.SETTINGS, EnumC7246s80.CHATS, EnumC7246s80.MEMORIES);
            boolean isEmpty = m.isEmpty();
            SharedPreferences sharedPreferences = c7996v80.a;
            if (!isEmpty) {
                Iterator it = m.iterator();
                while (it.hasNext()) {
                    z = false;
                    if (sharedPreferences.getBoolean("lock_" + ((EnumC7246s80) it.next()).N, false)) {
                        break;
                    }
                }
            }
            z = false;
            if (!sharedPreferences.getBoolean("app_lock_on", false)) {
                z2 = false;
                if (!((Boolean) to.l(AbstractC3242c80.a)).booleanValue()) {
                    C5276kF1 v = to.v();
                    if (v != null) {
                        v.d = new G80(c8584xU0, ku0, interfaceC0543Ff0, i, 1);
                        return;
                    }
                    return;
                }
                to.b0(-124720058);
                if (z2 && !C8246w80.a.b("settings") && ((Number) b.getValue()).intValue() >= 0) {
                    AbstractC6996r80.a(p13.g(R.string.settings_safety_flset_what_settings, to), "settings", C3309cP.m0, c8584xU0, null, p13.g(R.string.settings_safety_flset_confirm_heading, to), null, null, to, ((i2 << 9) & 7168) | 432, 208);
                    to.r(false);
                    C5276kF1 v2 = to.v();
                    if (v2 != null) {
                        v2.d = new G80(c8584xU0, ku0, interfaceC0543Ff0, i, 2);
                        return;
                    }
                    return;
                }
                to.r(z);
                boolean z3 = z;
                R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(-1409105749, to, new C8975z3(interfaceC0543Ff0, interfaceC1367Nd14, interfaceC1367Nd13, c7996v80, c2663Zp1, interfaceC1367Nd15, applicationContext, interfaceC1367Nd16, context, ku0, c2663Zp12)), to, 196608, 31);
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) interfaceC1367Nd15.getValue();
                to.b0(-124390816);
                if (interfaceC0439Ef0 != null) {
                    to.b0(-2060705441);
                    Object Q4 = to.Q();
                    if (Q4 == c0767Hj0) {
                        interfaceC1367Nd12 = interfaceC1367Nd15;
                        Q4 = new XH(interfaceC1367Nd12, 22);
                        to.l0(Q4);
                    } else {
                        interfaceC1367Nd12 = interfaceC1367Nd15;
                    }
                    to.r(z3);
                    DS2.a((InterfaceC0439Ef0) Q4, new C4097fY(3), AbstractC1416Np2.o(694881259, to, new C6726q3(interfaceC0439Ef0, interfaceC1367Nd12, 1)), to, 438, 0);
                }
                to.r(z3);
                if (((Boolean) interfaceC1367Nd16.getValue()).booleanValue()) {
                    Set a2 = c7996v80.a();
                    to.b0(-124369665);
                    Object Q5 = to.Q();
                    if (Q5 == c0767Hj0) {
                        interfaceC1367Nd1 = interfaceC1367Nd16;
                        Q5 = new XH(interfaceC1367Nd1, 24);
                        to.l0(Q5);
                    } else {
                        interfaceC1367Nd1 = interfaceC1367Nd16;
                    }
                    to.r(z3);
                    a(a2, (InterfaceC0439Ef0) Q5, new L80(c7996v80, interfaceC1367Nd1, c2663Zp1), to, 56);
                }
            }
            z2 = true;
            if (!((Boolean) to.l(AbstractC3242c80.a)).booleanValue()) {
            }
        }
        C5276kF1 v3 = to.v();
        if (v3 != null) {
            v3.d = new G80(c8584xU0, ku0, interfaceC0543Ff0, i, 0);
        }
    }

    public static final void c(int i, TO to) {
        to.d0(485642713);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(-1226670668);
            Object Q = to.Q();
            C0767Hj0 c0767Hj0 = OO.a;
            if (Q == c0767Hj0) {
                Q = C0993Jn2.c.j(context);
                to.l0(Q);
            }
            C0993Jn2 c0993Jn2 = (C0993Jn2) Q;
            Object k = AbstractC2628Zg2.k(-1226668723, to, false);
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (k == c0767Hj0) {
                k = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) k;
            Object k2 = AbstractC2628Zg2.k(-1226667059, to, false);
            if (k2 == c0767Hj0) {
                k2 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-1226665331, to, false);
            if (k3 == c0767Hj0) {
                k3 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-1226663508, to, false);
            if (k4 == c0767Hj0) {
                k4 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(-1226661715, to, false);
            if (k5 == c0767Hj0) {
                k5 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k5;
            Object k6 = AbstractC2628Zg2.k(-1226659924, to, false);
            if (k6 == c0767Hj0) {
                k6 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
                to.l0(k6);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k6;
            Object k7 = AbstractC2628Zg2.k(-1226658227, to, false);
            if (k7 == c0767Hj0) {
                k7 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k7);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k7;
            Object k8 = AbstractC2628Zg2.k(-1226656307, to, false);
            if (k8 == c0767Hj0) {
                k8 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k8);
            }
            InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) k8;
            Object k9 = AbstractC2628Zg2.k(-1226654612, to, false);
            if (k9 == c0767Hj0) {
                k9 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
                to.l0(k9);
            }
            InterfaceC1367Nd1 interfaceC1367Nd19 = (InterfaceC1367Nd1) k9;
            Object k10 = AbstractC2628Zg2.k(-1226652980, to, false);
            if (k10 == c0767Hj0) {
                k10 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
                to.l0(k10);
            }
            InterfaceC1367Nd1 interfaceC1367Nd110 = (InterfaceC1367Nd1) k10;
            Object k11 = AbstractC2628Zg2.k(-1226651316, to, false);
            if (k11 == c0767Hj0) {
                k11 = AbstractC6217o03.g(Boolean.TRUE, c7562tO2);
                to.l0(k11);
            }
            InterfaceC1367Nd1 interfaceC1367Nd111 = (InterfaceC1367Nd1) k11;
            Object k12 = AbstractC2628Zg2.k(-1226649461, to, false);
            if (k12 == c0767Hj0) {
                k12 = AbstractC6217o03.g(EnumC8662xn2.Q, c7562tO2);
                to.l0(k12);
            }
            InterfaceC1367Nd1 interfaceC1367Nd112 = (InterfaceC1367Nd1) k12;
            Object k13 = AbstractC2628Zg2.k(-1226646739, to, false);
            if (k13 == c0767Hj0) {
                k13 = AbstractC5717m03.i(30);
                to.l0(k13);
            }
            C2663Zp1 c2663Zp1 = (C2663Zp1) k13;
            Object k14 = AbstractC2628Zg2.k(-1226644022, to, false);
            if (k14 == c0767Hj0) {
                k14 = AbstractC5717m03.i(3);
                to.l0(k14);
            }
            C2663Zp1 c2663Zp12 = (C2663Zp1) k14;
            Object k15 = AbstractC2628Zg2.k(-1226641299, to, false);
            if (k15 == c0767Hj0) {
                k15 = AbstractC6217o03.g(H30.N, c7562tO2);
                to.l0(k15);
            }
            InterfaceC1367Nd1 interfaceC1367Nd113 = (InterfaceC1367Nd1) k15;
            Object k16 = AbstractC2628Zg2.k(-1226638477, to, false);
            if (k16 == c0767Hj0) {
                c0993Jn2.getClass();
                k16 = Boolean.valueOf(C0993Jn2.h());
                to.l0(k16);
            }
            boolean booleanValue = ((Boolean) k16).booleanValue();
            to.r(false);
            AbstractC6793qJ2.e(to, new C0265Cn2(c0993Jn2, interfaceC1367Nd1, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd18, interfaceC1367Nd19, interfaceC1367Nd110, interfaceC1367Nd111, interfaceC1367Nd112, c2663Zp1, c2663Zp12, interfaceC1367Nd113, null), C0589Fq2.a);
            R03.b(null, false, 0.0f, 0.0f, null, AbstractC1416Np2.o(313814307, to, new C0577Fn2(interfaceC1367Nd1, c0993Jn2, context, interfaceC1367Nd12, interfaceC1367Nd13, interfaceC1367Nd14, interfaceC1367Nd15, interfaceC1367Nd16, interfaceC1367Nd17, interfaceC1367Nd18, interfaceC1367Nd19, interfaceC1367Nd110, interfaceC1367Nd111, interfaceC1367Nd112, c2663Zp1, c2663Zp12, interfaceC1367Nd113, booleanValue)), to, 196608, 31);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8993z71(i, 21);
        }
    }

    public static final void d(int i, C2663Zp1 c2663Zp1) {
        c2663Zp1.i(i);
    }

    public static final void e(C0889In2 c0889In2, Q7 q7, TO to, int i) {
        int i2;
        int i3;
        boolean z;
        boolean z2;
        to.d0(1779947646);
        C9113zb1 c9113zb1 = C9113zb1.b;
        InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
        C3841eW2 c3841eW2 = AbstractC3385ci.c;
        C2449Xo c2449Xo = C7363sb1.a0;
        C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
        int i4 = to.P;
        InterfaceC3431ct1 n = to.n();
        InterfaceC0216Cb1 h = CP0.h(to, d);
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
        C6060nO c6060nO = JO.f;
        YQ2.c(to, c6060nO, a2);
        C6060nO c6060nO2 = JO.e;
        YQ2.c(to, c6060nO2, n);
        C6060nO c6060nO3 = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
            AbstractC4244g8.n(i4, to, i4, c6060nO3);
        }
        C6060nO c6060nO4 = JO.d;
        YQ2.c(to, c6060nO4, h);
        C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
        int i5 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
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
        YQ2.c(to, c6060nO, b);
        YQ2.c(to, c6060nO2, n2);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
            AbstractC4244g8.n(i5, to, i5, c6060nO3);
        }
        YQ2.c(to, c6060nO4, h2);
        if (1.0f <= 0.0d) {
            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
        }
        LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
        C7547tL a3 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
        int i6 = to.P;
        InterfaceC3431ct1 n3 = to.n();
        InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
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
        YQ2.c(to, c6060nO, a3);
        YQ2.c(to, c6060nO2, n3);
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
            AbstractC4244g8.n(i6, to, i6, c6060nO3);
        }
        YQ2.c(to, c6060nO4, h3);
        int ordinal = c0889In2.b.ordinal();
        if (ordinal == 0) {
            i2 = R.string.settings_safety_touchguard_trip_screen_on;
        } else if (ordinal == 1) {
            i2 = R.string.settings_safety_touchguard_trip_motion;
        } else if (ordinal == 2) {
            i2 = R.string.settings_safety_touchguard_trip_unplugged;
        } else if (ordinal == 3) {
            i2 = R.string.settings_safety_touchguard_trip_wrong_voice;
        } else {
            if (ordinal != 4) {
                throw new RuntimeException();
            }
            i2 = R.string.settings_safety_touchguard_trip_unlocked;
        }
        String g = p13.g(i2, to);
        C6655pl2 x = C1779Rc1.x();
        C1589Ph c1589Ph = C1589Ph.a;
        c1589Ph.a();
        AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x, to, 0, 0, 65530);
        String h4 = p13.h(R.string.settings_safety_touchguard_strike, new Object[]{String.valueOf(c0889In2.c)}, to);
        StringBuilder sb = new StringBuilder();
        sb.append(new SimpleDateFormat("h:mm a, d MMM", Locale.US).format(new Date(c0889In2.a)));
        String str = c0889In2.f;
        if (str != null && !AbstractC2396Xa2.p(str)) {
            sb.append(" · ");
            sb.append(str);
        }
        String g2 = AbstractC6454oy.g(sb, " · ", h4);
        C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
        c1589Ph.a();
        AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
        boolean z4 = true;
        to.r(true);
        to.r(true);
        to.b0(2059604231);
        List list = c0889In2.e;
        if (!list.isEmpty()) {
            float f = 8;
            AbstractC8216w03.a(to, d.f(c9113zb1, f));
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f), C7363sb1.X, to, 6);
            int i7 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h5 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO, b2);
            YQ2.c(to, c6060nO2, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h5);
            to.b0(1275999092);
            int i8 = 0;
            for (Object obj : list) {
                int i9 = i8 + 1;
                if (i8 < 0) {
                    TK.s();
                    throw null;
                }
                String str2 = (String) obj;
                String h6 = p13.h(R.string.settings_safety_touchguard_photo_n, new Object[]{String.valueOf(i9)}, to);
                to.b0(-589645280);
                boolean g3 = (((((i & 112) ^ 48) <= 32 || !to.g(q7)) && (i & 48) != 32) ? false : z4) | to.g(str2);
                Object Q = to.Q();
                if (g3 || Q == OO.a) {
                    Q = new C2642Zk0(4, str2, q7);
                    to.l0(Q);
                }
                to.r(false);
                OV0.c(h6, (InterfaceC0439Ef0) Q, null, null, false, 0L, to, 0, 60);
                i8 = i9;
                z4 = true;
            }
            i3 = i;
            z2 = false;
            to.r(false);
            z = true;
            to.r(true);
        } else {
            i3 = i;
            z = true;
            z2 = false;
        }
        C5276kF1 f2 = AbstractC4244g8.f(to, z2, z);
        if (f2 != null) {
            f2.d = new C6126ne1(c0889In2, q7, i3, 14);
        }
    }

    public static final void f(C0993Jn2 c0993Jn2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, InterfaceC1367Nd1 interfaceC1367Nd14, InterfaceC1367Nd1 interfaceC1367Nd15, InterfaceC1367Nd1 interfaceC1367Nd16, InterfaceC1367Nd1 interfaceC1367Nd17, InterfaceC1367Nd1 interfaceC1367Nd18, InterfaceC1367Nd1 interfaceC1367Nd19, InterfaceC1367Nd1 interfaceC1367Nd110, InterfaceC1367Nd1 interfaceC1367Nd111, InterfaceC1367Nd1 interfaceC1367Nd112, C2663Zp1 c2663Zp1, C2663Zp1 c2663Zp12, InterfaceC1367Nd1 interfaceC1367Nd113) {
        List c;
        interfaceC1367Nd1.setValue(Boolean.valueOf(c0993Jn2.b.getBoolean("master", false)));
        interfaceC1367Nd12.setValue(Boolean.valueOf(c0993Jn2.b()));
        interfaceC1367Nd13.setValue(Boolean.valueOf(c0993Jn2.b.getBoolean("god_mode", false)));
        interfaceC1367Nd14.setValue(Boolean.valueOf(c0993Jn2.b.getBoolean("voice_check", true)));
        interfaceC1367Nd15.setValue(Boolean.valueOf(c0993Jn2.b.getBoolean("open_disarm", false)));
        interfaceC1367Nd16.setValue(Boolean.valueOf(c0993Jn2.b.getBoolean("warn_first", true)));
        interfaceC1367Nd17.setValue(Boolean.valueOf(c0993Jn2.g()));
        interfaceC1367Nd18.setValue(Boolean.valueOf(c0993Jn2.b.getBoolean("alert_contacts", false)));
        interfaceC1367Nd19.setValue(Boolean.valueOf(c0993Jn2.b.getBoolean("relock", true)));
        interfaceC1367Nd110.setValue(Boolean.valueOf(c0993Jn2.b.getBoolean("torch", true)));
        interfaceC1367Nd111.setValue(Boolean.valueOf(c0993Jn2.b.getBoolean("unplug", true)));
        interfaceC1367Nd112.setValue(c0993Jn2.d());
        c2663Zp1.i(c0993Jn2.f());
        C0161Bn2 c0161Bn2 = C0161Bn2.a;
        c2663Zp12.i(BU2.l(c0993Jn2.b.getInt("photos", 3), 0, 6));
        synchronized (C0993Jn2.d) {
            c = c0993Jn2.c();
        }
        interfaceC1367Nd113.setValue(c);
    }

    public static int g(int i) {
        return a[BU2.l(i, 0, 15)];
    }

    public static final Set h(Context context) {
        Object rk1;
        try {
            List<ResolveInfo> queryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"), 131072);
            ArrayList arrayList = new ArrayList(UK.t(queryIntentActivities, 10));
            Iterator<T> it = queryIntentActivities.iterator();
            while (it.hasNext()) {
                arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
            }
            rk1 = SK.t0(arrayList);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = M30.N;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        return (Set) rk1;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0126 A[Catch: all -> 0x0133, TryCatch #2 {all -> 0x0133, blocks: (B:35:0x0120, B:37:0x0126, B:39:0x012c, B:42:0x0139), top: B:34:0x0120 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0154 A[Catch: all -> 0x0163, TryCatch #1 {all -> 0x0163, blocks: (B:48:0x014e, B:50:0x0154, B:52:0x015a, B:55:0x0169, B:57:0x016f, B:59:0x0175, B:61:0x017b, B:65:0x0188), top: B:47:0x014e }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016f A[Catch: all -> 0x0163, TryCatch #1 {all -> 0x0163, blocks: (B:48:0x014e, B:50:0x0154, B:52:0x015a, B:55:0x0169, B:57:0x016f, B:59:0x0175, B:61:0x017b, B:65:0x0188), top: B:47:0x014e }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01ac A[Catch: all -> 0x01ba, TryCatch #4 {all -> 0x01ba, blocks: (B:71:0x019f, B:80:0x01ac, B:83:0x01bd, B:86:0x01c8, B:89:0x01d3, B:97:0x021a, B:100:0x0221, B:123:0x0214, B:93:0x01db, B:103:0x01e2, B:105:0x01e8, B:114:0x0203, B:120:0x01ef), top: B:70:0x019f, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x021f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4410gn1 i(Context context) {
        Object rk1;
        Location location;
        Double d;
        Double d2;
        Object rk12;
        Object rk13;
        Object rk14;
        Object rk15;
        ConnectivityManager connectivityManager;
        Object rk16;
        TelephonyManager k;
        String obj;
        String networkOperatorName;
        String simOperatorName;
        String lowerCase;
        String simCountryIso;
        int b;
        int b2;
        Object next;
        String str = null;
        try {
            b = RQ2.b(context, "android.permission.ACCESS_FINE_LOCATION");
            b2 = RQ2.b(context, "android.permission.ACCESS_COARSE_LOCATION");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (b != 0) {
            if (b2 == 0) {
            }
            rk1 = null;
            if (rk1 instanceof RK1) {
                rk1 = null;
            }
            location = (Location) rk1;
            double d3 = 1.0d;
            if (location != null) {
                double latitude = location.getLatitude();
                double d4 = 1.0d;
                for (int i = 0; i < 2; i++) {
                    d4 *= 10;
                }
                d = Double.valueOf(Math.round(latitude * d4) / d4);
            } else {
                d = null;
            }
            if (location != null) {
                double longitude = location.getLongitude();
                for (int i2 = 0; i2 < 2; i2++) {
                    d3 *= 10;
                }
                d2 = Double.valueOf(Math.round(longitude * d3) / d3);
            } else {
                d2 = null;
            }
            Long valueOf = location != null ? Long.valueOf(BU2.f((System.currentTimeMillis() - location.getTime()) / 1000, 0L)) : null;
            try {
                rk12 = context.getSharedPreferences("maya_ops_place", 0).getString("area", "");
                if (rk12 == null) {
                    rk12 = "";
                }
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            if (rk12 instanceof RK1) {
                rk12 = "";
            }
            String str2 = (String) rk12;
            try {
                TelephonyManager k2 = k(context);
                lowerCase = (k2 != null || (simCountryIso = k2.getSimCountryIso()) == null) ? null : simCountryIso.toLowerCase(Locale.ROOT);
                if (lowerCase == null) {
                    lowerCase = "";
                }
                rk13 = AbstractC1564Pa2.p0(4, lowerCase);
            } catch (Throwable th3) {
                rk13 = new RK1(th3);
            }
            if (rk13 instanceof RK1) {
                rk13 = "";
            }
            String str3 = (String) rk13;
            try {
                TelephonyManager k3 = k(context);
                obj = (k3 != null || (simOperatorName = k3.getSimOperatorName()) == null) ? null : AbstractC1564Pa2.s0(simOperatorName).toString();
                if (obj == null) {
                    obj = "";
                }
                if (AbstractC2396Xa2.p(obj)) {
                    TelephonyManager k4 = k(context);
                    if (k4 != null && (networkOperatorName = k4.getNetworkOperatorName()) != null) {
                        str = AbstractC1564Pa2.s0(networkOperatorName).toString();
                    }
                    obj = str == null ? "" : str;
                }
                rk14 = AbstractC1564Pa2.p0(32, obj);
            } catch (Throwable th4) {
                rk14 = new RK1(th4);
            }
            if (rk14 instanceof RK1) {
                rk14 = "";
            }
            String str4 = (String) rk14;
            try {
                connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                if (connectivityManager == null) {
                    rk15 = "";
                } else {
                    NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                    if (networkCapabilities == null) {
                        rk15 = "none";
                    } else if (networkCapabilities.hasTransport(1)) {
                        rk15 = "wifi";
                    } else if (networkCapabilities.hasTransport(3)) {
                        rk15 = "ethernet";
                    } else if (networkCapabilities.hasTransport(0)) {
                        Object obj2 = "cell";
                        try {
                            k = k(context);
                        } catch (Throwable th5) {
                            rk16 = new RK1(th5);
                        }
                        if (k != null) {
                            int dataNetworkType = Build.VERSION.SDK_INT >= 30 ? k.getDataNetworkType() : k.getNetworkType();
                            if (dataNetworkType != 12) {
                                if (dataNetworkType == 13) {
                                    rk16 = "4g";
                                } else if (dataNetworkType != 15) {
                                    if (dataNetworkType != 20) {
                                        switch (dataNetworkType) {
                                            case 1:
                                            case 2:
                                            case 4:
                                            case 7:
                                                rk16 = "2g";
                                                break;
                                        }
                                    } else {
                                        rk16 = "5g";
                                    }
                                }
                                if (!(rk16 instanceof RK1)) {
                                    obj2 = rk16;
                                }
                                rk15 = (String) obj2;
                            }
                            rk16 = "3g";
                            if (!(rk16 instanceof RK1)) {
                            }
                            rk15 = (String) obj2;
                        }
                        rk16 = "cell";
                        if (!(rk16 instanceof RK1)) {
                        }
                        rk15 = (String) obj2;
                    } else {
                        rk15 = "other";
                    }
                }
            } catch (Throwable th6) {
                rk15 = new RK1(th6);
            }
            return new C4410gn1(d, d2, valueOf, str2, str3, str4, (String) (rk15 instanceof RK1 ? "" : rk15));
        }
        Object systemService = context.getSystemService("location");
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        if (locationManager == null) {
            rk1 = null;
            if (rk1 instanceof RK1) {
            }
            location = (Location) rk1;
            double d32 = 1.0d;
            if (location != null) {
            }
            if (location != null) {
            }
            if (location != null) {
            }
            rk12 = context.getSharedPreferences("maya_ops_place", 0).getString("area", "");
            if (rk12 == null) {
            }
            if (rk12 instanceof RK1) {
            }
            String str22 = (String) rk12;
            TelephonyManager k22 = k(context);
            if (k22 != null) {
            }
            if (lowerCase == null) {
            }
            rk13 = AbstractC1564Pa2.p0(4, lowerCase);
            if (rk13 instanceof RK1) {
            }
            String str32 = (String) rk13;
            TelephonyManager k32 = k(context);
            if (k32 != null) {
            }
            if (obj == null) {
            }
            if (AbstractC2396Xa2.p(obj)) {
            }
            rk14 = AbstractC1564Pa2.p0(32, obj);
            if (rk14 instanceof RK1) {
            }
            String str42 = (String) rk14;
            connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
            if (connectivityManager == null) {
            }
            return new C4410gn1(d, d2, valueOf, str22, str32, str42, (String) (rk15 instanceof RK1 ? "" : rk15));
        }
        List<String> m = TK.m("network", "passive", "gps");
        ArrayList arrayList = new ArrayList();
        for (String str5 : m) {
            Location lastKnownLocation = locationManager.isProviderEnabled(str5) ? locationManager.getLastKnownLocation(str5) : null;
            if (lastKnownLocation != null) {
                arrayList.add(lastKnownLocation);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                long time = ((Location) next).getTime();
                do {
                    Object next2 = it.next();
                    long time2 = ((Location) next2).getTime();
                    if (time < time2) {
                        next = next2;
                        time = time2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        rk1 = (Location) next;
        if (rk1 instanceof RK1) {
        }
        location = (Location) rk1;
        double d322 = 1.0d;
        if (location != null) {
        }
        if (location != null) {
        }
        if (location != null) {
        }
        rk12 = context.getSharedPreferences("maya_ops_place", 0).getString("area", "");
        if (rk12 == null) {
        }
        if (rk12 instanceof RK1) {
        }
        String str222 = (String) rk12;
        TelephonyManager k222 = k(context);
        if (k222 != null) {
        }
        if (lowerCase == null) {
        }
        rk13 = AbstractC1564Pa2.p0(4, lowerCase);
        if (rk13 instanceof RK1) {
        }
        String str322 = (String) rk13;
        TelephonyManager k322 = k(context);
        if (k322 != null) {
        }
        if (obj == null) {
        }
        if (AbstractC2396Xa2.p(obj)) {
        }
        rk14 = AbstractC1564Pa2.p0(32, obj);
        if (rk14 instanceof RK1) {
        }
        String str422 = (String) rk14;
        connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        if (connectivityManager == null) {
        }
        return new C4410gn1(d, d2, valueOf, str222, str322, str422, (String) (rk15 instanceof RK1 ? "" : rk15));
    }

    public static int j(int i, int i2, int i3) {
        return (BU2.l(i, 0, 255) << 16) | (-16777216) | (BU2.l(i2, 0, 255) << 8) | BU2.l(i3, 0, 255);
    }

    public static TelephonyManager k(Context context) {
        Object systemService = context.getSystemService("phone");
        if (systemService instanceof TelephonyManager) {
            return (TelephonyManager) systemService;
        }
        return null;
    }
}
