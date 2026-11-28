package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class MI extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ FI O;
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC0439Ef0 T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ InterfaceC0439Ef0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MI(FI fi, int i, D1 d1, C6468p1 c6468p1, boolean z, II ii, C1461Ob c1461Ob, II ii2) {
        super(3);
        this.O = fi;
        this.P = i;
        this.Q = d1;
        this.R = c6468p1;
        this.S = z;
        this.T = ii;
        this.U = c1461Ob;
        this.V = ii2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C6060nO c6060nO;
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            float f = 8;
            InterfaceC0216Cb1 p = a.p(c9113zb1, 16, 12, f, f);
            C3841eW2 c3841eW2 = AbstractC3385ci.c;
            C2449Xo c2449Xo = C7363sb1.a0;
            C7547tL a = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, p);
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
            C6060nO c6060nO2 = JO.f;
            YQ2.c(to, c6060nO2, a);
            C6060nO c6060nO3 = JO.e;
            YQ2.c(to, c6060nO3, n);
            C6060nO c6060nO4 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO4);
            }
            C6060nO c6060nO5 = JO.d;
            YQ2.c(to, c6060nO5, h);
            C2553Yo c2553Yo = C7363sb1.Y;
            C7562tO2 c7562tO2 = AbstractC3385ci.a;
            C8803yM1 b = AbstractC8553xM1.b(c7562tO2, c2553Yo, to, 48);
            int i2 = to.P;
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
            YQ2.c(to, c6060nO2, b);
            YQ2.c(to, c6060nO3, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO4);
            }
            YQ2.c(to, c6060nO5, h2);
            C1854Rv0 z2 = M03.z();
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC0699Gs0.a(z2, null, d.l(c9113zb1, 18), C1589Ph.c().q, to, 432, 0);
            AbstractC8216w03.a(to, d.l(c9113zb1, 10));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a2 = AbstractC7047rL.a(c3841eW2, c2449Xo, to, 0);
            int i3 = to.P;
            InterfaceC3431ct1 n3 = to.n();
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
            YQ2.c(to, c6060nO2, a2);
            YQ2.c(to, c6060nO3, n3);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                c6060nO = c6060nO4;
                AbstractC4244g8.n(i3, to, i3, c6060nO);
            } else {
                c6060nO = c6060nO4;
            }
            YQ2.c(to, c6060nO5, h3);
            FI fi = this.O;
            String str = fi.b;
            c1589Ph.a();
            C6060nO c6060nO6 = c6060nO;
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to, 0, 0, 65530);
            Context context = (Context) to.l(AndroidCompositionLocals_androidKt.b);
            int i4 = this.P;
            String f2 = p13.f(R.plurals.toolsui_code_file_count, i4, new Object[]{String.valueOf(i4)}, to);
            String e = AbstractC2961b03.e(fi.g, context);
            StringBuilder sb = new StringBuilder();
            AbstractC3637di0.o(sb, fi.d, " · ", f2, " · ");
            sb.append(e);
            String sb2 = sb.toString();
            c1589Ph.a();
            AbstractC2020Tk2.b(sb2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to, 0, 0, 65530);
            to.r(true);
            to.r(true);
            float f3 = 6;
            AbstractC8216w03.a(to, d.f(c9113zb1, f3));
            C8803yM1 b2 = AbstractC8553xM1.b(c7562tO2, c2553Yo, to, 48);
            int i5 = to.P;
            InterfaceC3431ct1 n4 = to.n();
            InterfaceC0216Cb1 h4 = CP0.h(to, c9113zb1);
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
            YQ2.c(to, c6060nO2, b2);
            YQ2.c(to, c6060nO3, n4);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i5))) {
                AbstractC4244g8.n(i5, to, i5, c6060nO6);
            }
            YQ2.c(to, c6060nO5, h4);
            AbstractC6028nG.g(this.Q, null, false, null, null, null, null, null, null, MM.m, to, 805306368, 510);
            AbstractC8216w03.a(to, d.l(c9113zb1, f3));
            AbstractC6028nG.g(this.R, null, !this.S, null, null, null, null, null, null, MM.n, to, 805306368, 506);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC8216w03.a(to, new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true));
            float f4 = 36;
            LU2.a(this.T, d.l(c9113zb1, f4), false, null, null, MM.o, to, 196656, 28);
            LU2.a(this.U, d.l(c9113zb1, f4), false, null, null, MM.p, to, 196656, 28);
            LU2.a(this.V, d.l(c9113zb1, f4), false, null, null, MM.q, to, 196656, 28);
            to.r(true);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}
