package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.security.crypto.MasterKey;

/* renamed from: yS, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC8825yS {
    public static final C3005bB1 a = new C3005bB1(true, 14);
    public static final C5826mS b;

    static {
        long j = ZK.d;
        long j2 = ZK.b;
        b = new C5826mS(j, j2, j2, ZK.b(0.38f, j2), ZK.b(0.38f, j2));
    }

    public static final void a(C5826mS c5826mS, InterfaceC0216Cb1 interfaceC0216Cb1, C5802mM c5802mM, TO to, int i) {
        int i2;
        to.d0(-921259293);
        if ((i & 6) == 0) {
            i2 = (to.g(c5826mS) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.i(c5802mM) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 147) == 146 && to.F()) {
            to.V();
        } else {
            float f = AbstractC7575tS.d;
            C6054nM1 b2 = AbstractC6304oM1.b(AbstractC7575tS.e);
            boolean z = Float.compare(f, (float) 0) > 0;
            long j = AbstractC1494Oj0.a;
            InterfaceC0216Cb1 e = FY2.e(a.o(a.r(androidx.compose.foundation.a.b(AbstractC7356sZ2.c(interfaceC0216Cb1, f, b2, z, j, j), c5826mS.a, PO2.a)), 0.0f, AbstractC7575tS.i, 1), FY2.d(0, to, 0, 1));
            int i3 = (i2 << 3) & 7168;
            C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, e);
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
            YQ2.c(to, JO.f, a2);
            YQ2.c(to, JO.e, n);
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
            v.d = new B1((Object) c5826mS, (Object) interfaceC0216Cb1, (Object) c5802mM, i, 16);
        }
    }

    public static final void b(String str, boolean z, C5826mS c5826mS, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC1063Kf0 interfaceC1063Kf0, InterfaceC0439Ef0 interfaceC0439Ef0, TO to, int i) {
        int i2;
        boolean z2;
        to.d0(791018367);
        if ((i & 6) == 0) {
            i2 = (to.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(c5826mS) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.i(interfaceC1063Kf0) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 131072 : 65536;
        }
        int i3 = i2;
        if ((74899 & i3) == 74898 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = AbstractC7575tS.f;
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            float f = AbstractC7575tS.h;
            C2525Yh g = AbstractC3385ci.g(f);
            boolean z3 = ((i3 & 112) == 32) | ((458752 & i3) == 131072);
            Object Q = to.Q();
            if (z3 || Q == OO.a) {
                Q = new C2145Uq(3, interfaceC0439Ef0, z);
                to.l0(Q);
            }
            InterfaceC0216Cb1 d = d.d(androidx.compose.foundation.a.e(interfaceC0216Cb1, z, str, null, (InterfaceC0439Ef0) Q, 4), 1.0f);
            float f2 = AbstractC7575tS.a;
            float f3 = AbstractC7575tS.b;
            float f4 = AbstractC7575tS.c;
            InterfaceC0216Cb1 o = a.o(d.n(d, f2, f4, f3, f4), f, 0.0f, 2);
            C8803yM1 b2 = AbstractC8553xM1.b(g, c2553Yo, to, 54);
            int i4 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, o);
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
            YQ2.c(to, c6060nO, b2);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i4))) {
                AbstractC4244g8.n(i4, to, i4, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            if (interfaceC1063Kf0 == null) {
                to.b0(554568909);
                z2 = false;
            } else {
                to.b0(554568910);
                C9113zb1 c9113zb1 = C9113zb1.b;
                float f5 = AbstractC7575tS.j;
                InterfaceC0216Cb1 k = d.k(c9113zb1, f5, 0.0f, f5, f5, 2);
                I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                int i5 = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h2 = CP0.h(to, k);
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
                YQ2.c(to, c6060nO, e);
                YQ2.c(to, c6060nO2, n2);
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                    AbstractC4244g8.n(i5, to, i5, c6060nO3);
                }
                YQ2.c(to, c6060nO4, h2);
                z2 = false;
                interfaceC1063Kf0.i(new ZK(z ? c5826mS.c : c5826mS.e), to, 0);
                to.r(true);
            }
            to.r(z2);
            C6655pl2 c6655pl2 = new C6655pl2(z ? c5826mS.b : c5826mS.d, AbstractC7575tS.k, AbstractC7575tS.l, null, AbstractC7575tS.n, null, AbstractC7575tS.g, AbstractC7575tS.m, null, 16613240);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            ZU2.b(str, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true), c6655pl2, null, 0, false, 1, 0, null, to, (i3 & 14) | 1572864, 440);
            to.r(true);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C2920ar(str, z, c5826mS, interfaceC0216Cb1, interfaceC1063Kf0, interfaceC0439Ef0, i);
        }
    }

    public static final void c(C6826qS c6826qS, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, C5826mS c5826mS, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        to.d0(1447189339);
        if ((i & 6) == 0) {
            i2 = (to.g(c6826qS) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.g(c5826mS) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && to.F()) {
            to.V();
        } else {
            AbstractC2293Wb.a(c6826qS, interfaceC0439Ef0, a, AbstractC1416Np2.o(795909757, to, new L7(c5826mS, interfaceC0216Cb1, interfaceC0543Ff0, 5)), to, (i2 & 14) | 3456 | (i2 & 112), 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new C0946Jc(c6826qS, interfaceC0439Ef0, interfaceC0216Cb1, c5826mS, interfaceC0543Ff0, i);
        }
    }

    public static final void d(C6826qS c6826qS, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, InterfaceC0543Ff0 interfaceC0543Ff0, TO to, int i) {
        int i2;
        to.d0(712057293);
        if ((i & 6) == 0) {
            i2 = (to.g(c6826qS) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= to.i(interfaceC0439Ef0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= to.g(interfaceC0216Cb1) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= to.i(interfaceC0543Ff0) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && to.F()) {
            to.V();
        } else {
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            boolean g = to.g((Configuration) to.l(AndroidCompositionLocals_androidKt.a)) | to.g(context);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                C5826mS c5826mS = b;
                long j = c5826mS.a;
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R.style.Widget.PopupMenu, new int[]{R.attr.colorBackground});
                int j2 = AbstractC5216k03.j(j);
                int color = obtainStyledAttributes.getColor(0, j2);
                obtainStyledAttributes.recycle();
                if (color != j2) {
                    j = AbstractC5216k03.b(color);
                }
                long j3 = j;
                TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(R.style.TextAppearance.Widget.PopupMenu.Large, new int[]{R.attr.textColorPrimary});
                ColorStateList colorStateList = obtainStyledAttributes2.getColorStateList(0);
                obtainStyledAttributes2.recycle();
                long j4 = c5826mS.b;
                int j5 = AbstractC5216k03.j(j4);
                Integer valueOf = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{R.attr.state_enabled}, j5)) : null;
                if (valueOf != null && valueOf.intValue() != j5) {
                    j4 = AbstractC5216k03.b(valueOf.intValue());
                }
                long j6 = j4;
                long j7 = c5826mS.d;
                int j8 = AbstractC5216k03.j(j7);
                Integer valueOf2 = colorStateList != null ? Integer.valueOf(colorStateList.getColorForState(new int[]{-16842910}, j8)) : null;
                if (valueOf2 != null && valueOf2.intValue() != j8) {
                    j7 = AbstractC5216k03.b(valueOf2.intValue());
                }
                long j9 = j7;
                Q = new C5826mS(j3, j6, j6, j9, j9);
                to.l0(Q);
            }
            c(c6826qS, interfaceC0439Ef0, interfaceC0216Cb1, (C5826mS) Q, interfaceC0543Ff0, to, (i2 & 1022) | ((i2 << 3) & 57344));
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L8(c6826qS, interfaceC0439Ef0, interfaceC0216Cb1, interfaceC0543Ff0, i);
        }
    }
}
