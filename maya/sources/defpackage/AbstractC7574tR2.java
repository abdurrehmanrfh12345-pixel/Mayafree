package defpackage;

import android.content.Context;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.util.List;
import java.util.Locale;

/* renamed from: tR2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC7574tR2 {
    public static C1854Rv0 a;

    public static final void a(C6585pU0 c6585pU0, GU0 gu0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        Object rk1;
        C0767Hj0 c0767Hj0;
        InterfaceC1367Nd1 interfaceC1367Nd1;
        boolean z;
        String h;
        InterfaceC1367Nd1 interfaceC1367Nd12;
        int i3;
        int i4;
        to.d0(-1193786970);
        if ((i & 14) == 0) {
            i2 = (to.i(c6585pU0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(gu0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C0204By1 k = YS2.k(to);
            YS2.b(k, to, 8);
            AbstractC6793qJ2.e(to, new C6629pf0(k, null), C0589Fq2.a);
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            Object Q = to.Q();
            C0767Hj0 c0767Hj02 = OO.a;
            if (Q == c0767Hj02) {
                Q = AbstractC2628Zg2.j(AbstractC6793qJ2.k(to), to);
            }
            InterfaceC7329sT interfaceC7329sT = ((C3810eP) Q).N;
            InterfaceC1367Nd1 d = AbstractC6571pQ2.d(k.c, to);
            InterfaceC1367Nd1 d2 = AbstractC6571pQ2.d(k.e, to);
            InterfaceC1367Nd1 d3 = AbstractC6571pQ2.d(k.g, to);
            InterfaceC1367Nd1 d4 = AbstractC6571pQ2.d(k.i, to);
            to.b0(-1960275529);
            Object Q2 = to.Q();
            C7562tO2 c7562tO2 = C7562tO2.d0;
            if (Q2 == c0767Hj02) {
                try {
                    rk1 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_play", 0).getBoolean("invites_on", true));
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj = Boolean.TRUE;
                if (rk1 instanceof RK1) {
                    rk1 = obj;
                }
                Q2 = AbstractC6217o03.g((Boolean) rk1, c7562tO2);
                to.l0(Q2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd13 = (InterfaceC1367Nd1) Q2;
            Object k2 = AbstractC2628Zg2.k(-1960273276, to, false);
            if (k2 == c0767Hj02) {
                k2 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k2);
            }
            InterfaceC1367Nd1 interfaceC1367Nd14 = (InterfaceC1367Nd1) k2;
            Object k3 = AbstractC2628Zg2.k(-1960270548, to, false);
            if (k3 == c0767Hj02) {
                k3 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k3);
            }
            InterfaceC1367Nd1 interfaceC1367Nd15 = (InterfaceC1367Nd1) k3;
            Object k4 = AbstractC2628Zg2.k(-1960268444, to, false);
            if (k4 == c0767Hj02) {
                k4 = AbstractC6217o03.g(Boolean.FALSE, c7562tO2);
                to.l0(k4);
            }
            InterfaceC1367Nd1 interfaceC1367Nd16 = (InterfaceC1367Nd1) k4;
            Object k5 = AbstractC2628Zg2.k(-1960266694, to, false);
            if (k5 == c0767Hj02) {
                k5 = AbstractC6217o03.g(null, c7562tO2);
                to.l0(k5);
            }
            InterfaceC1367Nd1 interfaceC1367Nd17 = (InterfaceC1367Nd1) k5;
            to.r(false);
            AS as = (AS) interfaceC7329sT;
            AbstractC8082vT2.e(null, false, AbstractC3385ci.g(12), AbstractC1416Np2.o(2121897576, to, new C8878yf0(interfaceC0439Ef0, gu0, c6585pU0, d, k, d4, d2, d3, as, interfaceC1367Nd14, context, interfaceC1367Nd16, interfaceC1367Nd13, interfaceC1367Nd15, interfaceC1367Nd17)), to, 3456, 3);
            C4628hf0 c4628hf0 = (C4628hf0) interfaceC1367Nd15.getValue();
            to.b0(-1959979133);
            if (c4628hf0 == null) {
                c0767Hj0 = c0767Hj02;
                z = false;
            } else {
                String str = c4628hf0.b;
                if (AbstractC2396Xa2.p(str)) {
                    str = c4628hf0.a;
                }
                String h2 = p13.h(R.string.toolsui_play_pick_game, new Object[]{str}, to);
                to.b0(677619187);
                Object Q3 = to.Q();
                c0767Hj0 = c0767Hj02;
                if (Q3 == c0767Hj0) {
                    interfaceC1367Nd1 = interfaceC1367Nd15;
                    Q3 = new C8750y90(interfaceC1367Nd1, 9);
                    to.l0(Q3);
                } else {
                    interfaceC1367Nd1 = interfaceC1367Nd15;
                }
                z = false;
                to.r(false);
                AbstractC8082vT2.b(h2, (InterfaceC0439Ef0) Q3, p13.g(R.string.toolsui_play_cancel, to), AbstractC1416Np2.o(2011934058, to, new ZX(c4628hf0, interfaceC1367Nd1, k, as, interfaceC1367Nd14, 2)), null, null, false, to, 3120, 112);
            }
            if (((Boolean) AT0.c(to, z, -1959954256, interfaceC1367Nd16)).booleanValue()) {
                to.b0(-1959953834);
                Object Q4 = to.Q();
                if (Q4 == c0767Hj0) {
                    C5756mA1 c5756mA1 = ((C0308Cy1) d2.getValue()).a;
                    String str2 = c5756mA1 != null ? c5756mA1.b : null;
                    if (str2 == null) {
                        str2 = "";
                    }
                    Q4 = AbstractC6217o03.g(str2, c7562tO2);
                    to.l0(Q4);
                }
                InterfaceC1367Nd1 interfaceC1367Nd18 = (InterfaceC1367Nd1) Q4;
                to.r(z);
                String g = p13.g(R.string.toolsui_play_edit_name, to);
                to.b0(-1959948615);
                Object Q5 = to.Q();
                if (Q5 == c0767Hj0) {
                    Q5 = new C8750y90(interfaceC1367Nd16, 10);
                    to.l0(Q5);
                }
                to.r(z);
                AbstractC8082vT2.b(g, (InterfaceC0439Ef0) Q5, p13.g(R.string.toolsui_play_cancel, to), AbstractC1416Np2.o(-1060880404, to, new C7225s3(interfaceC1367Nd18, 19)), p13.g(R.string.toolsui_play_save, to), new C1461Ob(interfaceC1367Nd16, interfaceC1367Nd18, k, as, interfaceC1367Nd14, 7), false, to, 3120, 64);
            }
            to.r(z);
            C1727Qp1 c1727Qp1 = (C1727Qp1) interfaceC1367Nd17.getValue();
            if (c1727Qp1 != null) {
                String str3 = (String) c1727Qp1.N;
                C4628hf0 c4628hf02 = (C4628hf0) c1727Qp1.O;
                String str4 = c4628hf02.b;
                if (AbstractC2396Xa2.p(str4)) {
                    str4 = c4628hf02.a;
                }
                if (TX2.b(str3, "block")) {
                    to.b0(677671667);
                    h = p13.h(R.string.toolsui_play_block_q, new Object[]{str4}, to);
                } else {
                    to.b0(677673460);
                    h = p13.h(R.string.toolsui_play_remove_q, new Object[]{str4}, to);
                }
                to.r(z);
                String str5 = h;
                to.b0(677675891);
                Object Q6 = to.Q();
                if (Q6 == c0767Hj0) {
                    interfaceC1367Nd12 = interfaceC1367Nd17;
                    Q6 = new C8750y90(interfaceC1367Nd12, 11);
                    to.l0(Q6);
                } else {
                    interfaceC1367Nd12 = interfaceC1367Nd17;
                }
                InterfaceC0439Ef0 interfaceC0439Ef02 = (InterfaceC0439Ef0) Q6;
                to.r(z);
                String g2 = p13.g(R.string.toolsui_play_cancel, to);
                C5802mM o = AbstractC1416Np2.o(2020083613, to, new C4909in(str3, 3));
                if (TX2.b(str3, "block")) {
                    i3 = 677689420;
                    i4 = R.string.toolsui_play_block;
                } else {
                    i3 = 677690989;
                    i4 = R.string.toolsui_play_remove;
                }
                AbstractC8082vT2.b(str5, interfaceC0439Ef02, g2, o, AT0.f(to, i3, i4, to, z), new C0023Af0(c4628hf02, interfaceC1367Nd12, str3, k, as, interfaceC1367Nd14), false, to, 3120, 64);
            }
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new G80(c6585pU0, gu0, interfaceC0439Ef0, i);
        }
    }

    public static final void b(String str, InterfaceC0439Ef0 interfaceC0439Ef0, C1914Sk0 c1914Sk0, boolean z, TO to, int i) {
        int i2;
        boolean z2;
        to.d0(-937948192);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(c1914Sk0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        int i3 = i2 | 3072;
        if ((i3 & 5851) == 1170 && to.F()) {
            to.V();
            z2 = z;
        } else {
            float f = 14;
            float f2 = 8;
            AbstractC8582xT2.f(str, interfaceC0439Ef0, c1914Sk0, d.h(C9113zb1.b, AbstractC0443Eg0.k0, 0.0f, 2), true, false, new C9169zp1(f, f2, f, f2), to, (i3 & 14) | 1575936 | (i3 & 112) | (i3 & 896) | ((i3 << 3) & 57344), 32);
            z2 = true;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6746q8(str, interfaceC0439Ef0, c1914Sk0, z2, i);
        }
    }

    public static final void c(C4628hf0 c4628hf0, int i, C0623Fz0 c0623Fz0, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC0439Ef0 interfaceC0439Ef03, InterfaceC0439Ef0 interfaceC0439Ef04, TO to, int i2) {
        int i3;
        to.d0(1036275732);
        if ((i2 & 14) == 0) {
            i3 = (to.g(c4628hf0) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= to.e(i) ? 32 : 16;
        }
        if ((i2 & 896) == 0) {
            i3 |= to.g(c0623Fz0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 7168) == 0) {
            i3 |= to.i(interfaceC0439Ef0) ? 2048 : 1024;
        }
        if ((57344 & i2) == 0) {
            i3 |= to.i(interfaceC0439Ef02) ? 16384 : 8192;
        }
        if ((458752 & i2) == 0) {
            i3 |= to.i(interfaceC0439Ef03) ? 131072 : 65536;
        }
        if ((3670016 & i2) == 0) {
            i3 |= to.i(interfaceC0439Ef04) ? 1048576 : 524288;
        }
        if ((i3 & 2995931) == 599186 && to.F()) {
            to.V();
        } else {
            AbstractC8582xT2.d(d.d(C9113zb1.b, 1.0f), AbstractC0443Eg0.L, 0L, null, null, AbstractC3385ci.g(10), null, AbstractC1416Np2.o(1151764483, to, new C6129nf0(c0623Fz0, c4628hf0, i, interfaceC0439Ef03, interfaceC0439Ef04, interfaceC0439Ef0, interfaceC0439Ef02)), to, 12779574, 92);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C6379of0(c4628hf0, i, c0623Fz0, interfaceC0439Ef0, interfaceC0439Ef02, interfaceC0439Ef03, interfaceC0439Ef04, i2);
        }
    }

    public static final void d(InterfaceC7329sT interfaceC7329sT, InterfaceC1367Nd1 interfaceC1367Nd1, String str, InterfaceC0543Ff0 interfaceC0543Ff0) {
        KX2.d(interfaceC7329sT, null, 0, new C0127Bf0(str, interfaceC0543Ff0, interfaceC1367Nd1, null), 3);
    }

    public static final void e(InterfaceC1367Nd1 interfaceC1367Nd1, String str, TO to) {
        to.b0(394733780);
        C1727Qp1 c1727Qp1 = (C1727Qp1) interfaceC1367Nd1.getValue();
        if (c1727Qp1 == null) {
            to.r(false);
            return;
        }
        if (!TX2.b(c1727Qp1.N, str)) {
            to.r(false);
            return;
        }
        String l = YS2.l((AbstractC4701hx1) c1727Qp1.O, to);
        if (l == null) {
            to.r(false);
        } else {
            AbstractC8082vT2.d(l, null, true, to, 384, 2);
            to.r(false);
        }
    }

    public static final void f(C0623Fz0 c0623Fz0, C1461Ob c1461Ob, C8378wf0 c8378wf0, C8378wf0 c8378wf02, C8628xf0 c8628xf0, GU0 gu0, TO to, int i) {
        int i2;
        boolean z;
        InterfaceC0216Cb1 c;
        String h;
        to.d0(-751630380);
        if ((i & 14) == 0) {
            i2 = (to.g(c0623Fz0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c1461Ob) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c8378wf0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.i(c8378wf02) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= to.i(c8628xf0) ? 16384 : 8192;
        }
        if ((458752 & i) == 0) {
            i2 |= to.i(gu0) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((i3 & 374491) == 74898 && to.F()) {
            to.V();
        } else {
            boolean z2 = !c0623Fz0.f.O;
            C6054nM1 b = AbstractC6304oM1.b(AbstractC0443Eg0.q);
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            boolean z3 = c0623Fz0.c;
            InterfaceC0216Cb1 b2 = a.b(d, (!z2 || z3) ? C0651Gg0.b : C0651Gg0.f, b);
            if (!z2 || z3) {
                z = z3;
                c = BX2.c(1, C0651Gg0.g, c9113zb1, b);
            } else {
                c = BX2.c(AbstractC0443Eg0.r, C0651Gg0.n, c9113zb1, b);
                z = z3;
            }
            float f = 12;
            InterfaceC0216Cb1 n = androidx.compose.foundation.layout.a.n(b2.k(c), 14, f);
            C2525Yh g = AbstractC3385ci.g(10);
            C2449Xo c2449Xo = C7363sb1.a0;
            C7547tL a2 = AbstractC7047rL.a(g, c2449Xo, to, 6);
            int i4 = to.P;
            InterfaceC3431ct1 n2 = to.n();
            InterfaceC0216Cb1 h2 = CP0.h(to, n);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z4 = to.a instanceof InterfaceC1693Qh;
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
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, a2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n2);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h2);
            C5756mA1 c5756mA1 = c0623Fz0.d;
            String str = c5756mA1.b;
            if (AbstractC2396Xa2.p(str)) {
                String str2 = c5756mA1.a;
                if (AbstractC2396Xa2.p(str2)) {
                    str2 = c0623Fz0.a;
                }
                str = str2;
            }
            C8803yM1 b3 = AbstractC8553xM1.b(AbstractC3385ci.g(f), C7363sb1.Y, to, 54);
            int i5 = to.P;
            InterfaceC3431ct1 n3 = to.n();
            InterfaceC0216Cb1 h3 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO, b3);
            YQ2.c(to, c6060nO2, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h3);
            String str3 = c0623Fz0.e;
            AbstractC4833iT2.d(str3, null, to, 0);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a3 = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 0);
            int i6 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, layoutWeightElement);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i6))) {
                AbstractC4244g8.n(i6, to, i6, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h4);
            if (z) {
                to.b0(1135745109);
                h = p13.h(R.string.toolsui_play_inv_to, new Object[]{str, YS2.f(str3, to)}, to);
                to.r(false);
            } else {
                to.b0(1135748183);
                h = p13.h(R.string.toolsui_play_inv_from, new Object[]{str, YS2.f(str3, to)}, to);
                to.r(false);
            }
            boolean z5 = z;
            AbstractC2020Tk2.b(h, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.t, to, 0, 1572864, 65530);
            EnumC0831Hz0 enumC0831Hz0 = c0623Fz0.f;
            AbstractC2020Tk2.b(YS2.g(enumC0831Hz0, z5, c0623Fz0.j, to), null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.M, to, 0, 1572864, 65530);
            to.r(true);
            to.r(true);
            C8803yM1 b4 = AbstractC8553xM1.b(AbstractC3385ci.g(8), C7363sb1.X, to, 6);
            int i7 = to.P;
            InterfaceC3431ct1 n5 = to.n();
            InterfaceC0216Cb1 h5 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO, b4);
            YQ2.c(to, c6060nO2, n5);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h5);
            if (!z5 && z2) {
                to.b0(115348202);
                b(p13.g(R.string.toolsui_play_accept, to), c1461Ob, AbstractC2018Tk0.j, false, to, (i3 & 112) | 384);
                b(p13.g(R.string.toolsui_play_decline, to), c8378wf0, AbstractC2018Tk0.m, false, to, ((i3 >> 3) & 112) | 384);
                to.r(false);
            } else if (z5 && z2) {
                to.b0(-1797385813);
                b(p13.g(R.string.toolsui_play_cancel_invite, to), c8378wf02, AbstractC2018Tk0.m, false, to, ((i3 >> 6) & 112) | 384);
                to.r(false);
            } else if (enumC0831Hz0 == EnumC0831Hz0.T) {
                to.b0(115764873);
                b(p13.g(R.string.toolsui_play_open_room, to), gu0, AbstractC2018Tk0.l, false, to, ((i3 >> 12) & 112) | 384);
                b(p13.g(R.string.toolsui_play_close, to), c8628xf0, AbstractC2018Tk0.m, false, to, ((i3 >> 9) & 112) | 384);
                to.r(false);
            } else {
                to.b0(-1797372862);
                b(p13.g(R.string.toolsui_play_close, to), c8628xf0, AbstractC2018Tk0.m, false, to, ((i3 >> 9) & 112) | 384);
                to.r(false);
            }
            to.r(true);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C5226k3(c0623Fz0, c1461Ob, c8378wf0, c8378wf02, c8628xf0, gu0, i, 5);
        }
    }

    public static final void g(String str, String str2, String str3, long j, long j2, TO to, int i) {
        int i2;
        int i3;
        long j3;
        String str4;
        long j4;
        to.d0(-1513037830);
        if ((i & 14) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.g(str2) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.g(str3) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 7168) == 0) {
            i2 |= to.f(j) ? 2048 : 1024;
        }
        if ((57344 & i) == 0) {
            i2 |= 8192;
        }
        if ((46811 & i2) == 9362 && to.F()) {
            to.V();
            j4 = j2;
        } else {
            to.X();
            if ((i & 1) == 0 || to.D()) {
                i3 = i2 & (-57345);
                j3 = C0651Gg0.j;
            } else {
                to.V();
                j3 = j2;
                i3 = i2 & (-57345);
            }
            to.s();
            C2553Yo c2553Yo = C7363sb1.Y;
            C2525Yh g = AbstractC3385ci.g(12);
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(g, c2553Yo, to, 54);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
            int i5 = 0;
            while (true) {
                if (i5 >= str2.length()) {
                    str4 = "?";
                    break;
                }
                int codePointAt = str2.codePointAt(i5);
                if (Character.isLetterOrDigit(codePointAt)) {
                    str4 = new String(Character.toChars(codePointAt)).toUpperCase(Locale.ROOT);
                    break;
                }
                i5 += Character.charCount(codePointAt);
            }
            List list = C0651Gg0.H;
            int size = list.size();
            int i6 = i3 >> 3;
            AbstractC4331gT2.b(str4, ((ZK) list.get(size <= 0 ? 0 : Math.floorMod(str.hashCode(), size))).a, j, EnumC1290Mk0.R, null, null, to, (i6 & 896) | 3072, 48);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i7 = to.P;
            InterfaceC3431ct1 n2 = to.n();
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
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i7))) {
                AbstractC4244g8.n(i7, to, i7, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            AbstractC2020Tk2.b(str2, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, AbstractC0547Fg0.t, to, i6 & 14, 1575984, 55290);
            AbstractC2020Tk2.b(str3, null, j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, AbstractC0547Fg0.M, to, (i3 >> 6) & 910, 1575936, 57338);
            to.r(true);
            to.r(true);
            j4 = j3;
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0231Cf0(str, str2, str3, j, j4, i);
        }
    }

    public static final void h(C3144bk0 c3144bk0, C8686xt2 c8686xt2) {
        int size = c8686xt2.W.size();
        for (int i = 0; i < size; i++) {
            AbstractC0081At2 abstractC0081At2 = (AbstractC0081At2) c8686xt2.W.get(i);
            if (abstractC0081At2 instanceof C0393Dt2) {
                C5674lq1 c5674lq1 = new C5674lq1();
                C0393Dt2 c0393Dt2 = (C0393Dt2) abstractC0081At2;
                c5674lq1.d = c0393Dt2.O;
                c5674lq1.n = true;
                c5674lq1.c();
                c5674lq1.s.l(c0393Dt2.P);
                c5674lq1.c();
                c5674lq1.c();
                c5674lq1.b = c0393Dt2.Q;
                c5674lq1.c();
                c5674lq1.c = c0393Dt2.R;
                c5674lq1.c();
                c5674lq1.g = c0393Dt2.S;
                c5674lq1.c();
                c5674lq1.e = c0393Dt2.T;
                c5674lq1.c();
                c5674lq1.f = c0393Dt2.U;
                c5674lq1.o = true;
                c5674lq1.c();
                c5674lq1.h = c0393Dt2.V;
                c5674lq1.o = true;
                c5674lq1.c();
                c5674lq1.i = c0393Dt2.W;
                c5674lq1.o = true;
                c5674lq1.c();
                c5674lq1.j = c0393Dt2.X;
                c5674lq1.o = true;
                c5674lq1.c();
                c5674lq1.k = c0393Dt2.Y;
                c5674lq1.p = true;
                c5674lq1.c();
                c5674lq1.l = c0393Dt2.Z;
                c5674lq1.p = true;
                c5674lq1.c();
                c5674lq1.m = c0393Dt2.a0;
                c5674lq1.p = true;
                c5674lq1.c();
                c3144bk0.e(i, c5674lq1);
            } else if (abstractC0081At2 instanceof C8686xt2) {
                C3144bk0 c3144bk02 = new C3144bk0();
                C8686xt2 c8686xt22 = (C8686xt2) abstractC0081At2;
                c3144bk02.k = c8686xt22.N;
                c3144bk02.c();
                c3144bk02.l = c8686xt22.O;
                c3144bk02.s = true;
                c3144bk02.c();
                c3144bk02.o = c8686xt22.R;
                c3144bk02.s = true;
                c3144bk02.c();
                c3144bk02.p = c8686xt22.S;
                c3144bk02.s = true;
                c3144bk02.c();
                c3144bk02.q = c8686xt22.T;
                c3144bk02.s = true;
                c3144bk02.c();
                c3144bk02.r = c8686xt22.U;
                c3144bk02.s = true;
                c3144bk02.c();
                c3144bk02.m = c8686xt22.P;
                c3144bk02.s = true;
                c3144bk02.c();
                c3144bk02.n = c8686xt22.Q;
                c3144bk02.s = true;
                c3144bk02.c();
                c3144bk02.f = c8686xt22.V;
                c3144bk02.g = true;
                c3144bk02.c();
                h(c3144bk02, c8686xt22);
                c3144bk0.e(i, c3144bk02);
            }
        }
    }

    public static float i(float f) {
        if (f <= 1.0E-12f) {
            return -120.0f;
        }
        return (float) (Math.log10(f) * 10.0d);
    }

    public static final C0289Ct2 j(C1854Rv0 c1854Rv0, TO to) {
        C1725Qp c1725Qp;
        PW pw = (PW) to.l(AbstractC3560dP.f);
        float f = c1854Rv0.j;
        boolean f2 = to.f((Float.floatToRawIntBits(pw.a()) & 4294967295L) | (Float.floatToRawIntBits(f) << 32));
        Object Q = to.Q();
        if (f2 || Q == OO.a) {
            C3144bk0 c3144bk0 = new C3144bk0();
            h(c3144bk0, c1854Rv0.f);
            long a2 = KZ2.a(pw.B(c1854Rv0.b), pw.B(c1854Rv0.c));
            float f3 = c1854Rv0.d;
            if (Float.isNaN(f3)) {
                f3 = C5716m02.d(a2);
            }
            float f4 = c1854Rv0.e;
            if (Float.isNaN(f4)) {
                f4 = C5716m02.b(a2);
            }
            long a3 = KZ2.a(f3, f4);
            C0289Ct2 c0289Ct2 = new C0289Ct2(c3144bk0);
            long j = c1854Rv0.g;
            if (j != 16) {
                int i = Build.VERSION.SDK_INT;
                int i2 = c1854Rv0.h;
                c1725Qp = new C1725Qp(j, i2, i >= 29 ? C1829Rp.a.a(j, i2) : new PorterDuffColorFilter(AbstractC5216k03.j(j), AbstractC8078vS2.d(i2)));
            } else {
                c1725Qp = null;
            }
            c0289Ct2.e.setValue(new C5716m02(a2));
            c0289Ct2.f.setValue(Boolean.valueOf(c1854Rv0.i));
            C7436st2 c7436st2 = c0289Ct2.g;
            c7436st2.g.setValue(c1725Qp);
            c7436st2.i.setValue(new C5716m02(a3));
            c7436st2.c = c1854Rv0.a;
            to.l0(c0289Ct2);
            Q = c0289Ct2;
        }
        return (C0289Ct2) Q;
    }
}
