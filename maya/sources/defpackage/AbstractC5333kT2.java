package defpackage;

import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.layout.a;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.List;
import java.util.Locale;

/* renamed from: kT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5333kT2 {
    public static C1854Rv0 a;

    public static C6620pd a(float f, int i) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        return new C6620pd(AbstractC7936ut2.a, Float.valueOf(0.0f), new C6870qd(f), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final void b(String str, String str2, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-682903464);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.h(z) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = AbstractC0443Eg0.P0;
            float f2 = AbstractC0443Eg0.Q0;
            C6054nM1 c = z ? AbstractC6304oM1.c(f, f, f2, f) : AbstractC6304oM1.c(f, f, f, f2);
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            to.b0(-1378243552);
            boolean z2 = (i3 & 896) == 256;
            Object Q = to.Q();
            if (z2 || Q == OO.a) {
                Q = new C8135vh(z, 1);
                to.l0(Q);
            }
            to.r(false);
            InterfaceC0216Cb1 b = a.b(d, (InterfaceC1063Kf0) Q);
            I61 e = AbstractC5426kr.e(C7363sb1.O, false);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b);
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
            YQ2.c(to, c6060nO, e);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            float f3 = 12;
            InterfaceC0216Cb1 b2 = AbstractC6832qT1.b(androidx.compose.foundation.layout.a.p(androidx.compose.foundation.a.b(AbstractC8582xT2.h(AbstractC0443Eg0.R0, z ? C0651Gg0.r : C0651Gg0.B, c9113zb1, c), z ? C0651Gg0.q : C0651Gg0.c, c).k(z ? c9113zb1 : BX2.c(1, C0651Gg0.h, c9113zb1, c)), f3, 8, f3, 6), true, C0551Fh0.m0);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.c0, to, 48);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b2);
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
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            AbstractC2020Tk2.b(str, new HorizontalAlignElement(C7363sb1.a0), z ? C0651Gg0.s : C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.C, to, i3 & 14, 1572864, 65528);
            to.b0(255450704);
            if (!AbstractC2396Xa2.p(str2)) {
                AbstractC2020Tk2.b(str2, androidx.compose.foundation.layout.a.q(c9113zb1, 0.0f, 2, 0.0f, 0.0f, 13), z ? C0651Gg0.t : C0651Gg0.k, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.V, to, ((i3 >> 3) & 14) | 48, 1572864, 65528);
            }
            AbstractC8232w42.k(to, false, true, true);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(str, str2, z, interfaceC0216Cb12, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:81:0x0177, code lost:
    
        if (defpackage.TX2.b(r52.Q(), java.lang.Integer.valueOf(r7)) == false) goto L91;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(String str, String str2, NB1 nb1, String str3, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0439Ef0 interfaceC0439Ef03, long j, TO to, int i) {
        int i2;
        int i3;
        long j2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        C9113zb1 c9113zb1;
        String str4;
        long j3;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        to.d0(645093040);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(nb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.g(str3) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 16384 : 8192;
        }
        if ((i & 458752) == 0) {
            i2 |= to.i(interfaceC0439Ef02) ? 131072 : 65536;
        }
        int i4 = i2 | 1572864;
        if ((29360128 & i) == 0) {
            i4 |= to.i(interfaceC0439Ef03) ? 8388608 : 4194304;
        }
        if ((234881024 & i) == 0) {
            i4 |= 33554432;
        }
        if ((191739611 & i4) == 38347922 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            j3 = j;
        } else {
            to.X();
            int i5 = i & 1;
            C9113zb1 c9113zb12 = C9113zb1.b;
            if (i5 == 0 || to.D()) {
                List list = C0651Gg0.H;
                int size = list.size();
                i3 = i4 & (-234881025);
                j2 = ((ZK) list.get(size <= 0 ? 0 : Math.floorMod(str2.hashCode(), size))).a;
                interfaceC0216Cb12 = c9113zb12;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                j2 = j;
                i3 = i4 & (-234881025);
            }
            to.s();
            boolean z = nb1 == NB1.P || nb1 == NB1.Q;
            float f = 12;
            float f2 = 10;
            InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(androidx.compose.ui.draw.a.a(androidx.compose.foundation.a.b(d.d(interfaceC0216Cb12, 1.0f), C0651Gg0.b, PO2.a), C0551Fh0.n0), f, f2);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(f2), C7363sb1.Y, to, 54);
            int i6 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z2 = to.a instanceof InterfaceC1693Qh;
            if (!z2) {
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
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n2);
            C6060nO c6060nO3 = JO.g;
            if (to.O) {
                c9113zb1 = c9113zb12;
            } else {
                c9113zb1 = c9113zb12;
            }
            AbstractC4244g8.n(i6, to, i6, c6060nO3);
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            L62 l62 = C7402sl0.a;
            C1854Rv0 c1854Rv0 = (C1854Rv0) C7402sl0.f.getValue();
            String g = p13.g(R.string.toolsui_gz_back, to);
            long j4 = C0651Gg0.i;
            C9113zb1 c9113zb13 = c9113zb1;
            InterfaceC0216Cb1 interfaceC0216Cb14 = interfaceC0216Cb12;
            e(c1854Rv0, g, j4, AbstractC0443Eg0.I0, AbstractC0443Eg0.J0, interfaceC0439Ef0, null, 0L, to, ((i3 << 3) & 458752) | 27648, 192);
            int i7 = 0;
            while (true) {
                if (i7 >= str.length()) {
                    str4 = "?";
                    break;
                }
                int codePointAt = str.codePointAt(i7);
                if (Character.isLetterOrDigit(codePointAt)) {
                    str4 = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                    break;
                }
                i7 += Character.charCount(codePointAt);
            }
            AbstractC4331gT2.b(str4, j2, z ? C0651Gg0.A : C0651Gg0.h, EnumC1290Mk0.R, null, null, to, 3072, 48);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i8 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
            if (!z2) {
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                AbstractC4244g8.n(i8, to, i8, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            AbstractC2020Tk2.b(str, AbstractC6832qT1.b(c9113zb13, false, C0551Fh0.o0), j4, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0547Fg0.r, to, i3 & 14, 1575984, 55288);
            AbstractC2020Tk2.b(str3, null, z ? C0651Gg0.q : C0651Gg0.k, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0547Fg0.M, to, (i3 >> 9) & 14, 1575984, 55290);
            to.r(true);
            to.b0(634433919);
            if (interfaceC0439Ef03 != null) {
                float f3 = 4;
                AbstractC8582xT2.f(p13.g(R.string.toolsui_gz_invite, to), interfaceC0439Ef03, AbstractC2018Tk0.j, d.h(c9113zb13, AbstractC0443Eg0.M0, 0.0f, 2), false, false, new C9169zp1(f, f3, f, f3), to, ((i3 >> 18) & 112) | 1576320, 48);
            }
            to.r(false);
            e((C1854Rv0) C7402sl0.h.getValue(), p13.g(R.string.toolsui_gz_menu, to), C0651Gg0.j, AbstractC0443Eg0.K0, AbstractC0443Eg0.L0, interfaceC0439Ef02, null, 0L, to, (i3 & 458752) | 27648, 192);
            to.r(true);
            j3 = j2;
            interfaceC0216Cb13 = interfaceC0216Cb14;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2122Uk0(str, str2, nb1, str3, interfaceC0439Ef0, interfaceC0439Ef02, interfaceC0216Cb13, interfaceC0439Ef03, j3, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(String str, InterfaceC0543Ff0 interfaceC0543Ff0, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC0439Ef0 interfaceC0439Ef02, boolean z2, TO to, int i, int i2) {
        int i3;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        int i4;
        boolean z3;
        int i5;
        C9113zb1 c9113zb1;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        InterfaceC0439Ef0 interfaceC0439Ef04;
        boolean z4;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        InterfaceC0439Ef0 interfaceC0439Ef05;
        to.d0(-1323335595);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0543Ff0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        int i6 = i3 | 24576;
        if ((i & 458752) == 0) {
            i6 |= to.h(z) ? 131072 : 65536;
        }
        int i7 = i2 & 64;
        if (i7 != 0) {
            i6 |= 1572864;
        } else if ((3670016 & i) == 0) {
            interfaceC0439Ef03 = interfaceC0439Ef02;
            i6 |= to.i(interfaceC0439Ef03) ? 1048576 : 524288;
            i4 = i2 & 128;
            if (i4 == 0) {
                i6 |= 12582912;
                z3 = z2;
            } else {
                z3 = z2;
                if ((i & 29360128) == 0) {
                    i6 |= to.h(z3) ? 8388608 : 4194304;
                }
            }
            if ((i6 & 23967451) == 4793490 || !to.F()) {
                to.X();
                i5 = i & 1;
                c9113zb1 = C9113zb1.b;
                if (i5 != 0 || to.D()) {
                    if (i7 != 0) {
                        interfaceC0439Ef03 = null;
                    }
                    interfaceC0216Cb12 = c9113zb1;
                    interfaceC0439Ef04 = interfaceC0439Ef03;
                    if (i4 != 0) {
                        z3 = true;
                    }
                } else {
                    to.V();
                    interfaceC0216Cb12 = interfaceC0216Cb1;
                    interfaceC0439Ef04 = interfaceC0439Ef03;
                }
                to.s();
                float f = 10;
                float f2 = 8;
                InterfaceC0216Cb1 p = androidx.compose.foundation.layout.a.p(androidx.compose.ui.draw.a.a(androidx.compose.foundation.a.b(d.d(interfaceC0216Cb12, 1.0f), C0651Gg0.b, PO2.a), C0551Fh0.p0), f, f2, f, f);
                C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(f2), C7363sb1.Y, to, 54);
                int i8 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, p);
                KO.f.getClass();
                InterfaceC0439Ef0 interfaceC0439Ef06 = JO.b;
                if (to.a instanceof InterfaceC1693Qh) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    to.m(interfaceC0439Ef06);
                } else {
                    to.o0();
                }
                YQ2.c(to, JO.f, b);
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i8))) {
                    AbstractC4244g8.n(i8, to, i8, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                to.b0(734986859);
                if (interfaceC0439Ef04 != null) {
                    e((C1854Rv0) C7402sl0.i.getValue(), p13.g(R.string.toolsui_gz_reaction, to), C0651Gg0.n, AbstractC0443Eg0.V0, AbstractC0443Eg0.J0, interfaceC0439Ef04, null, C0651Gg0.c, to, ((i6 >> 3) & 458752) | 27648, 64);
                }
                to.r(false);
                C6054nM1 b2 = AbstractC6304oM1.b(AbstractC0443Eg0.W0 / 2);
                String g = p13.g(R.string.toolsui_gz_message, to);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
                to.b0(735003129);
                boolean g2 = to.g(g);
                Object Q = to.Q();
                Object obj = OO.a;
                if (g2 || Q == obj) {
                    Q = new J8(g, 13);
                    to.l0(Q);
                }
                to.r(false);
                InterfaceC0216Cb1 b3 = AbstractC6832qT1.b(layoutWeightElement, false, (InterfaceC0543Ff0) Q);
                C6655pl2 a2 = C6655pl2.a(AbstractC0547Fg0.D, C0651Gg0.i, 0L, null, null, null, null, 0L, null, 0, 0L, null, null, 16777214);
                L62 l62 = new L62(C0651Gg0.q);
                C6013nC0 c6013nC0 = new C6013nC0(0, null, 0, 4, 119);
                to.b0(735012600);
                boolean z5 = ((((458752 & i6) ^ 196608) > 131072 && to.h(z)) || (i6 & 196608) == 131072) | ((i6 & 7168) == 2048);
                Object Q2 = to.Q();
                if (z5 || Q2 == obj) {
                    Q2 = new R40(1, interfaceC0439Ef0, z);
                    to.l0(Q2);
                }
                to.r(false);
                int i9 = i6;
                boolean z6 = z3;
                InterfaceC0216Cb1 interfaceC0216Cb14 = interfaceC0216Cb12;
                AbstractC0266Co.a(str, interfaceC0543Ff0, b3, z6, false, a2, c6013nC0, new C5513lC0(null, null, null, (InterfaceC0543Ff0) Q2, 31), false, 4, 0, null, null, null, l62, AbstractC1416Np2.o(-1211142617, to, new C2226Vk0(b2, str, str2, 0)), to, (i6 & 14) | 806879232 | (i6 & 112) | ((i6 >> 12) & 7168), 196608, 15632);
                AbstractC8582xT2.e(interfaceC0439Ef0, AbstractC2018Tk0.n, d.l(c9113zb1, AbstractC0443Eg0.Y0), z && z6, false, null, p13.g(R.string.toolsui_gz_send, to), null, AbstractC1416Np2.o(970632855, to, new C2330Wk0(z, z6)), to, ((i9 >> 9) & 14) | 100663728, 176);
                to.r(true);
                z4 = z6;
                interfaceC0216Cb13 = interfaceC0216Cb14;
                interfaceC0439Ef05 = interfaceC0439Ef04;
            } else {
                to.V();
                interfaceC0216Cb13 = interfaceC0216Cb1;
                z4 = z3;
                interfaceC0439Ef05 = interfaceC0439Ef03;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C2434Xk0(str, interfaceC0543Ff0, str2, interfaceC0439Ef0, interfaceC0216Cb13, z, interfaceC0439Ef05, z4, i, i2);
                return;
            }
            return;
        }
        interfaceC0439Ef03 = interfaceC0439Ef02;
        i4 = i2 & 128;
        if (i4 == 0) {
        }
        if ((i6 & 23967451) == 4793490) {
        }
        to.X();
        i5 = i & 1;
        c9113zb1 = C9113zb1.b;
        if (i5 != 0) {
        }
        if (i7 != 0) {
        }
        interfaceC0216Cb12 = c9113zb1;
        interfaceC0439Ef04 = interfaceC0439Ef03;
        if (i4 != 0) {
        }
        to.s();
        float f3 = 10;
        float f22 = 8;
        InterfaceC0216Cb1 p2 = androidx.compose.foundation.layout.a.p(androidx.compose.ui.draw.a.a(androidx.compose.foundation.a.b(d.d(interfaceC0216Cb12, 1.0f), C0651Gg0.b, PO2.a), C0551Fh0.p0), f3, f22, f3, f3);
        C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.g(f22), C7363sb1.Y, to, 54);
        int i82 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, p2);
        KO.f.getClass();
        InterfaceC0439Ef0 interfaceC0439Ef062 = JO.b;
        if (to.a instanceof InterfaceC1693Qh) {
        }
    }

    public static final void e(C1854Rv0 c1854Rv0, String str, long j, float f, float f2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, long j2, TO to, int i, int i2) {
        int i3;
        long j3;
        long j4;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-1302454626);
        if ((i & 14) == 0) {
            i3 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= to.d(f) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i3 |= to.d(f2) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 131072 : 65536;
        }
        int i4 = 1572864 | i3;
        int i5 = i2 & 128;
        if (i5 != 0) {
            i4 = 14155776 | i3;
            j3 = j2;
        } else {
            j3 = j2;
            if ((29360128 & i) == 0) {
                i4 |= to.f(j3) ? 8388608 : 4194304;
            }
        }
        if ((23967451 & i4) == 4793490 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
            j4 = j3;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            if (i5 != 0) {
                j3 = ZK.g;
            }
            InterfaceC0216Cb1 e = androidx.compose.foundation.a.e(androidx.compose.foundation.a.b(d.l(c9113zb1, f), j3, AbstractC6304oM1.a), false, null, new JL1(0), interfaceC0439Ef0, 3);
            to.b0(271828127);
            boolean z = (i4 & 112) == 32;
            Object Q = to.Q();
            if (z || Q == OO.a) {
                Q = new J8(str, 14);
                to.l0(Q);
            }
            to.r(false);
            InterfaceC0216Cb1 b = AbstractC6832qT1.b(e, false, (InterfaceC0543Ff0) Q);
            I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
            int i6 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, b);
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
            YQ2.c(to, JO.f, e2);
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, f2), j, to, (i4 & 14) | 48 | ((i4 << 3) & 7168), 0);
            to.r(true);
            j4 = j3;
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2538Yk0(c1854Rv0, str, j, f, f2, interfaceC0439Ef0, interfaceC0216Cb12, j4, i, i2);
        }
    }

    public static final void f(String str, YT0 yt0, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(239664230);
        if ((i & 14) == 0) {
            i2 = i | (to.g(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(yt0) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 14;
            InterfaceC0216Cb1 o = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.e(androidx.compose.foundation.a.b(d.h(d.d(c9113zb1, 1.0f), AbstractC0443Eg0.D0, 0.0f, 2), C0651Gg0.w, PO2.a), false, null, new JL1(0), yt0, 3), f, 0.0f, 2);
            C2553Yo c2553Yo = C7363sb1.Y;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(8), c2553Yo, to, 54);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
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
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            long j = C0651Gg0.m;
            AbstractC8582xT2.c(j, AbstractC0443Eg0.E0, AbstractC0443Eg0.F0, null, to, 432);
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_gz_live, to), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.A, to, 0, 1575936, 57338);
            C6655pl2 c6655pl2 = AbstractC0547Fg0.I;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC2020Tk2.b(str, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), j, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c6655pl2, to, i3 & 14, 1575984, 55288);
            C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
            int i5 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo0);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO, b2);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            AbstractC2020Tk2.b(p13.g(R.string.toolsui_gz_bar_play, to), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.B, to, 0, 1575936, 57338);
            AbstractC0699Gs0.a((C1854Rv0) C7402sl0.g.getValue(), null, d.l(c9113zb1, f), j, to, 432, 0);
            to.r(true);
            to.r(true);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1((Object) str, (InterfaceC0439Ef0) yt0, (Object) interfaceC0216Cb12, i, 21);
        }
    }

    public static final void g(List list, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        to.d0(2061512749);
        C9113zb1 c9113zb1 = C9113zb1.b;
        float f = AbstractC0443Eg0.U0;
        float max = f <= 0.0f ? 0.0f : Math.max(f, Math.min(AbstractC0443Eg0.e, f) + AbstractC0443Eg0.f);
        float f2 = 12;
        TY2.b(androidx.compose.foundation.layout.a.q(d.d(c9113zb1, 1.0f), 0.0f, 0.0f, 0.0f, ((LZ) BU2.g(new LZ(8 - max), new LZ(0))).N, 7), null, androidx.compose.foundation.layout.a.d(f2, 0.0f, f2, max, 2), false, AbstractC3385ci.g(6), null, null, false, new C3148bl0(list, interfaceC0543Ff0, 0), to, 24576, 234);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new B1(list, interfaceC0543Ff0, c9113zb1, i, 22);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(String str, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        to.d0(1130756304);
        if ((i & 14) == 0) {
            i3 = i | (to.g(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 112) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? 32 : 16;
            if ((i3 & 91) == 18 || !to.F()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                InterfaceC0216Cb1 interfaceC0216Cb14 = i4 == 0 ? c9113zb1 : interfaceC0216Cb12;
                InterfaceC0216Cb1 d = d.d(interfaceC0216Cb14, 1.0f);
                I61 e = AbstractC5426kr.e(C7363sb1.S, false);
                int i5 = to.P;
                InterfaceC3431ct1 n = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, d);
                KO.f.getClass();
                C0995Jo0 c0995Jo0 = JO.b;
                if (to.a instanceof InterfaceC1693Qh) {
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
                YQ2.c(to, JO.e, n);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to, i5, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                AbstractC2020Tk2.b(str, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.b(c9113zb1, C0651Gg0.c, AbstractC6304oM1.b(AbstractC0443Eg0.a1)), 10, 4), C0651Gg0.j, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, AbstractC0547Fg0.T, to, i3 & 14, 1572864, 65016);
                to.r(true);
                interfaceC0216Cb13 = interfaceC0216Cb14;
            } else {
                to.V();
                interfaceC0216Cb13 = interfaceC0216Cb12;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C3398cl0(str, interfaceC0216Cb13, i, i2, 0);
                return;
            }
            return;
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        if ((i3 & 91) == 18) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (i4 == 0) {
        }
        InterfaceC0216Cb1 d2 = d.d(interfaceC0216Cb14, 1.0f);
        I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
        int i52 = to.P;
        InterfaceC3431ct1 n2 = to.n();
        InterfaceC0216Cb1 h2 = CP0.h(to, d2);
        KO.f.getClass();
        C0995Jo0 c0995Jo02 = JO.b;
        if (to.a instanceof InterfaceC1693Qh) {
        }
    }

    public static C6620pd i(C6620pd c6620pd, float f) {
        float f2 = ((C6870qd) c6620pd.P).a;
        return new C6620pd(c6620pd.N, Float.valueOf(f), new C6870qd(f2), c6620pd.Q, c6620pd.R, c6620pd.S);
    }

    public static final boolean j(int i, int i2) {
        return i == i2;
    }
}
