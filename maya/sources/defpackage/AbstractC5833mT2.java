package defpackage;

import android.view.View;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.List;
import java.util.Locale;

/* renamed from: mT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5833mT2 {
    public static final void a(InterfaceC0216Cb1 interfaceC0216Cb1, C5802mM c5802mM, TO to, int i) {
        to.d0(1746344905);
        int i2 = i | 6;
        if ((i & 112) == 0) {
            i2 |= to.i(c5802mM) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            interfaceC0216Cb1 = C9113zb1.b;
            InterfaceC0216Cb1 h = a.h(d.d(interfaceC0216Cb1, 1.0f));
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            int i3 = ((i2 << 6) & 7168) | 48;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(AbstractC0443Eg0.s1), C7363sb1.X, to, 6);
            int i4 = to.P;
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h2);
            c5802mM.i(AM1.a, to, Integer.valueOf(6 | ((i3 >> 6) & 112)));
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(interfaceC0216Cb1, c5802mM, i, 21);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(InterfaceC9053zM1 interfaceC9053zM1, C1854Rv0 c1854Rv0, String str, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, C1914Sk0 c1914Sk0, TO to, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        C1914Sk0 c1914Sk02;
        boolean z3;
        C1914Sk0 c1914Sk03;
        C5276kF1 v;
        to.d0(-1649224085);
        if ((i & 14) == 0) {
            i3 = (to.g(interfaceC9053zM1) ? 4 : 2) | i;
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
            i3 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 24576;
        } else if ((57344 & i) == 0) {
            z2 = z;
            i3 |= to.h(z2) ? 16384 : 8192;
            i4 = i2 & 16;
            if (i4 == 0) {
                i3 |= 196608;
            } else if ((458752 & i) == 0) {
                c1914Sk02 = c1914Sk0;
                i3 |= to.g(c1914Sk02) ? 131072 : 65536;
                if ((374491 & i3) == 74898 || !to.F()) {
                    boolean z4 = i5 != 0 ? true : z2;
                    C1914Sk0 c1914Sk04 = i4 != 0 ? AbstractC2018Tk0.t : c1914Sk02;
                    float f = 4;
                    float f2 = 8;
                    AbstractC8582xT2.e(interfaceC0439Ef0, c1914Sk04, d.h(interfaceC9053zM1.a(true), AbstractC0443Eg0.o1, 0.0f, 2).k(d.b), z4, false, null, null, new C9169zp1(f, f2, f, f2), AbstractC1416Np2.o(1268222993, to, new C4401gl0(0, c1854Rv0, str)), to, ((i3 >> 9) & 14) | 113246208 | ((i3 >> 12) & 112) | ((i3 >> 3) & 7168), 112);
                    z3 = z4;
                    c1914Sk03 = c1914Sk04;
                } else {
                    to.V();
                    z3 = z2;
                    c1914Sk03 = c1914Sk02;
                }
                v = to.v();
                if (v != null) {
                    v.d = new C4368gd(interfaceC9053zM1, c1854Rv0, str, interfaceC0439Ef0, z3, c1914Sk03, i, i2);
                    return;
                }
                return;
            }
            c1914Sk02 = c1914Sk0;
            if ((374491 & i3) == 74898) {
            }
            if (i5 != 0) {
            }
            if (i4 != 0) {
            }
            float f3 = 4;
            float f22 = 8;
            AbstractC8582xT2.e(interfaceC0439Ef0, c1914Sk04, d.h(interfaceC9053zM1.a(true), AbstractC0443Eg0.o1, 0.0f, 2).k(d.b), z4, false, null, null, new C9169zp1(f3, f22, f3, f22), AbstractC1416Np2.o(1268222993, to, new C4401gl0(0, c1854Rv0, str)), to, ((i3 >> 9) & 14) | 113246208 | ((i3 >> 12) & 112) | ((i3 >> 3) & 7168), 112);
            z3 = z4;
            c1914Sk03 = c1914Sk04;
            v = to.v();
            if (v != null) {
            }
        }
        z2 = z;
        i4 = i2 & 16;
        if (i4 == 0) {
        }
        c1914Sk02 = c1914Sk0;
        if ((374491 & i3) == 74898) {
        }
        if (i5 != 0) {
        }
        if (i4 != 0) {
        }
        float f32 = 4;
        float f222 = 8;
        AbstractC8582xT2.e(interfaceC0439Ef0, c1914Sk04, d.h(interfaceC9053zM1.a(true), AbstractC0443Eg0.o1, 0.0f, 2).k(d.b), z4, false, null, null, new C9169zp1(f32, f222, f32, f222), AbstractC1416Np2.o(1268222993, to, new C4401gl0(0, c1854Rv0, str)), to, ((i3 >> 9) & 14) | 113246208 | ((i3 >> 12) & 112) | ((i3 >> 3) & 7168), 112);
        z3 = z4;
        c1914Sk03 = c1914Sk04;
        v = to.v();
        if (v != null) {
        }
    }

    public static final void c(List list, int i, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, C6655pl2 c6655pl2, TO to, int i2, int i3) {
        int i4 = 1;
        to.d0(1273087958);
        C9113zb1 c9113zb1 = C9113zb1.b;
        C6655pl2 c6655pl22 = (i3 & 16) != 0 ? AbstractC0547Fg0.Z : c6655pl2;
        float f = 1.0f;
        boolean z = false;
        InterfaceC0216Cb1 b = AbstractC6832qT1.b(d.d(c9113zb1, 1.0f), false, C3315cQ1.i0);
        C7562tO2 c7562tO2 = AbstractC3385ci.a;
        C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(AbstractC0443Eg0.g1), C7363sb1.Y, to, 54);
        int i5 = to.P;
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
        YQ2.c(to, JO.f, b2);
        YQ2.c(to, JO.e, n);
        C6060nO c6060nO = JO.g;
        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
            AbstractC4244g8.n(i5, to, i5, c6060nO);
        }
        YQ2.c(to, JO.d, h);
        to.b0(849535894);
        int i6 = 0;
        for (Object obj : list) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                TK.s();
                throw null;
            }
            C3649dl0 c3649dl0 = (C3649dl0) obj;
            boolean z2 = i6 == i ? true : z;
            to.b0(-874074704);
            boolean e = (((((i2 & 896) ^ 384) <= 256 || !to.g(interfaceC0543Ff0)) && (i2 & 384) != 256) ? z : true) | to.e(i6);
            Object Q = to.Q();
            if (e || Q == OO.a) {
                Q = new C5524lF(i6, 1, interfaceC0543Ff0);
                to.l0(Q);
            }
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
            to.r(z);
            boolean z3 = z2;
            C1914Sk0 a = C1914Sk0.a(z2 ? AbstractC2018Tk0.o : AbstractC2018Tk0.p, 0L, 0L, 0L, c6655pl22, 95);
            if (f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            float f2 = 6;
            AbstractC8582xT2.e(interfaceC0439Ef0, a, d.h(new LayoutWeightElement(BU2.h(f, Float.MAX_VALUE), true), AbstractC0443Eg0.f1, 0.0f, 2), false, false, Boolean.valueOf(z3), null, new C9169zp1(f2, f2, f2, f2), AbstractC1416Np2.o(-623900361, to, new C7988v60(c3649dl0, c6655pl22, z3, i4)), to, 113270784, 72);
            i6 = i7;
            c6655pl22 = c6655pl22;
            c9113zb1 = c9113zb1;
            f = f;
            z = false;
        }
        C6655pl2 c6655pl23 = c6655pl22;
        C9113zb1 c9113zb12 = c9113zb1;
        C5276kF1 f3 = AbstractC4244g8.f(to, z, true);
        if (f3 != null) {
            f3.d = new C4652hl0(list, i, interfaceC0543Ff0, c9113zb12, c6655pl23, i2, i3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void d(String str, C1854Rv0 c1854Rv0, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, String str2, InterfaceC1063Kf0 interfaceC1063Kf0, TO to, int i, int i2) {
        int i3;
        String str3;
        String str4;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        C5276kF1 v;
        to.d0(-634139555);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(c1854Rv0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.h(z) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i4 = i3 | 3072;
        int i5 = i2 & 16;
        if (i5 != 0) {
            i4 = i3 | 27648;
        } else if ((57344 & i) == 0) {
            str3 = str2;
            i4 |= to.g(str3) ? 16384 : 8192;
            if ((458752 & i) == 0) {
                i4 |= to.i(interfaceC1063Kf0) ? 131072 : 65536;
            }
            if ((i4 & 374491) == 74898 || !to.F()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                if (i5 != 0) {
                    str3 = null;
                }
                String str5 = str3;
                AbstractC8582xT2.d(d.d(c9113zb1, 1.0f), 0.0f, 0L, CX2.a(AbstractC0443Eg0.u1, !z ? C0651Gg0.n : C0651Gg0.h), null, null, C7363sb1.b0, AbstractC1416Np2.o(-1831783412, to, new C7075rS(z, c1854Rv0, str, str5, interfaceC1063Kf0)), to, 14155776, 54);
                str4 = str5;
                interfaceC0216Cb12 = c9113zb1;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                str4 = str3;
            }
            v = to.v();
            if (v == null) {
                v.d = new C4368gd(str, c1854Rv0, z, interfaceC0216Cb12, str4, interfaceC1063Kf0, i, i2);
                return;
            }
            return;
        }
        str3 = str2;
        if ((458752 & i) == 0) {
        }
        if ((i4 & 374491) == 74898) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (i5 != 0) {
        }
        String str52 = str3;
        AbstractC8582xT2.d(d.d(c9113zb12, 1.0f), 0.0f, 0L, CX2.a(AbstractC0443Eg0.u1, !z ? C0651Gg0.n : C0651Gg0.h), null, null, C7363sb1.b0, AbstractC1416Np2.o(-1831783412, to, new C7075rS(z, c1854Rv0, str, str52, interfaceC1063Kf0)), to, 14155776, 54);
        str4 = str52;
        interfaceC0216Cb12 = c9113zb12;
        v = to.v();
        if (v == null) {
        }
    }

    public static final void e(String str, InterfaceC0439Ef0 interfaceC0439Ef0, String str2, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i) {
        int i2;
        C0995Jo0 c0995Jo0;
        C6060nO c6060nO;
        to.d0(796924336);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(interfaceC0959Jf0) ? 16384 : 8192;
        }
        if ((46811 & i2) == 9362 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 d = d.d(interfaceC0216Cb1, 1.0f);
            C2553Yo c2553Yo = C7363sb1.Y;
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(AbstractC0443Eg0.c1), c2553Yo, to, 54);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, d);
            KO.f.getClass();
            C0995Jo0 c0995Jo02 = JO.b;
            boolean z = to.a instanceof InterfaceC1693Qh;
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo02);
            } else {
                to.o0();
            }
            C6060nO c6060nO2 = JO.f;
            YQ2.c(to, c6060nO2, b);
            C6060nO c6060nO3 = JO.e;
            YQ2.c(to, c6060nO3, n);
            C6060nO c6060nO4 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO4);
            }
            C6060nO c6060nO5 = JO.d;
            YQ2.c(to, c6060nO5, h);
            C1914Sk0 c1914Sk0 = AbstractC2018Tk0.g;
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = AbstractC0443Eg0.i;
            AbstractC8582xT2.e(interfaceC0439Ef0, c1914Sk0, d.l(c9113zb1, f), false, false, null, str2, null, AbstractC4053fN.a, to, ((i2 >> 3) & 14) | 100663728 | ((i2 << 12) & 3670016), 184);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C2657Zo c2657Zo = C7363sb1.S;
            I61 e = AbstractC5426kr.e(c2657Zo, false);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                c0995Jo0 = c0995Jo02;
                to.m(c0995Jo0);
            } else {
                c0995Jo0 = c0995Jo02;
                to.o0();
            }
            YQ2.c(to, c6060nO2, e);
            YQ2.c(to, c6060nO3, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                c6060nO = c6060nO4;
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            } else {
                c6060nO = c6060nO4;
            }
            YQ2.c(to, c6060nO5, h2);
            C6060nO c6060nO6 = c6060nO;
            C0995Jo0 c0995Jo03 = c0995Jo0;
            AbstractC8582xT2.b(str, AbstractC0547Fg0.X, C0651Gg0.i, AbstractC6832qT1.b(c9113zb1, false, C0551Fh0.q0), 0, 0L, to, (i2 & 14) | 48, 48);
            to.r(true);
            InterfaceC0216Cb1 l = d.l(c9113zb1, f);
            I61 e2 = AbstractC5426kr.e(c2657Zo, false);
            int i5 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, l);
            if (!z) {
                AbstractC7216s03.c();
                throw null;
            }
            to.f0();
            if (to.O) {
                to.m(c0995Jo03);
            } else {
                to.o0();
            }
            YQ2.c(to, c6060nO2, e2);
            YQ2.c(to, c6060nO3, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO6);
            }
            YQ2.c(to, c6060nO5, h3);
            to.b0(-313482341);
            if (interfaceC0959Jf0 != null) {
                interfaceC0959Jf0.j(to, Integer.valueOf((i2 >> 12) & 14));
            }
            AbstractC8232w42.k(to, false, true, true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0946Jc(str, interfaceC0439Ef0, str2, interfaceC0216Cb1, interfaceC0959Jf0, i);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0133, code lost:
    
        if (defpackage.TX2.b(r36.Q(), java.lang.Integer.valueOf(r2)) == false) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void f(String str, InterfaceC0439Ef0 interfaceC0439Ef0, String str2, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC2629Zh interfaceC2629Zh, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM, TO to, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        InterfaceC2629Zh interfaceC2629Zh2;
        int i5;
        boolean z3;
        C0995Jo0 c0995Jo0;
        InterfaceC2629Zh interfaceC2629Zh3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        boolean z4;
        to.d0(-1629886225);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i6 = i3 | 3072;
        int i7 = i2 & 16;
        if (i7 != 0) {
            i6 = i3 | 27648;
        } else if ((i & 57344) == 0) {
            z2 = z;
            i6 |= to.h(z2) ? 16384 : 8192;
            i4 = i2 & 32;
            if (i4 == 0) {
                i6 |= 196608;
            } else if ((458752 & i) == 0) {
                interfaceC2629Zh2 = interfaceC2629Zh;
                i6 |= to.g(interfaceC2629Zh2) ? 131072 : 65536;
                if ((3670016 & i) == 0) {
                    i6 |= to.i(interfaceC0959Jf0) ? 1048576 : 524288;
                }
                if ((29360128 & i) == 0) {
                    i6 |= to.i(c5802mM) ? 8388608 : 4194304;
                }
                i5 = i6;
                if ((23967451 & i5) == 4793490 || !to.F()) {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    boolean z5 = i7 != 0 ? true : z2;
                    if (i4 != 0) {
                        C7562tO2 c7562tO2 = AbstractC3385ci.a;
                        interfaceC2629Zh2 = AbstractC3385ci.g(AbstractC0443Eg0.e1);
                    }
                    InterfaceC0216Cb1 b = XT2.b(androidx.compose.foundation.a.b(d.c, C0651Gg0.a, PO2.a));
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
                    int i8 = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, b);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo02 = JO.b;
                    z3 = to.a instanceof InterfaceC1693Qh;
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    InterfaceC2629Zh interfaceC2629Zh4 = interfaceC2629Zh2;
                    if (to.O) {
                        to.m(c0995Jo02);
                    } else {
                        to.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to, c6060nO, a);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to.O) {
                        c0995Jo0 = c0995Jo02;
                    } else {
                        c0995Jo0 = c0995Jo02;
                    }
                    AbstractC4244g8.n(i8, to, i8, c6060nO3);
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to, c6060nO4, h);
                    C7797uL c7797uL = C7797uL.a;
                    float f = AbstractC0443Eg0.b;
                    C0995Jo0 c0995Jo03 = c0995Jo0;
                    e(str, interfaceC0439Ef0, str2, a.p(c9113zb1, f, AbstractC0443Eg0.a, f, AbstractC0443Eg0.b1), interfaceC0959Jf0, to, (i5 & 1022) | ((i5 >> 6) & 57344));
                    InterfaceC0216Cb1 g = LZ2.g(d.d(c7797uL.a(c9113zb1, true), 1.0f));
                    to.b0(-1994355358);
                    InterfaceC0216Cb1 e = z5 ? FY2.e(c9113zb1, FY2.d(0, to, 0, 1)) : c9113zb1;
                    to.r(false);
                    InterfaceC0216Cb1 p = a.p(g.k(e), f, AbstractC0443Eg0.d1, f, AbstractC0443Eg0.c);
                    int i9 = i5 >> 12;
                    int i10 = (i9 & 7168) | (i9 & 112) | 384;
                    C7547tL a2 = AbstractC7047rL.a(interfaceC2629Zh4, C7363sb1.b0, to, ((i10 >> 3) & 14) | 48);
                    int i11 = to.P;
                    InterfaceC3431ct1 n2 = to.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to, p);
                    if (!z3) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo03);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO, a2);
                    YQ2.c(to, c6060nO2, n2);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i11))) {
                        AbstractC4244g8.n(i11, to, i11, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h2);
                    c5802mM.i(c7797uL, to, Integer.valueOf(((i10 >> 6) & 112) | 6));
                    to.r(true);
                    to.r(true);
                    interfaceC2629Zh3 = interfaceC2629Zh4;
                    interfaceC0216Cb12 = c9113zb1;
                    z4 = z5;
                } else {
                    to.V();
                    interfaceC0216Cb12 = interfaceC0216Cb1;
                    interfaceC2629Zh3 = interfaceC2629Zh2;
                    z4 = z2;
                }
                C5276kF1 v = to.v();
                if (v != null) {
                    v.d = new C4902il0(str, interfaceC0439Ef0, str2, interfaceC0216Cb12, z4, interfaceC2629Zh3, interfaceC0959Jf0, c5802mM, i, i2);
                    return;
                }
                return;
            }
            interfaceC2629Zh2 = interfaceC2629Zh;
            if ((3670016 & i) == 0) {
            }
            if ((29360128 & i) == 0) {
            }
            i5 = i6;
            if ((23967451 & i5) == 4793490) {
            }
            C9113zb1 c9113zb12 = C9113zb1.b;
            if (i7 != 0) {
            }
            if (i4 != 0) {
            }
            InterfaceC0216Cb1 b2 = XT2.b(androidx.compose.foundation.a.b(d.c, C0651Gg0.a, PO2.a));
            C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i82 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, b2);
            KO.f.getClass();
            C0995Jo0 c0995Jo022 = JO.b;
            z3 = to.a instanceof InterfaceC1693Qh;
            if (!z3) {
            }
        }
        z2 = z;
        i4 = i2 & 32;
        if (i4 == 0) {
        }
        interfaceC2629Zh2 = interfaceC2629Zh;
        if ((3670016 & i) == 0) {
        }
        if ((29360128 & i) == 0) {
        }
        i5 = i6;
        if ((23967451 & i5) == 4793490) {
        }
        C9113zb1 c9113zb122 = C9113zb1.b;
        if (i7 != 0) {
        }
        if (i4 != 0) {
        }
        InterfaceC0216Cb1 b22 = XT2.b(androidx.compose.foundation.a.b(d.c, C0651Gg0.a, PO2.a));
        C7547tL a32 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
        int i822 = to.P;
        InterfaceC3431ct1 n32 = to.n();
        InterfaceC0216Cb1 h32 = CP0.h(to, b22);
        KO.f.getClass();
        C0995Jo0 c0995Jo0222 = JO.b;
        z3 = to.a instanceof InterfaceC1693Qh;
        if (!z3) {
        }
    }

    public static final void g(String str, InterfaceC0216Cb1 interfaceC0216Cb1, long j, TO to, int i) {
        int i2;
        long j2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        long j3;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        to.d0(253832013);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 896) == 0) {
            i3 = i2 | 176;
        }
        if ((i3 & 731) == 146 && to.F()) {
            to.V();
            interfaceC0216Cb13 = interfaceC0216Cb1;
            j3 = j;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                j2 = C0651Gg0.j;
                interfaceC0216Cb12 = c9113zb1;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                j2 = j;
            }
            to.s();
            InterfaceC0216Cb1 interfaceC0216Cb14 = interfaceC0216Cb12;
            AbstractC2020Tk2.b(str.toUpperCase(Locale.ROOT), AbstractC6832qT1.b(d.d(interfaceC0216Cb12, 1.0f), false, C0551Fh0.r0), j2, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, AbstractC0547Fg0.x, to, 0, 1572864, 65016);
            j3 = j2;
            interfaceC0216Cb13 = interfaceC0216Cb14;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5152jl0(str, interfaceC0216Cb13, j3, i, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void h(String str, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, boolean z2, C6655pl2 c6655pl2, ZK zk, TO to, int i, int i2) {
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        C6655pl2 c6655pl22;
        int i6;
        ZK zk2;
        ZK zk3;
        C5276kF1 v;
        boolean z5;
        boolean z6;
        C6655pl2 c6655pl23;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        ZK zk4;
        to.d0(2084689503);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i7 = i3 | 48;
        int i8 = i2 & 4;
        if (i8 != 0) {
            i7 = i3 | 432;
        } else if ((i & 896) == 0) {
            z3 = z;
            i7 |= to.h(z3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i7 |= 3072;
            } else if ((i & 7168) == 0) {
                z4 = z2;
                i7 |= to.h(z4) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i7 |= 24576;
                } else if ((57344 & i) == 0) {
                    c6655pl22 = c6655pl2;
                    i7 |= to.g(c6655pl22) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i7 |= 196608;
                    } else if ((458752 & i) == 0) {
                        zk2 = zk;
                        i7 |= to.g(zk2) ? 131072 : 65536;
                        if ((374491 & i7) == 74898 || !to.F()) {
                            C9113zb1 c9113zb1 = C9113zb1.b;
                            boolean z7 = i8 != 0 ? false : z3;
                            boolean z8 = i4 != 0 ? false : z4;
                            C6655pl2 c6655pl24 = i5 != 0 ? AbstractC0547Fg0.J : c6655pl22;
                            zk3 = i6 != 0 ? null : zk2;
                            if (str != null || AbstractC2396Xa2.p(str)) {
                                ZK zk5 = zk3;
                                v = to.v();
                                if (v != null) {
                                    v.d = new C5403kl0(str, c9113zb1, z7, z8, c6655pl24, zk5, i, i2, 0);
                                    return;
                                }
                                return;
                            }
                            AbstractC2020Tk2.b(str, d.d(c9113zb1, 1.0f), zk3 != null ? zk3.a : z7 ? C0651Gg0.z : z8 ? C0651Gg0.i : C0651Gg0.j, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, c6655pl24, to, i7 & 14, (i7 << 6) & 3670016, 65016);
                            z5 = z7;
                            z6 = z8;
                            c6655pl23 = c6655pl24;
                            interfaceC0216Cb12 = c9113zb1;
                            zk4 = zk3;
                        } else {
                            to.V();
                            interfaceC0216Cb12 = interfaceC0216Cb1;
                            z5 = z3;
                            z6 = z4;
                            c6655pl23 = c6655pl22;
                            zk4 = zk2;
                        }
                        C5276kF1 v2 = to.v();
                        if (v2 != null) {
                            v2.d = new C5403kl0(str, interfaceC0216Cb12, z5, z6, c6655pl23, zk4, i, i2, 1);
                            return;
                        }
                        return;
                    }
                    zk2 = zk;
                    if ((374491 & i7) == 74898) {
                    }
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    if (i8 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    if (str != null) {
                    }
                    ZK zk52 = zk3;
                    v = to.v();
                    if (v != null) {
                    }
                }
                c6655pl22 = c6655pl2;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                zk2 = zk;
                if ((374491 & i7) == 74898) {
                }
                C9113zb1 c9113zb122 = C9113zb1.b;
                if (i8 != 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                if (str != null) {
                }
                ZK zk522 = zk3;
                v = to.v();
                if (v != null) {
                }
            }
            z4 = z2;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            c6655pl22 = c6655pl2;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            zk2 = zk;
            if ((374491 & i7) == 74898) {
            }
            C9113zb1 c9113zb1222 = C9113zb1.b;
            if (i8 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            if (str != null) {
            }
            ZK zk5222 = zk3;
            v = to.v();
            if (v != null) {
            }
        }
        z3 = z;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        z4 = z2;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        c6655pl22 = c6655pl2;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        zk2 = zk;
        if ((374491 & i7) == 74898) {
        }
        C9113zb1 c9113zb12222 = C9113zb1.b;
        if (i8 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        if (str != null) {
        }
        ZK zk52222 = zk3;
        v = to.v();
        if (v != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void i(C1854Rv0 c1854Rv0, String str, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, C1914Sk0 c1914Sk0, long j, TO to, int i, int i2) {
        int i3;
        C1914Sk0 c1914Sk02;
        long j2;
        C1914Sk0 c1914Sk03;
        int i4;
        long j3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        C1914Sk0 c1914Sk04;
        long j4;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        C5276kF1 v;
        int i5;
        to.d0(-1245328193);
        if ((i & 14) == 0) {
            i3 = (to.g(c1854Rv0) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(str) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.g(str2) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        int i6 = i3 | 24576;
        int i7 = i2 & 32;
        if (i7 != 0) {
            i6 = 221184 | i3;
        } else if ((458752 & i) == 0) {
            c1914Sk02 = c1914Sk0;
            i6 |= to.g(c1914Sk02) ? 131072 : 65536;
            if ((3670016 & i) != 0) {
                if ((i2 & 64) == 0) {
                    j2 = j;
                    if (to.f(j2)) {
                        i5 = 1048576;
                        i6 |= i5;
                    }
                } else {
                    j2 = j;
                }
                i5 = 524288;
                i6 |= i5;
            } else {
                j2 = j;
            }
            if ((2995931 & i6) == 599186 || !to.F()) {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    if (i7 != 0) {
                        c1914Sk02 = AbstractC2018Tk0.q;
                    }
                    if ((i2 & 64) == 0) {
                        c1914Sk03 = c1914Sk02;
                        i4 = i6 & (-3670017);
                        j3 = C0651Gg0.j;
                    } else {
                        c1914Sk03 = c1914Sk02;
                        i4 = i6;
                        j3 = j2;
                    }
                    interfaceC0216Cb12 = c9113zb1;
                } else {
                    to.V();
                    if ((i2 & 64) != 0) {
                        i6 &= -3670017;
                    }
                    interfaceC0216Cb12 = interfaceC0216Cb1;
                    c1914Sk03 = c1914Sk02;
                    i4 = i6;
                    j3 = j2;
                }
                to.s();
                float f = 16;
                float f2 = 12;
                AbstractC8582xT2.e(interfaceC0439Ef0, c1914Sk03, d.h(d.d(interfaceC0216Cb12, 1.0f), AbstractC0443Eg0.m1, 0.0f, 2), false, false, null, null, new C9169zp1(f, f2, f, f2), AbstractC1416Np2.o(248426201, to, new C5653ll0(c1854Rv0, str, str2, j3)), to, ((i4 >> 9) & 14) | 113246208 | ((i4 >> 12) & 112), 120);
                c1914Sk04 = c1914Sk03;
                j4 = j3;
                interfaceC0216Cb13 = interfaceC0216Cb12;
            } else {
                to.V();
                j4 = j2;
                interfaceC0216Cb13 = interfaceC0216Cb1;
                c1914Sk04 = c1914Sk02;
            }
            v = to.v();
            if (v == null) {
                v.d = new C5903ml0(c1854Rv0, str, str2, interfaceC0439Ef0, interfaceC0216Cb13, c1914Sk04, j4, i, i2);
                return;
            }
            return;
        }
        c1914Sk02 = c1914Sk0;
        if ((3670016 & i) != 0) {
        }
        if ((2995931 & i6) == 599186) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        if (i7 != 0) {
        }
        if ((i2 & 64) == 0) {
        }
        interfaceC0216Cb12 = c9113zb12;
        to.s();
        float f3 = 16;
        float f22 = 12;
        AbstractC8582xT2.e(interfaceC0439Ef0, c1914Sk03, d.h(d.d(interfaceC0216Cb12, 1.0f), AbstractC0443Eg0.m1, 0.0f, 2), false, false, null, null, new C9169zp1(f3, f22, f3, f22), AbstractC1416Np2.o(248426201, to, new C5653ll0(c1854Rv0, str, str2, j3)), to, ((i4 >> 9) & 14) | 113246208 | ((i4 >> 12) & 112), 120);
        c1914Sk04 = c1914Sk03;
        j4 = j3;
        interfaceC0216Cb13 = interfaceC0216Cb12;
        v = to.v();
        if (v == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x012d, code lost:
    
        if (defpackage.TX2.b(r50.Q(), java.lang.Integer.valueOf(r8)) == false) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void j(String str, String str2, long j, boolean z, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0959Jf0 interfaceC0959Jf0, TO to, int i, int i2) {
        int i3;
        InterfaceC0959Jf0 interfaceC0959Jf02;
        boolean z2;
        C0995Jo0 c0995Jo0;
        C0995Jo0 c0995Jo02;
        C6060nO c6060nO;
        C9113zb1 c9113zb1;
        boolean z3;
        InterfaceC0959Jf0 interfaceC0959Jf03;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(1981127526);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i3 |= to.f(j) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i3 |= to.h(z) ? 2048 : 1024;
        }
        int i4 = i3 | 24576;
        if ((458752 & i) == 0) {
            i4 |= to.i(interfaceC1063Kf0) ? 131072 : 65536;
        }
        int i5 = i2 & 64;
        if (i5 != 0) {
            i4 |= 1572864;
        } else if ((3670016 & i) == 0) {
            interfaceC0959Jf02 = interfaceC0959Jf0;
            i4 |= to.i(interfaceC0959Jf02) ? 1048576 : 524288;
            if ((2995931 & i4) == 599186 || !to.F()) {
                C9113zb1 c9113zb12 = C9113zb1.b;
                InterfaceC0959Jf0 interfaceC0959Jf04 = i5 == 0 ? null : interfaceC0959Jf02;
                C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.t1);
                int i6 = i4;
                float f = 10;
                InterfaceC0216Cb1 n = a.n(BX2.c(!z ? AbstractC0443Eg0.u1 : 1, !z ? C0651Gg0.q : C0651Gg0.g, androidx.compose.foundation.a.b(d.d(c9113zb12, 1.0f), C0651Gg0.b, b), b), f, 8);
                C2553Yo c2553Yo = C7363sb1.Y;
                C8803yM1 b2 = AbstractC8553xM1.b(AbstractC3385ci.g(f), c2553Yo, to, 54);
                int i7 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, n);
                KO.f.getClass();
                C0995Jo0 c0995Jo03 = JO.b;
                z2 = to.a instanceof InterfaceC1693Qh;
                if (z2) {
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
                YQ2.c(to, c6060nO2, b2);
                C6060nO c6060nO3 = JO.e;
                YQ2.c(to, c6060nO3, n2);
                C6060nO c6060nO4 = JO.g;
                if (to.O) {
                    c0995Jo0 = c0995Jo03;
                } else {
                    c0995Jo0 = c0995Jo03;
                }
                AbstractC4244g8.n(i7, to, i7, c6060nO4);
                C6060nO c6060nO5 = JO.d;
                YQ2.c(to, c6060nO5, h);
                AM1 am1 = AM1.a;
                int i8 = i6 >> 3;
                C0995Jo0 c0995Jo04 = c0995Jo0;
                InterfaceC0959Jf0 interfaceC0959Jf05 = interfaceC0959Jf04;
                AbstractC4331gT2.b(str, j, z ? C0651Gg0.q : C0651Gg0.h, EnumC1290Mk0.R, null, null, to, (i6 & 14) | 3072 | (i8 & 112), 48);
                InterfaceC0216Cb1 a = am1.a(true);
                C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.g(2), C7363sb1.a0, to, 6);
                int i9 = to.P;
                InterfaceC3431ct1 n3 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, a);
                if (!z2) {
                    AbstractC7216s03.c();
                    throw null;
                }
                to.f0();
                if (to.O) {
                    c0995Jo02 = c0995Jo04;
                    to.m(c0995Jo02);
                } else {
                    c0995Jo02 = c0995Jo04;
                    to.o0();
                }
                YQ2.c(to, c6060nO2, a2);
                YQ2.c(to, c6060nO3, n3);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                    c6060nO = c6060nO4;
                    AbstractC4244g8.n(i9, to, i9, c6060nO);
                } else {
                    c6060nO = c6060nO4;
                }
                YQ2.c(to, c6060nO5, h2);
                C0995Jo0 c0995Jo05 = c0995Jo02;
                C6060nO c6060nO6 = c6060nO;
                AbstractC2020Tk2.b(str2, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0547Fg0.r, to, i8 & 14, 1575984, 55290);
                to.b0(-851882680);
                if (interfaceC1063Kf0 != null) {
                    int i10 = ((i6 >> 6) & 7168) | 432;
                    C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(6), c2553Yo, to, 54);
                    int i11 = to.P;
                    InterfaceC3431ct1 n4 = to.n();
                    c9113zb1 = c9113zb12;
                    InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
                    if (!z2) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to.f0();
                    if (to.O) {
                        to.m(c0995Jo05);
                    } else {
                        to.o0();
                    }
                    YQ2.c(to, c6060nO2, b3);
                    YQ2.c(to, c6060nO3, n4);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i11))) {
                        AbstractC4244g8.n(i11, to, i11, c6060nO6);
                    }
                    YQ2.c(to, c6060nO5, h3);
                    interfaceC1063Kf0.i(am1, to, Integer.valueOf(((i10 >> 6) & 112) | 6));
                    z3 = true;
                    to.r(true);
                } else {
                    c9113zb1 = c9113zb12;
                    z3 = true;
                }
                to.r(false);
                to.r(z3);
                to.b0(1908392522);
                if (interfaceC0959Jf05 != null) {
                    interfaceC0959Jf05.j(to, Integer.valueOf((i6 >> 18) & 14));
                }
                to.r(false);
                to.r(true);
                interfaceC0959Jf03 = interfaceC0959Jf05;
                interfaceC0216Cb12 = c9113zb1;
            } else {
                to.V();
                interfaceC0216Cb12 = interfaceC0216Cb1;
                interfaceC0959Jf03 = interfaceC0959Jf02;
            }
            C5276kF1 v = to.v();
            if (v != null) {
                v.d = new C6153nl0(str, str2, j, z, interfaceC0216Cb12, interfaceC1063Kf0, interfaceC0959Jf03, i, i2);
                return;
            }
            return;
        }
        interfaceC0959Jf02 = interfaceC0959Jf0;
        if ((2995931 & i4) == 599186) {
        }
        C9113zb1 c9113zb122 = C9113zb1.b;
        if (i5 == 0) {
        }
        C6054nM1 b4 = AbstractC6304oM1.b(AbstractC0443Eg0.t1);
        int i62 = i4;
        float f2 = 10;
        InterfaceC0216Cb1 n5 = a.n(BX2.c(!z ? AbstractC0443Eg0.u1 : 1, !z ? C0651Gg0.q : C0651Gg0.g, androidx.compose.foundation.a.b(d.d(c9113zb122, 1.0f), C0651Gg0.b, b4), b4), f2, 8);
        C2553Yo c2553Yo2 = C7363sb1.Y;
        C8803yM1 b22 = AbstractC8553xM1.b(AbstractC3385ci.g(f2), c2553Yo2, to, 54);
        int i72 = to.P;
        InterfaceC3431ct1 n22 = to.n();
        InterfaceC0216Cb1 h4 = CP0.h(to, n5);
        KO.f.getClass();
        C0995Jo0 c0995Jo032 = JO.b;
        z2 = to.a instanceof InterfaceC1693Qh;
        if (z2) {
        }
    }

    public static final void k(float f, int i, int i2, long j, TO to, InterfaceC0216Cb1 interfaceC0216Cb1) {
        int i3;
        long j2;
        long j3;
        int i4;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        long j4;
        int i5;
        to.d0(2116209);
        if ((i & 14) == 0) {
            i3 = (to.d(f) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i3 | 48;
        if ((i & 896) == 0) {
            if ((i2 & 4) == 0) {
                j2 = j;
                if (to.f(j2)) {
                    i5 = MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE;
                    i6 |= i5;
                }
            } else {
                j2 = j;
            }
            i5 = 128;
            i6 |= i5;
        } else {
            j2 = j;
        }
        if ((i6 & 731) == 146 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
            j4 = j2;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                C9113zb1 c9113zb1 = C9113zb1.b;
                if ((i2 & 4) != 0) {
                    j2 = C0651Gg0.q;
                    i6 &= -897;
                }
                j3 = j2;
                i4 = i6;
                interfaceC0216Cb12 = c9113zb1;
            } else {
                to.V();
                if ((i2 & 4) != 0) {
                    i6 &= -897;
                }
                j3 = j2;
                i4 = i6;
                interfaceC0216Cb12 = interfaceC0216Cb1;
            }
            to.s();
            to.b0(-2005645184);
            boolean z = (i4 & 14) == 4;
            Object Q = to.Q();
            if (z || Q == OO.a) {
                Q = new C6403ol0(f, 0);
                to.l0(Q);
            }
            InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) Q;
            to.r(false);
            InterfaceC0216Cb1 d = d.d(interfaceC0216Cb12, 1.0f);
            float f2 = AbstractC0443Eg0.z1;
            AbstractC7517tD1.b(interfaceC0439Ef0, LZ2.f(d.f(d, f2), AbstractC6304oM1.b(f2 / 2)), j3, C0651Gg0.c, 0, 0.0f, null, to, i4 & 896, 112);
            j4 = j3;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new JY(f, interfaceC0216Cb12, j4, i, i2);
        }
    }

    public static final void l(int i, TO to, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, String str, String str2) {
        int i2;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-1381147890);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2 | 3072;
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.q);
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(LZ2.f(d.d(c9113zb1, 1.0f), b), C0651Gg0.b, PO2.a);
            float f = AbstractC0443Eg0.r;
            long j = C0651Gg0.q;
            float f2 = 12;
            InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.e(BX2.c(f, j, b2, b), false, null, new JL1(0), interfaceC0439Ef0, 3), 14, f2);
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(f2), C7363sb1.Y, to, 54);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, n);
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
            YQ2.c(to, c6060nO, b3);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n2);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            InterfaceC0216Cb1 b4 = androidx.compose.foundation.a.b(d.l(c9113zb1, AbstractC0443Eg0.x1), j, AbstractC6304oM1.a);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i5 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, b4);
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
            YQ2.c(to, c6060nO, e);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            L62 l62 = C7402sl0.a;
            AbstractC0699Gs0.a((C1854Rv0) C7402sl0.c.getValue(), null, d.l(c9113zb1, AbstractC0443Eg0.y1), C0651Gg0.s, to, 432, 0);
            to.r(true);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(2), C7363sb1.a0, to, 6);
            int i6 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, layoutWeightElement);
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
            YQ2.c(to, c6060nO, a);
            YQ2.c(to, c6060nO2, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            AbstractC2020Tk2.b(str, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.t, to, i3 & 14, 1572864, 65530);
            to.b0(178616668);
            if (str2 != null && !AbstractC2396Xa2.p(str2)) {
                AbstractC2020Tk2.b(str2, null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.M, to, (i3 >> 3) & 14, 1572864, 65530);
            }
            AbstractC8232w42.k(to, false, true, true);
            interfaceC0216Cb12 = c9113zb1;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6653pl0(str, str2, interfaceC0439Ef0, interfaceC0216Cb12, i);
        }
    }

    public static final void m(boolean z, long j, InterfaceC0216Cb1 interfaceC0216Cb1, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(1595484109);
        if ((i & 14) == 0) {
            i2 = (to.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.f(j) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(c5802mM) ? 2048 : 1024;
        }
        if ((i2 & 5851) == 1170 && to.F()) {
            to.V();
        } else {
            C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.t1);
            InterfaceC0216Cb1 b2 = androidx.compose.foundation.a.b(interfaceC0216Cb1, C0651Gg0.b, b);
            InterfaceC0216Cb1 interfaceC0216Cb12 = C9113zb1.b;
            if (z) {
                interfaceC0216Cb12 = androidx.compose.foundation.a.b(interfaceC0216Cb12, ZK.b(0.22f, j), b);
            }
            InterfaceC0216Cb1 n = a.n(BX2.c(z ? AbstractC0443Eg0.u1 : 1, z ? j : C0651Gg0.g, b2.k(interfaceC0216Cb12), b), 6, 8);
            int i3 = (i2 & 7168) | 432;
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(2), C7363sb1.b0, to, 54);
            int i4 = to.P;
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
            YQ2.c(to, JO.f, a);
            YQ2.c(to, JO.e, n2);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            c5802mM.i(C7797uL.a, to, Integer.valueOf(((i3 >> 6) & 112) | 6));
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6903ql0(z, j, interfaceC0216Cb1, c5802mM, i);
        }
    }

    public static final void n(long j, InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        int i2;
        to.d0(-528595490);
        if ((i & 14) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (((i2 | 48) & 91) == 18 && to.F()) {
            to.V();
        } else {
            interfaceC0216Cb1 = C9113zb1.b;
            InterfaceC0216Cb1 l = d.l(interfaceC0216Cb1, AbstractC0443Eg0.v1);
            C6054nM1 c6054nM1 = AbstractC6304oM1.a;
            AbstractC5426kr.a(BX2.c(1, C0651Gg0.B, androidx.compose.foundation.a.b(l, j, c6054nM1), c6054nM1), to, 0);
        }
        InterfaceC0216Cb1 interfaceC0216Cb12 = interfaceC0216Cb1;
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7152rl0(j, interfaceC0216Cb12, i, 0);
        }
    }

    public static final void o(InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        to.d0(-925465371);
        if (((i | 6) & 11) == 2 && to.F()) {
            to.V();
        } else {
            interfaceC0216Cb1 = C9113zb1.b;
            AbstractC7517tD1.a(d.l(interfaceC0216Cb1, 18), C0651Gg0.q, 2, C0651Gg0.g, 0, to, 384, 16);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5175jr(interfaceC0216Cb1, i, 1);
        }
    }

    public static final void p(InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i) {
        InterfaceC0216Cb1 interfaceC0216Cb12;
        to.d0(-1027458976);
        if (((i | 6) & 11) == 2 && to.F()) {
            to.V();
            interfaceC0216Cb12 = interfaceC0216Cb1;
        } else {
            interfaceC0216Cb12 = C9113zb1.b;
            InterfaceC0216Cb1 o = a.o(d.d(interfaceC0216Cb12, 1.0f), 0.0f, 24, 1);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i2 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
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
            YQ2.c(to, JO.e, n);
            C6060nO c6060nO = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC7517tD1.a(null, C0651Gg0.q, 0.0f, C0651Gg0.g, 0, to, 0, 21);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5175jr(interfaceC0216Cb12, i, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, C1854Rv0 c1854Rv0, boolean z, TO to, int i, int i2) {
        int i3;
        C1854Rv0 c1854Rv02;
        boolean z2;
        C1854Rv0 c1854Rv03;
        boolean z3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        boolean z4;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        C1854Rv0 c1854Rv04;
        C5276kF1 v;
        int i4;
        int i5 = 1;
        to.d0(-1831110088);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i6 = i3 | 384;
        if ((i & 7168) == 0) {
            if ((i2 & 8) == 0) {
                c1854Rv02 = c1854Rv0;
                if (to.g(c1854Rv02)) {
                    i4 = 2048;
                    i6 |= i4;
                }
            } else {
                c1854Rv02 = c1854Rv0;
            }
            i4 = 1024;
            i6 |= i4;
        } else {
            c1854Rv02 = c1854Rv0;
        }
        int i7 = i2 & 16;
        if (i7 != 0) {
            i6 |= 24576;
        } else if ((57344 & i) == 0) {
            z2 = z;
            i6 |= to.h(z2) ? 16384 : 8192;
            if ((46811 & i6) == 9362 || !to.F()) {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    if ((i2 & 8) != 0) {
                        L62 l62 = C7402sl0.a;
                        c1854Rv02 = (C1854Rv0) C7402sl0.c.getValue();
                        i6 &= -7169;
                    }
                    if (i7 == 0) {
                        z3 = true;
                        c1854Rv03 = c1854Rv02;
                    } else {
                        c1854Rv03 = c1854Rv02;
                        z3 = z2;
                    }
                    interfaceC0216Cb12 = c9113zb1;
                } else {
                    to.V();
                    if ((i2 & 8) != 0) {
                        i6 &= -7169;
                    }
                    interfaceC0216Cb12 = interfaceC0216Cb1;
                    c1854Rv03 = c1854Rv02;
                    z3 = z2;
                }
                to.s();
                float f = 16;
                float f2 = 8;
                int i8 = i6 >> 3;
                AbstractC8582xT2.e(interfaceC0439Ef0, AbstractC2018Tk0.a, d.h(d.d(interfaceC0216Cb12, 1.0f), AbstractC0443Eg0.H, 0.0f, 2), z3, false, null, null, new C9169zp1(f, f2, f, f2), AbstractC1416Np2.o(528649938, to, new C4401gl0(i5, c1854Rv03, str)), to, (i8 & 14) | 113246256 | (i8 & 7168), 112);
                z4 = z3;
                interfaceC0216Cb13 = interfaceC0216Cb12;
                c1854Rv04 = c1854Rv03;
            } else {
                to.V();
                interfaceC0216Cb13 = interfaceC0216Cb1;
                c1854Rv04 = c1854Rv02;
                z4 = z2;
            }
            v = to.v();
            if (v == null) {
                v.d = new C8381wg(str, interfaceC0439Ef0, interfaceC0216Cb13, c1854Rv04, z4, i, i2);
                return;
            }
            return;
        }
        z2 = z;
        if ((46811 & i6) == 9362) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        C9113zb1 c9113zb12 = C9113zb1.b;
        if ((i2 & 8) != 0) {
        }
        if (i7 == 0) {
        }
        interfaceC0216Cb12 = c9113zb12;
        to.s();
        float f3 = 16;
        float f22 = 8;
        int i82 = i6 >> 3;
        AbstractC8582xT2.e(interfaceC0439Ef0, AbstractC2018Tk0.a, d.h(d.d(interfaceC0216Cb12, 1.0f), AbstractC0443Eg0.H, 0.0f, 2), z3, false, null, null, new C9169zp1(f3, f22, f3, f22), AbstractC1416Np2.o(528649938, to, new C4401gl0(i5, c1854Rv03, str)), to, (i82 & 14) | 113246256 | (i82 & 7168), 112);
        z4 = z3;
        interfaceC0216Cb13 = interfaceC0216Cb12;
        c1854Rv04 = c1854Rv03;
        v = to.v();
        if (v == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void r(String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, C1854Rv0 c1854Rv0, C1914Sk0 c1914Sk0, boolean z, TO to, int i, int i2) {
        int i3;
        InterfaceC0216Cb1 interfaceC0216Cb12;
        int i4;
        C1854Rv0 c1854Rv02;
        int i5;
        C1914Sk0 c1914Sk02;
        int i6;
        boolean z2;
        C1914Sk0 c1914Sk03;
        boolean z3;
        InterfaceC0216Cb1 interfaceC0216Cb13;
        C1854Rv0 c1854Rv03;
        C5276kF1 v;
        to.d0(-1093872469);
        if ((i & 14) == 0) {
            i3 = (to.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 != 0) {
            i3 |= 384;
        } else if ((i & 896) == 0) {
            interfaceC0216Cb12 = interfaceC0216Cb1;
            i3 |= to.g(interfaceC0216Cb12) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
            i4 = i2 & 8;
            if (i4 == 0) {
                i3 |= 3072;
            } else if ((i & 7168) == 0) {
                c1854Rv02 = c1854Rv0;
                i3 |= to.g(c1854Rv02) ? 2048 : 1024;
                i5 = i2 & 16;
                if (i5 != 0) {
                    i3 |= 24576;
                } else if ((57344 & i) == 0) {
                    c1914Sk02 = c1914Sk0;
                    i3 |= to.g(c1914Sk02) ? 16384 : 8192;
                    i6 = i2 & 32;
                    if (i6 == 0) {
                        i3 |= 196608;
                    } else if ((458752 & i) == 0) {
                        z2 = z;
                        i3 |= to.h(z2) ? 131072 : 65536;
                        if ((374491 & i3) == 74898 || !to.F()) {
                            InterfaceC0216Cb1 interfaceC0216Cb14 = i7 != 0 ? C9113zb1.b : interfaceC0216Cb12;
                            C1854Rv0 c1854Rv04 = i4 != 0 ? null : c1854Rv02;
                            C1914Sk0 c1914Sk04 = i5 != 0 ? AbstractC2018Tk0.q : c1914Sk02;
                            boolean z4 = i6 != 0 ? true : z2;
                            float f = 14;
                            float f2 = 8;
                            AbstractC8582xT2.e(interfaceC0439Ef0, c1914Sk04, d.h(d.d(interfaceC0216Cb14, 1.0f), AbstractC0443Eg0.i1, 0.0f, 2), z4, false, null, null, new C9169zp1(f, f2, f, f2), AbstractC1416Np2.o(1823574609, to, new C4401gl0(2, c1854Rv04, str)), to, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                            c1914Sk03 = c1914Sk04;
                            z3 = z4;
                            interfaceC0216Cb13 = interfaceC0216Cb14;
                            c1854Rv03 = c1854Rv04;
                        } else {
                            to.V();
                            interfaceC0216Cb13 = interfaceC0216Cb12;
                            c1854Rv03 = c1854Rv02;
                            c1914Sk03 = c1914Sk02;
                            z3 = z2;
                        }
                        v = to.v();
                        if (v != null) {
                            v.d = new C4368gd(str, interfaceC0439Ef0, interfaceC0216Cb13, c1854Rv03, c1914Sk03, z3, i, i2);
                            return;
                        }
                        return;
                    }
                    z2 = z;
                    if ((374491 & i3) == 74898) {
                    }
                    if (i7 != 0) {
                    }
                    if (i4 != 0) {
                    }
                    if (i5 != 0) {
                    }
                    if (i6 != 0) {
                    }
                    float f3 = 14;
                    float f22 = 8;
                    AbstractC8582xT2.e(interfaceC0439Ef0, c1914Sk04, d.h(d.d(interfaceC0216Cb14, 1.0f), AbstractC0443Eg0.i1, 0.0f, 2), z4, false, null, null, new C9169zp1(f3, f22, f3, f22), AbstractC1416Np2.o(1823574609, to, new C4401gl0(2, c1854Rv04, str)), to, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                    c1914Sk03 = c1914Sk04;
                    z3 = z4;
                    interfaceC0216Cb13 = interfaceC0216Cb14;
                    c1854Rv03 = c1854Rv04;
                    v = to.v();
                    if (v != null) {
                    }
                }
                c1914Sk02 = c1914Sk0;
                i6 = i2 & 32;
                if (i6 == 0) {
                }
                z2 = z;
                if ((374491 & i3) == 74898) {
                }
                if (i7 != 0) {
                }
                if (i4 != 0) {
                }
                if (i5 != 0) {
                }
                if (i6 != 0) {
                }
                float f32 = 14;
                float f222 = 8;
                AbstractC8582xT2.e(interfaceC0439Ef0, c1914Sk04, d.h(d.d(interfaceC0216Cb14, 1.0f), AbstractC0443Eg0.i1, 0.0f, 2), z4, false, null, null, new C9169zp1(f32, f222, f32, f222), AbstractC1416Np2.o(1823574609, to, new C4401gl0(2, c1854Rv04, str)), to, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
                c1914Sk03 = c1914Sk04;
                z3 = z4;
                interfaceC0216Cb13 = interfaceC0216Cb14;
                c1854Rv03 = c1854Rv04;
                v = to.v();
                if (v != null) {
                }
            }
            c1854Rv02 = c1854Rv0;
            i5 = i2 & 16;
            if (i5 != 0) {
            }
            c1914Sk02 = c1914Sk0;
            i6 = i2 & 32;
            if (i6 == 0) {
            }
            z2 = z;
            if ((374491 & i3) == 74898) {
            }
            if (i7 != 0) {
            }
            if (i4 != 0) {
            }
            if (i5 != 0) {
            }
            if (i6 != 0) {
            }
            float f322 = 14;
            float f2222 = 8;
            AbstractC8582xT2.e(interfaceC0439Ef0, c1914Sk04, d.h(d.d(interfaceC0216Cb14, 1.0f), AbstractC0443Eg0.i1, 0.0f, 2), z4, false, null, null, new C9169zp1(f322, f2222, f322, f2222), AbstractC1416Np2.o(1823574609, to, new C4401gl0(2, c1854Rv04, str)), to, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
            c1914Sk03 = c1914Sk04;
            z3 = z4;
            interfaceC0216Cb13 = interfaceC0216Cb14;
            c1854Rv03 = c1854Rv04;
            v = to.v();
            if (v != null) {
            }
        }
        interfaceC0216Cb12 = interfaceC0216Cb1;
        i4 = i2 & 8;
        if (i4 == 0) {
        }
        c1854Rv02 = c1854Rv0;
        i5 = i2 & 16;
        if (i5 != 0) {
        }
        c1914Sk02 = c1914Sk0;
        i6 = i2 & 32;
        if (i6 == 0) {
        }
        z2 = z;
        if ((374491 & i3) == 74898) {
        }
        if (i7 != 0) {
        }
        if (i4 != 0) {
        }
        if (i5 != 0) {
        }
        if (i6 != 0) {
        }
        float f3222 = 14;
        float f22222 = 8;
        AbstractC8582xT2.e(interfaceC0439Ef0, c1914Sk04, d.h(d.d(interfaceC0216Cb14, 1.0f), AbstractC0443Eg0.i1, 0.0f, 2), z4, false, null, null, new C9169zp1(f3222, f22222, f3222, f22222), AbstractC1416Np2.o(1823574609, to, new C4401gl0(2, c1854Rv04, str)), to, (14 & (i3 >> 3)) | 113246208 | ((i3 >> 9) & 112) | ((i3 >> 6) & 7168), 112);
        c1914Sk03 = c1914Sk04;
        z3 = z4;
        interfaceC0216Cb13 = interfaceC0216Cb14;
        c1854Rv03 = c1854Rv04;
        v = to.v();
        if (v != null) {
        }
    }

    public static final AbstractC7869ud s(AbstractC7869ud abstractC7869ud) {
        AbstractC7869ud c = abstractC7869ud.c();
        int b = c.b();
        for (int i = 0; i < b; i++) {
            c.e(abstractC7869ud.a(i), i);
        }
        return c;
    }

    public static final WA1 t(View view) {
        WA1 wa1 = (WA1) view.getTag(R.id.pooling_container_listener_holder_tag);
        if (wa1 != null) {
            return wa1;
        }
        WA1 wa12 = new WA1();
        view.setTag(R.id.pooling_container_listener_holder_tag, wa12);
        return wa12;
    }
}
