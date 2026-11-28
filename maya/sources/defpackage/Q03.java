package defpackage;

import android.content.Context;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.net.ProtocolException;

/* loaded from: classes.dex */
public abstract class Q03 {
    /* JADX WARN: Removed duplicated region for block: B:15:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(long j, TO to, int i) {
        int i2;
        CM1 cm1;
        Object obj;
        C6986r52 c6986r52;
        boolean z;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        int i3;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        C5276kF1 v;
        int i4 = i;
        to.d0(-769996146);
        if ((i4 & 14) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i4;
        } else {
            i2 = i4;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            to.X();
            if ((i4 & 1) != 0 && !to.D()) {
                to.V();
            }
            to.s();
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            to.b0(896115203);
            Object Q = to.Q();
            Object obj2 = OO.a;
            if (Q == obj2) {
                Q = CM1.e.s(context);
                to.l0(Q);
            }
            CM1 cm12 = (CM1) Q;
            Object k = AbstractC2628Zg2.k(896116966, to, false);
            Object obj3 = k;
            if (k == obj2) {
                C6986r52 c6986r522 = new C6986r52();
                c6986r522.addAll(cm12.b());
                to.l0(c6986r522);
                obj3 = c6986r522;
            }
            C6986r52 c6986r523 = (C6986r52) obj3;
            Object k2 = AbstractC2628Zg2.k(896119914, to, false);
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (k2 == obj2) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(896121994, to, false);
            if (k3 == obj2) {
                k3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(896124000, to, false);
            if (k4 == obj2) {
                k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k4;
            to.r(false);
            FillElement fillElement = d.c;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            ZK zk = new ZK(C1589Ph.c().f);
            c1589Ph.a();
            InterfaceC0216Cb1 a = a.a(fillElement, UG.g0(TK.m(zk, new ZK(C1589Ph.c().s)), 0.0f, 0.0f, 14), null, 6);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, a);
            KO.f.getClass();
            InterfaceC0439Ef0 interfaceC0439Ef0 = JO.b;
            if (!(to.a instanceof InterfaceC1693Qh)) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(interfaceC0439Ef0);
            } else {
                to.o0();
            }
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            float f = 16;
            TY2.a(fillElement, null, new C9169zp1(f, f, f, f), false, AbstractC3385ci.g(12), null, null, false, new U31(c6986r523, j, interfaceC1367Nd15, cm12, interfaceC1367Nd13, interfaceC1367Nd14), to, 24966, 234);
            if (((Boolean) AT0.c(to, true, 896201487, interfaceC1367Nd15)).booleanValue()) {
                String g = p13.g(R.string.shell_rules_new_title, to);
                to.b0(896206832);
                Object Q2 = to.Q();
                if (Q2 == obj2) {
                    Q2 = new ON0(interfaceC1367Nd15, 26);
                    to.l0(Q2);
                }
                to.r(false);
                cm1 = cm12;
                i4 = i4;
                z = false;
                obj = obj2;
                c6986r52 = c6986r523;
                b(g, "", j, (InterfaceC0439Ef0) Q2, new C8036vI0(cm12, c6986r523, interfaceC1367Nd15, 6), to, ((i2 << 6) & 896) | 3120);
            } else {
                cm1 = cm12;
                i4 = i4;
                obj = obj2;
                c6986r52 = c6986r523;
                z = false;
            }
            to.r(z);
            R31 r31 = (R31) interfaceC1367Nd13.getValue();
            to.b0(896216873);
            if (r31 != null) {
                String g2 = p13.g(R.string.shell_rules_edit_title, to);
                to.b0(1448163823);
                Object Q3 = to.Q();
                if (Q3 == obj) {
                    interfaceC1367Nd12 = interfaceC1367Nd13;
                    Q3 = new ON0(interfaceC1367Nd12, 27);
                    to.l0(Q3);
                } else {
                    interfaceC1367Nd12 = interfaceC1367Nd13;
                }
                to.r(z);
                b(g2, r31.b, j, (InterfaceC0439Ef0) Q3, new C5480l4((Object) cm1, (Object) r31, (Object) c6986r52, interfaceC1367Nd12, 19), to, ((i2 << 6) & 896) | 3072);
            }
            to.r(z);
            R31 r312 = (R31) interfaceC1367Nd14.getValue();
            if (r312 != null) {
                to.b0(1448176112);
                Object Q4 = to.Q();
                if (Q4 == obj) {
                    interfaceC1367Nd1 = interfaceC1367Nd14;
                    Q4 = new ON0(interfaceC1367Nd1, 28);
                    to.l0(Q4);
                } else {
                    interfaceC1367Nd1 = interfaceC1367Nd14;
                }
                to.r(z);
                i3 = i4;
                AbstractC7578tS2.a((InterfaceC0439Ef0) Q4, AbstractC1416Np2.o(-1180856010, to, new Q6(cm1, r312, c6986r52, interfaceC1367Nd1, 10)), null, AbstractC1416Np2.o(-682299208, to, new C7225s3(interfaceC1367Nd1, 25)), null, AbstractC8055vN.g, AbstractC1416Np2.o(65535995, to, new K(r312, 22)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, 1772598, 0, 16276);
                v = to.v();
                if (v == null) {
                    v.d = new KC(j, i3, 4);
                    return;
                }
                return;
            }
        }
        i3 = i4;
        v = to.v();
        if (v == null) {
        }
    }

    public static final void b(String str, String str2, long j, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        to.d0(584178368);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 16384 : 8192;
        }
        int i3 = i2;
        if ((i3 & 46811) == 9362 && to.F()) {
            to.V();
        } else {
            to.b0(-87299302);
            boolean z = (i3 & 112) == 32;
            Object Q = to.Q();
            if (z || Q == OO.a) {
                Q = AbstractC6217o03.g(str2, C7562tO2.d0);
                to.l0(Q);
            }
            InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) Q;
            to.r(false);
            AbstractC7578tS2.a(interfaceC0439Ef0, AbstractC1416Np2.o(-289885432, to, new C4778iG(interfaceC1367Nd1, interfaceC0543Ff0, interfaceC0439Ef0, j)), null, AbstractC1416Np2.o(1109068170, to, new C5476l3(interfaceC0439Ef0, 19)), null, AbstractC1416Np2.o(-1786945524, to, new C4909in(str, 7)), AbstractC1416Np2.o(1060014925, to, new Z31(j, interfaceC1367Nd1)), null, 0L, 0L, 0L, 0L, 0.0f, null, to, ((i3 >> 9) & 14) | 1772592, 0, 16276);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new Y31(str, str2, j, interfaceC0439Ef0, interfaceC0543Ff0, i);
        }
    }

    public static final void c(String str, long j, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(707997181);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(a.e(LZ2.f(C9113zb1.b, AbstractC6304oM1.b(14)), false, null, null, interfaceC0439Ef0, 7), 12, 8);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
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
            YQ2.c(to, JO.f, e);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC2020Tk2.b(str, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, (i2 & 14) | ((i2 << 3) & 896), 0, 65530);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new W31(str, j, interfaceC0439Ef0, i, 0);
        }
    }

    public static final void d(R31 r31, long j, C8036vI0 c8036vI0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, TO to, int i) {
        int i2;
        to.d0(-454556932);
        if ((i & 14) == 0) {
            i2 = (to.g(r31) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c8036vI0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? 16384 : 8192;
        }
        if ((46811 & i2) == 9362 && to.F()) {
            to.V();
        } else {
            float f = 14;
            HR2.a(d.d(C9113zb1.b, 1.0f), j, 18, new C9169zp1(f, f, f, f), AbstractC1416Np2.o(1511064169, to, new X31(r31, c8036vI0, j, interfaceC0439Ef0, interfaceC0439Ef02, 0)), to, (i2 & 112) | 28038, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new Y31(r31, j, c8036vI0, interfaceC0439Ef0, interfaceC0439Ef02, i, 0);
        }
    }

    public static C3874ef e(String str) {
        int i;
        String str2;
        boolean u = AbstractC2396Xa2.u(str, "HTTP/1.", false);
        OD1 od1 = OD1.HTTP_1_0;
        if (u) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            int charAt = str.charAt(7) - '0';
            if (charAt != 0) {
                if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                od1 = OD1.HTTP_1_1;
            }
        } else {
            if (!AbstractC2396Xa2.u(str, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(str));
            }
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
        try {
            int parseInt = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                str2 = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(str));
                }
                str2 = str.substring(i + 4);
            }
            return new C3874ef(od1, parseInt, str2, 10);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(str));
        }
    }
}
