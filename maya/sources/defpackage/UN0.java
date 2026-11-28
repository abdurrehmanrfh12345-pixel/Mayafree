package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class UN0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ C8060vO0 Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ InterfaceC7329sT T;
    public final /* synthetic */ C3306cO0 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ List W;
    public final /* synthetic */ XN0 X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ J92 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UN0(int i, long j, C8060vO0 c8060vO0, int i2, boolean z, AS as, C3306cO0 c3306cO0, int i3, ArrayList arrayList, XN0 xn0, String str, InterfaceC1367Nd1 interfaceC1367Nd1) {
        super(3);
        this.O = i;
        this.P = j;
        this.Q = c8060vO0;
        this.R = i2;
        this.S = z;
        this.T = as;
        this.U = c3306cO0;
        this.V = i3;
        this.W = arrayList;
        this.X = xn0;
        this.Y = str;
        this.Z = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        String str;
        C3306cO0 c3306cO0;
        String str2;
        List list;
        boolean z2;
        TO to;
        TO to2;
        boolean z3;
        boolean z4;
        String str3;
        int intValue;
        TO to3 = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
            to3.V();
        } else {
            C9113zb1 c9113zb1 = C9113zb1.b;
            InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.Y, to3, 48);
            int i = to3.P;
            InterfaceC3431ct1 n = to3.n();
            InterfaceC0216Cb1 h = CP0.h(to3, d);
            KO.f.getClass();
            C0995Jo0 c0995Jo0 = JO.b;
            boolean z5 = to3.a instanceof InterfaceC1693Qh;
            Integer num = null;
            if (!z5) {
                AbstractC7216s03.c();
                throw null;
            }
            to3.f0();
            if (to3.O) {
                to3.m(c0995Jo0);
            } else {
                to3.o0();
            }
            C6060nO c6060nO = JO.f;
            YQ2.c(to3, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to3, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to3, i, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to3, c6060nO4, h);
            C8060vO0 c8060vO0 = this.Q;
            PM0 c = c8060vO0.c(BU2.l(this.R, 0, c8060vO0.a - 1));
            int i2 = this.O;
            String h2 = p13.h(R.string.toolsui_ludo_dice_desc, new Object[]{String.valueOf(i2)}, to3);
            EA ea = new EA((AS) this.T, 9);
            long j = this.P;
            boolean z6 = this.S;
            NM0.b(i2, j, c, z6, h2, 0.0f, ea, to3, 0);
            AbstractC8216w03.a(to3, d.p(c9113zb1, 14));
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.g(2), C7363sb1.a0, to3, 6);
            int i3 = to3.P;
            InterfaceC3431ct1 n2 = to3.n();
            InterfaceC0216Cb1 h3 = CP0.h(to3, layoutWeightElement);
            if (!z5) {
                AbstractC7216s03.c();
                throw null;
            }
            to3.f0();
            if (to3.O) {
                to3.m(c0995Jo0);
            } else {
                to3.o0();
            }
            YQ2.c(to3, c6060nO, a);
            YQ2.c(to3, c6060nO2, n2);
            if (to3.O || !TX2.b(to3.Q(), Integer.valueOf(i3))) {
                AbstractC4244g8.n(i3, to3, i3, c6060nO3);
            }
            YQ2.c(to3, c6060nO4, h3);
            C3306cO0 c3306cO02 = this.U;
            boolean c2 = c3306cO02.c();
            List list2 = this.W;
            String str4 = this.Y;
            if (!c2 || c3306cO02.b()) {
                z = false;
                to3.b0(115408359);
                to3.r(false);
                str = null;
            } else {
                J92 j92 = this.Z;
                if (((C8056vN0) j92.getValue()).a) {
                    z = false;
                    str = AT0.m(to3, -273370525, R.string.toolsui_ludo_rolling, to3, false);
                } else {
                    z = false;
                    if (((C8056vN0) j92.getValue()).b) {
                        str = AT0.m(to3, -273367964, R.string.toolsui_proom_sending, to3, false);
                    } else {
                        int i4 = this.V;
                        if (z6 && i4 == 0) {
                            str = AT0.m(to3, -273364988, R.string.toolsui_ludo_roll_now, to3, false);
                        } else if (z6) {
                            to3.b0(-273362471);
                            str = p13.h(R.string.toolsui_ludo_pick_token, new Object[]{String.valueOf(i4)}, to3);
                            to3.r(false);
                        } else if (!c3306cO02.j || i4 == 0) {
                            to3.b0(-273355699);
                            int i5 = c8060vO0.c;
                            str = p13.h(R.string.toolsui_proom_turn_theirs, new Object[]{(i5 < 0 || i5 > TK.l(list2)) ? str4 : list2.get(i5)}, to3);
                            to3.r(false);
                        } else {
                            to3.b0(-273358791);
                            str = p13.h(R.string.toolsui_ludo_pick_token, new Object[]{String.valueOf(i4)}, to3);
                            to3.r(false);
                        }
                    }
                }
            }
            to3.b0(-273351810);
            if (str != null) {
                str2 = str4;
                list = list2;
                c3306cO0 = c3306cO02;
                AbstractC2020Tk2.b(str, null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.t, to3, 0, 1572864, 65530);
                to = to3;
                z2 = false;
            } else {
                c3306cO0 = c3306cO02;
                str2 = str4;
                list = list2;
                z2 = z;
                to = to3;
            }
            to.r(z2);
            to.b0(-273348711);
            XN0 xn0 = this.X;
            if (xn0 != null && xn0.d) {
                String str5 = xn0.c;
                if (!TX2.b(str5, c3306cO0.c)) {
                    Integer k = AbstractC2292Wa2.k(10, AbstractC1564Pa2.s0(str5).toString());
                    if (k != null && (intValue = k.intValue()) >= 0 && intValue < 4) {
                        num = k;
                    }
                    if (num == null || (str3 = (String) SK.N(num.intValue(), list)) == null) {
                        str3 = str2;
                    }
                    TO to4 = to;
                    AbstractC2020Tk2.b(p13.h(R.string.toolsui_proom_last_by_maya, new Object[]{str3}, to), null, C0651Gg0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.M, to4, 0, 1572864, 65530);
                    to2 = to4;
                    z4 = true;
                    z3 = false;
                    AbstractC8232w42.k(to2, z3, z4, z4);
                }
            }
            to2 = to;
            z3 = z2;
            z4 = true;
            AbstractC8232w42.k(to2, z3, z4, z4);
        }
        return C0589Fq2.a;
    }
}
