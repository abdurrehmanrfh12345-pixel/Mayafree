package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;

/* renamed from: iV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4839iV0 {
    public static final Set a = AbstractC7835uU1.h("home", "scanner", "yaadein", "chat");

    public static final void a(IW1 iw1, C4536hI0 c4536hI0, C7450sx0 c7450sx0, TO to, int i) {
        to.d0(674454876);
        AbstractC2734a61.a(AbstractC1416Np2.o(1657327802, to, new L7(c4536hI0, iw1, c7450sx0, 7)), to, 6);
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0(iw1, c4536hI0, c7450sx0, i, 0);
        }
    }

    public static final void b(int i, TO to) {
        to.d0(-1359815217);
        if (i == 0 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 n = a.n(d.d(c9113zb1, 1.0f), X51.e, X51.f);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to, 48);
            int i2 = to.P;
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
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n2);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            AbstractC1519Op1 d = NQ2.d(R.drawable.maya_logo, to);
            InterfaceC0216Cb1 l = d.l(c9113zb1, 44);
            float f = X51.c;
            AbstractC4088fV2.a(d, null, LZ2.f(l, AbstractC6304oM1.b(f)), null, null, 0.0f, null, to, 56, 120);
            AbstractC8216w03.a(to, d.p(c9113zb1, f));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, layoutWeightElement);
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
            YQ2.c(to, c6060nO, a2);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            String g = p13.g(R.string.shell_app_brand_maya, to);
            C6655pl2 z2 = C1779Rc1.z();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(g, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, z2, to, 0, 0, 65530);
            String g2 = p13.g(R.string.shell_app_by_hunter, to);
            C6655pl2 I = C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f);
            c1589Ph.a();
            AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, I, to, 0, 0, 65530);
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C7211s(i, 27);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c(String str, C1854Rv0 c1854Rv0, boolean z, boolean z2, long j, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i, int i2) {
        int i3;
        boolean z3;
        long j2;
        BV a2;
        Y51 d;
        BV bv;
        InterfaceC0216Cb1 b;
        long j3;
        boolean z4;
        C5276kF1 v;
        int i4;
        to.d0(1248902471);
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
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 7168) == 0) {
            z3 = z2;
            i3 |= to.h(z3) ? 2048 : 1024;
            if ((57344 & i) != 0) {
                if ((i2 & 16) == 0) {
                    j2 = j;
                    if (to.f(j2)) {
                        i4 = 16384;
                        i3 |= i4;
                    }
                } else {
                    j2 = j;
                }
                i4 = 8192;
                i3 |= i4;
            } else {
                j2 = j;
            }
            if ((458752 & i) == 0) {
                i3 |= to.i(interfaceC0439Ef0) ? 131072 : 65536;
            }
            if ((i3 & 374491) == 74898 || !to.F()) {
                to.X();
                if ((i & 1) != 0 || to.D()) {
                    if (i5 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        C1589Ph.a.a();
                        i3 &= -57345;
                        j2 = C1589Ph.c().k;
                    }
                } else {
                    to.V();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                }
                boolean z5 = z3;
                to.s();
                C5802mM c5802mM = !z5 ? AbstractC7055rN.C : null;
                if (JZ2.i()) {
                    to.b0(1979387204);
                    int i6 = AbstractC6880qf1.a;
                    long b2 = ZK.b(0.12f, j2);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    long j4 = C1589Ph.c().p;
                    c1589Ph.a();
                    a2 = AbstractC6880qf1.a(b2, ZK.g, j2, C1589Ph.c().q, j2, j4, to, 192);
                    to.r(false);
                } else {
                    to.b0(1978778178);
                    int i7 = AbstractC6880qf1.a;
                    long j5 = ZK.g;
                    EnumC6528pG enumC6528pG = EnumC6528pG.R;
                    a2 = AbstractC6880qf1.a(j5, j5, enumC6528pG.a().d, AbstractC2772aG.a(), enumC6528pG.a().d, AbstractC2772aG.d(), to, 192);
                    to.r(false);
                }
                BV bv2 = a2;
                InterfaceC0216Cb1 n = a.n(C9113zb1.b, X51.c, 3);
                C1589Ph c1589Ph2 = C1589Ph.a;
                d = C1589Ph.d();
                O31 c = C1589Ph.c();
                int i8 = AbstractC5252k91.a;
                if (d != Y51.S) {
                    bv = bv2;
                    b = n;
                } else if (d == Y51.U) {
                    b = JZ2.g(n, z ? EnumC6528pG.R : EnumC6528pG.Q, 20);
                    bv = bv2;
                } else {
                    c1589Ph2.a();
                    float f = ((LZ) BU2.g(new LZ(C1589Ph.b().O * 26), new LZ(14))).N;
                    C6054nM1 b3 = AbstractC6304oM1.b(f);
                    bv = bv2;
                    long j6 = c.i;
                    if (z) {
                        float f2 = c.t ? 0.14f : 0.22f;
                        j6 = AbstractC5216k03.a(((ZK.h(j2) - ZK.h(j6)) * f2) + ZK.h(j6), ((ZK.g(j2) - ZK.g(j6)) * f2) + ZK.g(j6), ((ZK.e(j2) - ZK.e(j6)) * f2) + ZK.e(j6), 1.0f, C6048nL.c);
                    }
                    b = OS2.b(n, b3, j6, new ZK(c.j), 2, d, c, f, false);
                }
                AbstractC8629xf1.d(AbstractC1416Np2.o(958539884, to, new C4909in(str, 6)), z, interfaceC0439Ef0, b, AbstractC1416Np2.o(646578800, to, new C6930qs(c1854Rv0, 1)), c5802mM, null, bv, null, to, ((i3 >> 3) & 112) | 24582 | ((i3 >> 9) & 896));
                j3 = j2;
                z4 = z5;
            } else {
                to.V();
                z4 = z3;
                j3 = j2;
            }
            v = to.v();
            if (v == null) {
                v.d = new JC(str, c1854Rv0, z, z4, j3, interfaceC0439Ef0, i, i2);
                return;
            }
            return;
        }
        z3 = z2;
        if ((57344 & i) != 0) {
        }
        if ((458752 & i) == 0) {
        }
        if ((i3 & 374491) == 74898) {
        }
        to.X();
        if ((i & 1) != 0) {
        }
        if (i5 != 0) {
        }
        if ((i2 & 16) != 0) {
        }
        boolean z52 = z3;
        to.s();
        C5802mM c5802mM2 = !z52 ? AbstractC7055rN.C : null;
        if (JZ2.i()) {
        }
        BV bv22 = a2;
        InterfaceC0216Cb1 n2 = a.n(C9113zb1.b, X51.c, 3);
        C1589Ph c1589Ph22 = C1589Ph.a;
        d = C1589Ph.d();
        O31 c2 = C1589Ph.c();
        int i82 = AbstractC5252k91.a;
        if (d != Y51.S) {
        }
        AbstractC8629xf1.d(AbstractC1416Np2.o(958539884, to, new C4909in(str, 6)), z, interfaceC0439Ef0, b, AbstractC1416Np2.o(646578800, to, new C6930qs(c1854Rv0, 1)), c5802mM2, null, bv, null, to, ((i3 >> 3) & 112) | 24582 | ((i3 >> 9) & 896));
        j3 = j2;
        z4 = z52;
        v = to.v();
        if (v == null) {
        }
    }

    public static final void d(int i, TO to, String str) {
        int i2;
        to.d0(-780188282);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && to.F()) {
            to.V();
        } else {
            String upperCase = str.toUpperCase(Locale.ROOT);
            C6655pl2 B = C1779Rc1.B();
            C1589Ph.a.a();
            long j = C1589Ph.c().q;
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = X51.e;
            float f2 = X51.b;
            AbstractC2020Tk2.b(upperCase, a.q(c9113zb1, f + f2, X51.d, 0.0f, f2, 4), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, B, to, 0, 0, 65528);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6476p3(str, i, 7);
        }
    }

    public static final void e(long j, YT0 yt0, TO to, int i) {
        int i2;
        to.d0(1157430427);
        if ((i & 14) == 0) {
            i2 = i | (to.f(j) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(yt0) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            long f = BU2.f((j < 0 ? 600000L : j) / 1000, 0L);
            long j2 = 60;
            String format = String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(f / j2), Long.valueOf(f % j2)}, 2));
            C1589Ph.a.a();
            AbstractC3118bd2.a(a.n(d.d(C9113zb1.b, 1.0f), 12, 6), AbstractC6304oM1.b(14), ZK.b(0.12f, C1589Ph.c().k), 0L, 0.0f, 0.0f, null, AbstractC1416Np2.o(2016481462, to, new C0671Gl0(1, yt0, format)), to, 12582918, 120);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L40(i, 1, j, yt0);
        }
    }

    public static final void f(String str, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        to.d0(1717478638);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        int i3 = i2;
        if ((i3 & 91) == 18 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 m = a.m(d.c, 28);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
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
            YQ2.c(to, c6060nO, e);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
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
            YQ2.c(to, c6060nO, a2);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C1854Rv0 a3 = UZ2.a();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC0699Gs0.a(a3, null, d.l(c9113zb1, 48), C1589Ph.c().k, to, 432, 0);
            AbstractC8216w03.a(to, d.f(c9113zb1, 14));
            String h3 = p13.h(R.string.shell_app_locked_title, new Object[]{str}, to);
            c1589Ph.a();
            AbstractC2020Tk2.b(h3, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to, 0, 0, 65530);
            String h4 = IB0.h(c9113zb1, 8, to, R.string.shell_app_locked_body, to);
            c1589Ph.a();
            AbstractC2020Tk2.b(h4, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
            AbstractC8216w03.a(to, d.f(c9113zb1, 18));
            C9169zp1 c9169zp1 = AbstractC1429Nt.a;
            c1589Ph.a();
            AbstractC6028nG.c(interfaceC0439Ef0, null, false, null, AbstractC1429Nt.a(C1589Ph.c().k, 0L, 0L, 0L, to, 14), null, null, null, null, AbstractC7055rN.E, to, ((i3 >> 3) & 14) | 805306368, 494);
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C9080zT0(str, interfaceC0439Ef0, i, 0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g(String str, boolean z, ZT0 zt0, TO to, int i) {
        int i2;
        char c;
        char c2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        to.d0(-73025259);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(zt0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i8 = i2;
        if ((i8 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 m = a.m(androidx.compose.foundation.a.a(d.c, K03.d(), null, 6), 30);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i9 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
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
            YQ2.c(to, c6060nO, e);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i9))) {
                AbstractC4244g8.n(i9, to, i9, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i10 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i10))) {
                AbstractC4244g8.n(i10, to, i10, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C1854Rv0 c1854Rv0 = YS2.b;
            if (c1854Rv0 == null) {
                C1750Qv0 c1750Qv0 = new C1750Qv0("Filled.Warning", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i11 = AbstractC8936yt2.a;
                L62 l62 = new L62(ZK.b);
                C0622Fz c0622Fz = new C0622Fz(3, false);
                c0622Fz.l(1.0f, 21.0f);
                c0622Fz.i(22.0f);
                c0622Fz.j(12.0f, 2.0f);
                c0622Fz.j(1.0f, 21.0f);
                c0622Fz.e();
                c0622Fz.l(13.0f, 18.0f);
                c0622Fz.i(-2.0f);
                c0622Fz.r(-2.0f);
                c0622Fz.i(2.0f);
                c0622Fz.r(2.0f);
                c0622Fz.e();
                c0622Fz.l(13.0f, 14.0f);
                c0622Fz.i(-2.0f);
                c0622Fz.r(-4.0f);
                c0622Fz.i(2.0f);
                c0622Fz.r(4.0f);
                c0622Fz.e();
                C1750Qv0.a(c1750Qv0, c0622Fz.a, "", l62, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
                c1854Rv0 = c1750Qv0.b();
                YS2.b = c1854Rv0;
            }
            AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, 48), K03.e().k, to, 432, 0);
            AbstractC8216w03.a(to, d.f(c9113zb1, 16));
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            int ordinal = DU2.d(context).ordinal();
            if (ordinal == 0 || ordinal == 1) {
                c = 4;
                c2 = 3;
                i3 = R.string.system_offline_title_no_internet;
            } else {
                if (ordinal != 2) {
                    c2 = 3;
                    c = 4;
                    if (ordinal != 3 && ordinal != 4) {
                        throw new RuntimeException();
                    }
                } else {
                    c = 4;
                    c2 = 3;
                }
                i3 = R.string.system_offline_title_unreachable;
            }
            AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, i3, Arrays.copyOf(new Object[0], 0)), null, K03.e().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, 10));
            EnumC1274Mg0 d = DU2.d(context);
            if (str.equals("dns")) {
                i5 = 1;
            } else if (str.equals("blocked")) {
                i5 = 2;
            } else {
                if (str.equals("pin") || str.equals("tls_cert") || str.equals("portal")) {
                    i4 = 0;
                    i5 = 3;
                } else if (str.equals("http_429")) {
                    i5 = 5;
                } else {
                    i4 = 0;
                    i5 = (AbstractC2396Xa2.u(str, "http_5", false) || str.equals("not_ok")) ? 4 : 6;
                }
                if (i5 != 4) {
                    i7 = R.string.system_offline_ours;
                } else if (i5 == 5) {
                    i7 = R.string.system_offline_busy;
                } else {
                    int ordinal2 = d.ordinal();
                    if (ordinal2 == 0) {
                        i6 = 3;
                    } else if (ordinal2 == 1) {
                        i6 = 3;
                    } else if (ordinal2 != 2) {
                        i6 = 3;
                        if (ordinal2 != 3) {
                            if (ordinal2 != 4) {
                                throw new RuntimeException();
                            }
                            i7 = R.string.system_offline_blocked;
                            AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, i7, Arrays.copyOf(new Object[i4], i4)), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(i6), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
                            AbstractC8216w03.a(to, d.f(c9113zb1, 20));
                            C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                            AbstractC6028nG.c(zt0, null, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, AbstractC7055rN.L, to, ((i8 >> 6) & 14) | 805306368, 494);
                            AbstractC8216w03.a(to, d.f(c9113zb1, 12));
                            AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, !z ? R.string.system_offline_status_retrying : R.string.system_offline_status_auto, Arrays.copyOf(new Object[0], 0)), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
                            to.r(true);
                            to.r(true);
                        } else {
                            i7 = R.string.system_offline_vpn;
                            AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, i7, Arrays.copyOf(new Object[i4], i4)), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(i6), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
                            AbstractC8216w03.a(to, d.f(c9113zb1, 20));
                            C9169zp1 c9169zp12 = AbstractC1429Nt.a;
                            AbstractC6028nG.c(zt0, null, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, AbstractC7055rN.L, to, ((i8 >> 6) & 14) | 805306368, 494);
                            AbstractC8216w03.a(to, d.f(c9113zb1, 12));
                            AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, !z ? R.string.system_offline_status_retrying : R.string.system_offline_status_auto, Arrays.copyOf(new Object[0], 0)), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
                            to.r(true);
                            to.r(true);
                        }
                    } else {
                        i6 = 3;
                        int C = AbstractC8195vw.C(i5);
                        if (C != 0) {
                            if (C != 1) {
                                i7 = C != 2 ? R.string.system_offline_unknown : R.string.system_offline_intercepted;
                            }
                            i7 = R.string.system_offline_blocked;
                        } else {
                            i7 = R.string.system_offline_dns;
                        }
                        AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, i7, Arrays.copyOf(new Object[i4], i4)), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(i6), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
                        AbstractC8216w03.a(to, d.f(c9113zb1, 20));
                        C9169zp1 c9169zp122 = AbstractC1429Nt.a;
                        AbstractC6028nG.c(zt0, null, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, AbstractC7055rN.L, to, ((i8 >> 6) & 14) | 805306368, 494);
                        AbstractC8216w03.a(to, d.f(c9113zb1, 12));
                        AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, !z ? R.string.system_offline_status_retrying : R.string.system_offline_status_auto, Arrays.copyOf(new Object[0], 0)), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
                        to.r(true);
                        to.r(true);
                    }
                    i7 = R.string.system_offline_no_network;
                    AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, i7, Arrays.copyOf(new Object[i4], i4)), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(i6), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 20));
                    C9169zp1 c9169zp1222 = AbstractC1429Nt.a;
                    AbstractC6028nG.c(zt0, null, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, AbstractC7055rN.L, to, ((i8 >> 6) & 14) | 805306368, 494);
                    AbstractC8216w03.a(to, d.f(c9113zb1, 12));
                    AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, !z ? R.string.system_offline_status_retrying : R.string.system_offline_status_auto, Arrays.copyOf(new Object[0], 0)), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
                    to.r(true);
                    to.r(true);
                }
                i6 = 3;
                AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, i7, Arrays.copyOf(new Object[i4], i4)), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(i6), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
                AbstractC8216w03.a(to, d.f(c9113zb1, 20));
                C9169zp1 c9169zp12222 = AbstractC1429Nt.a;
                AbstractC6028nG.c(zt0, null, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, AbstractC7055rN.L, to, ((i8 >> 6) & 14) | 805306368, 494);
                AbstractC8216w03.a(to, d.f(c9113zb1, 12));
                AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, !z ? R.string.system_offline_status_retrying : R.string.system_offline_status_auto, Arrays.copyOf(new Object[0], 0)), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
                to.r(true);
                to.r(true);
            }
            i4 = 0;
            if (i5 != 4) {
            }
            i6 = 3;
            AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, i7, Arrays.copyOf(new Object[i4], i4)), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(i6), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
            AbstractC8216w03.a(to, d.f(c9113zb1, 20));
            C9169zp1 c9169zp122222 = AbstractC1429Nt.a;
            AbstractC6028nG.c(zt0, null, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, AbstractC7055rN.L, to, ((i8 >> 6) & 14) | 805306368, 494);
            AbstractC8216w03.a(to, d.f(c9113zb1, 12));
            AbstractC2020Tk2.b(AbstractC8320wQ2.h(context, !z ? R.string.system_offline_status_retrying : R.string.system_offline_status_auto, Arrays.copyOf(new Object[0], 0)), null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3313cQ(str, z, zt0, i, 2);
        }
    }

    public static final void h(InterfaceC0216Cb1 interfaceC0216Cb1, TO to, int i, int i2) {
        int i3;
        to.d0(-536781423);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 14) == 0) {
            i3 = (to.g(interfaceC0216Cb1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i3 & 11) == 2 && to.F()) {
            to.V();
        } else {
            if (i4 != 0) {
                interfaceC0216Cb1 = C9113zb1.b;
            }
            AbstractC0960Jf1.b(interfaceC0216Cb1, to, i3 & 14);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0834Ia(interfaceC0216Cb1, i, i2, 1);
        }
    }

    public static final void i(String str, ZT0 zt0, TO to, int i) {
        int i2;
        int i3;
        to.d0(321425343);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(zt0) ? 32 : 16;
        }
        int i4 = i2;
        if ((i4 & 91) == 18 && to.F()) {
            to.V();
            i3 = 1;
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 m = a.m(androidx.compose.foundation.a.a(d.c, K03.d(), null, 6), 30);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i5 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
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
            YQ2.c(to, c6060nO, e);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.b0, to, 48);
            int i6 = to.P;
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
            YQ2.c(to, c6060nO, a2);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            AbstractC0699Gs0.a(UZ2.a(), null, d.l(c9113zb1, 52), K03.e().k, to, 432, 0);
            AbstractC2020Tk2.b(IB0.h(c9113zb1, 16, to, R.string.shell_app_blocked_title, to), null, K03.e().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, 10));
            to.b0(-1211990927);
            String g = AbstractC2396Xa2.p(str) ? p13.g(R.string.shell_app_blocked_default, to) : str;
            to.r(false);
            AbstractC2020Tk2.b(g, null, K03.e().q, 0L, null, null, null, 0L, null, new C1496Oj2(3), 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65018);
            AbstractC8216w03.a(to, d.f(c9113zb1, 20));
            C9169zp1 c9169zp1 = AbstractC1429Nt.a;
            AbstractC6028nG.c(zt0, null, false, null, AbstractC1429Nt.a(K03.e().k, 0L, 0L, 0L, to, 14), null, null, null, null, AbstractC7055rN.F, to, ((i4 >> 3) & 14) | 805306368, 494);
            AbstractC8216w03.a(to, d.f(c9113zb1, 6));
            RX2.c(new C6819qQ0(context, 11), null, false, null, null, null, null, null, null, AbstractC7055rN.G, to, 805306368, 510);
            i3 = 1;
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C9080zT0(str, zt0, i, i3);
        }
    }

    public static final void j(C0801Hr2 c0801Hr2, C6614pb1 c6614pb1, GR0 gr0, TO to, int i) {
        int i2;
        to.d0(1561642198);
        if ((i & 14) == 0) {
            i2 = (to.g(c0801Hr2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c6614pb1) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(gr0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            long j = C1589Ph.c().h;
            c1589Ph.a();
            long j2 = C1589Ph.c().p;
            c1589Ph.a();
            AbstractC7578tS2.a(gr0, AbstractC1416Np2.o(1459957022, to, new C5476l3(c6614pb1, 14)), null, AbstractC1416Np2.o(177784736, to, new C5476l3(gr0, 15)), AbstractC7055rN.J, AbstractC1416Np2.o(-1104387550, to, new K(c0801Hr2, 21)), AbstractC7055rN.K, null, j, 0L, j2, C1589Ph.c().q, 0.0f, null, to, ((i2 >> 6) & 14) | 1797168, 0, 12932);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C3835eV0((Object) c0801Hr2, (InterfaceC0439Ef0) c6614pb1, (InterfaceC0751Hf0) gr0, i, 1);
        }
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [vd2, Jf0] */
    public static final void k(C0801Hr2 c0801Hr2, String str, TO to, int i) {
        int i2;
        to.d0(-991423733);
        if ((i & 14) == 0) {
            i2 = (to.g(c0801Hr2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str) ? 32 : 16;
        }
        if ((i2 & 91) == 18 && to.F()) {
            to.V();
        } else {
            PU2.a(true, C7294sK0.i0, to, 54, 0);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 m = a.m(AbstractC8372wd2.a(androidx.compose.foundation.a.b(d.c, ZK.b(0.72f, ZK.b), PO2.a), C0589Fq2.a, new AbstractC8122vd2(2, null)), 24);
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i3 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, m);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            HR2.b(d.d(c9113zb1, 1.0f), null, null, 0L, null, 0.0f, null, AbstractC1416Np2.o(814881345, to, new C4588hV0(((Configuration) to.l(AndroidCompositionLocals_androidKt.a)).screenHeightDp * 0.82f, str, c0801Hr2)), to, 12582918, 126);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C8217w1(c0801Hr2, str, i, 28);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03ae A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final int l(String str) {
        switch (str.hashCode()) {
            case -1877569786:
                return !str.equals("play_room") ? R.string.shell_app_title_fallback : R.string.toolsui_play_room_title;
            case -1646020451:
                if (str.equals("key_setup")) {
                    return R.string.shell_app_title_gemini_key;
                }
                break;
            case -1562475392:
                if (str.equals("settings_email")) {
                    return R.string.shell_app_title_email;
                }
                break;
            case -1561907558:
                if (str.equals("settings_faces")) {
                    return R.string.shell_app_title_faces;
                }
                break;
            case -1548767571:
                if (str.equals("settings_theme")) {
                    return R.string.shell_app_title_theme;
                }
                break;
            case -1411515585:
                if (str.equals("yaadein")) {
                    return R.string.shell_common_memories;
                }
                break;
            case -1367590532:
                if (str.equals("carrom")) {
                    return R.string.toolsui_carrom_title;
                }
                break;
            case -1289004706:
                if (str.equals("settings_backup")) {
                    return R.string.shell_app_title_backup;
                }
                break;
            case -1288487439:
                if (str.equals("settings_battery")) {
                    return R.string.shell_app_title_battery;
                }
                break;
            case -1276153344:
                if (str.equals("settings_appearance")) {
                    return R.string.shell_app_title_appearance;
                }
                break;
            case -1242101656:
                if (str.equals("my_pictures")) {
                    return R.string.toolsui_images_menu;
                }
                break;
            case -1198211167:
                if (str.equals("settings_behaviour")) {
                    return R.string.shell_app_title_behaviour;
                }
                break;
            case -1181248900:
                if (str.equals("terminal")) {
                    return R.string.toolsui_term_title;
                }
                break;
            case -1180510670:
                if (str.equals("settings_accessibility")) {
                    return R.string.a11y_menu;
                }
                break;
            case -1139923411:
                if (str.equals("settings_guardian")) {
                    return R.string.shell_app_title_guardian;
                }
                break;
            case -933770714:
                if (str.equals("marketing")) {
                    return R.string.shell_app_marketing;
                }
                break;
            case -898031821:
                if (str.equals("snakes")) {
                    return R.string.toolsui_snakes_title;
                }
                break;
            case -847081899:
                if (str.equals("photos_of")) {
                    return R.string.shell_app_title_photos;
                }
                break;
            case -813031678:
                if (str.equals("settings_screen_lock")) {
                    return R.string.shell_app_title_screen_lock;
                }
                break;
            case -798668476:
                if (str.equals("settings_search")) {
                    return R.string.settings_core_search_title;
                }
                break;
            case -798608820:
                if (str.equals("settings_secret")) {
                    return R.string.shell_app_title_secret;
                }
                break;
            case -789382391:
                if (str.equals("settings_social")) {
                    return R.string.shell_app_title_social;
                }
                break;
            case -789032142:
                if (str.equals("settings_subagents")) {
                    return R.string.shell_app_title_subagents;
                }
                break;
            case -751130349:
                if (str.equals("settings_typing")) {
                    return R.string.shell_app_title_typing;
                }
                break;
            case -737882164:
                if (str.equals("settings_face_attempts")) {
                    return R.string.shell_app_title_face_attempts;
                }
                break;
            case -718837726:
                if (str.equals("advanced")) {
                    return R.string.shell_app_title_advanced;
                }
                break;
            case -604364232:
                if (str.equals("settings_maya")) {
                    return R.string.shell_app_brand_maya;
                }
                break;
            case -421529972:
                if (str.equals("code_projects")) {
                    return R.string.shell_app_coding;
                }
                break;
            case -314498168:
                if (str.equals("privacy")) {
                    return R.string.shell_app_privacy;
                }
                break;
            case -236284486:
                if (str.equals("awareness_log")) {
                    return R.string.shell_app_title_decision_log;
                }
                break;
            case -159161695:
                if (str.equals("settings_faces_capture")) {
                    return R.string.shell_app_title_faces;
                }
                break;
            case -25719148:
                if (str.equals("maya_rules")) {
                    return R.string.shell_app_maya_rules;
                }
                break;
            case 3052376:
                if (str.equals("chat")) {
                    return R.string.shell_common_chat;
                }
                break;
            case 3333076:
                if (str.equals("ludo")) {
                    return R.string.toolsui_ludo_title;
                }
                break;
            case 92611469:
                if (str.equals("about")) {
                    return R.string.shell_app_about;
                }
                break;
            case 94627584:
                if (str.equals("chess")) {
                    return R.string.toolsui_chess_title;
                }
                break;
            case 98120385:
                if (str.equals("games")) {
                    return R.string.toolsui_games_title;
                }
                break;
            case 112200957:
                if (str.equals("vibes")) {
                    return R.string.shell_app_title_vibes;
                }
                break;
            case 166757441:
                if (str.equals("license")) {
                    return R.string.shell_app_title_license;
                }
                break;
            case 181686533:
                if (str.equals("settings_whatsapp_groups")) {
                    return R.string.shell_app_title_groups;
                }
                break;
            case 261182557:
                if (str.equals("whiteboard")) {
                    return R.string.shell_app_title_whiteboard;
                }
                break;
            case 311080956:
                if (str.equals("settings_optional")) {
                    return R.string.shell_app_title_optional;
                }
                break;
            case 446450530:
                if (str.equals("settings_connectors")) {
                    return R.string.shell_app_title_connectors;
                }
                break;
            case 468634777:
                if (str.equals("settings_awareness")) {
                    return R.string.shell_app_title_awareness;
                }
                break;
            case 534699899:
                if (str.equals("settings_sos")) {
                    return R.string.shell_app_title_sos;
                }
                break;
            case 545549760:
                if (str.equals("event_triggers")) {
                    return R.string.shell_app_title_events;
                }
                break;
            case 623046276:
                if (str.equals("settings_lock_credentials")) {
                    return R.string.shell_app_title_pattern_pin;
                }
                break;
            case 691603362:
                if (str.equals("maya_home")) {
                    return R.string.shell_app_maya_home;
                }
                break;
            case 833262300:
                if (str.equals("settings_personal")) {
                    return R.string.shell_app_title_personal;
                }
                break;
            case 839250871:
                if (str.equals("markets")) {
                    return R.string.shell_app_markets;
                }
                break;
            case 886542719:
                if (str.equals("settings_autoreply")) {
                    return R.string.shell_app_title_messages;
                }
                break;
            case 943542968:
                if (str.equals("documents")) {
                    return R.string.shell_app_documents;
                }
                break;
            case 992675722:
                if (str.equals("play_friends")) {
                    return R.string.toolsui_play_friends_title;
                }
                break;
            case 1056401893:
                if (str.equals("play_match/{game}")) {
                    return R.string.toolsui_pmatch_title;
                }
                break;
            case 1133704324:
                if (str.equals("permissions")) {
                    return R.string.shell_app_title_permissions;
                }
                break;
            case 1249489801:
                if (str.equals("settings_touch_guard")) {
                    return R.string.shell_app_title_touch_guard;
                }
                break;
            case 1434631203:
                if (str.equals("settings")) {
                    return R.string.shell_common_settings;
                }
                break;
            case 1557699877:
                if (str.equals("settings_app_lock")) {
                    return R.string.settings_safety_applock_title;
                }
                break;
            case 1694885324:
                if (str.equals("play_chat/{peer}")) {
                    return R.string.toolsui_play_chat_title;
                }
                break;
            case 1698789515:
                if (str.equals("settings_voice_engine")) {
                    return R.string.shell_app_title_voice_engine;
                }
                break;
            case 1731412145:
                if (str.equals("settings_face_lock")) {
                    return R.string.shell_app_title_face_lock;
                }
                break;
            case 1910961662:
                if (str.equals("scanner")) {
                    return R.string.shell_app_title_scanner;
                }
                break;
            case 2000417539:
                if (str.equals("selfie_coach")) {
                    return R.string.shell_app_title_selfie;
                }
                break;
            case 2129347739:
                if (str.equals("notices")) {
                    return R.string.shell_common_notifications;
                }
                break;
        }
    }
}
