package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.Iterator;

/* renamed from: nF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6024nF extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0751Hf0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6024nF(int i, C9084zU0 c9084zU0) {
        super(3);
        this.P = i;
        this.Q = c9084zU0;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC2020Tk2.b(p13.g(R.string.toolsui_chess_promote, to), null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.t, to, 0, 1572864, 65530);
                    C2525Yh g = AbstractC3385ci.g(8);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C8803yM1 b = AbstractC8553xM1.b(g, C7363sb1.X, to, 6);
                    int i = to.P;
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
                    YQ2.c(to, JO.f, b);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    to.b0(1781596984);
                    Iterator it = TK.m(5, 4, 3, 2).iterator();
                    while (it.hasNext()) {
                        int intValue = ((Number) it.next()).intValue();
                        InterfaceC0216Cb1 l = d.l(c9113zb1, 60);
                        float f = AbstractC0443Eg0.p1;
                        InterfaceC0216Cb1 c = BX2.c(1, C0651Gg0.h, a.b(LZ2.f(l, AbstractC6304oM1.b(f)), C0651Gg0.c, PO2.a), AbstractC6304oM1.b(f));
                        to.b0(1781610587);
                        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.Q;
                        boolean g2 = to.g(interfaceC0543Ff0) | to.e(intValue);
                        Object Q = to.Q();
                        C0767Hj0 c0767Hj0 = OO.a;
                        if (g2 || Q == c0767Hj0) {
                            Q = new C5524lF(intValue, 0, (A1) interfaceC0543Ff0);
                            to.l0(Q);
                        }
                        to.r(false);
                        InterfaceC0216Cb1 e = a.e(c, false, null, null, (InterfaceC0439Ef0) Q, 7);
                        I61 e2 = AbstractC5426kr.e(C7363sb1.S, false);
                        int i2 = to.P;
                        InterfaceC3431ct1 n2 = to.n();
                        InterfaceC0216Cb1 h2 = CP0.h(to, e);
                        KO.f.getClass();
                        C0995Jo0 c0995Jo02 = JO.b;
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
                        YQ2.c(to, JO.f, e2);
                        YQ2.c(to, JO.e, n2);
                        C6060nO c6060nO2 = JO.g;
                        if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                            AbstractC4244g8.n(i2, to, i2, c6060nO2);
                        }
                        YQ2.c(to, JO.d, h2);
                        InterfaceC0216Cb1 l2 = d.l(c9113zb1, 52);
                        to.b0(1202833591);
                        int i3 = this.P;
                        boolean e3 = to.e(i3) | to.e(intValue);
                        Object Q2 = to.Q();
                        if (e3 || Q2 == c0767Hj0) {
                            Q2 = new C5774mF(i3, intValue);
                            to.l0(Q2);
                        }
                        to.r(false);
                        FY2.a(l2, (InterfaceC0543Ff0) Q2, to, 6);
                        to.r(true);
                    }
                    to.r(false);
                    to.r(true);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C1854Rv0 A = M03.A();
                    String g3 = p13.g(R.string.settings_core_hub_connectors_title, to2);
                    String g4 = p13.g(R.string.settings_core_hub_connectors_sub, to2);
                    to2.b0(1454548672);
                    int i4 = this.P;
                    String h3 = i4 > 0 ? p13.h(R.string.settings_core_hub_connectors_count, new Object[]{String.valueOf(i4)}, to2) : null;
                    to2.r(false);
                    AbstractC5106jZ2.j(A, g3, (InterfaceC0439Ef0) this.Q, null, g4, h3, 0L, false, "page.connectors", to2, 113246208, 72);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6024nF(A1 a1, int i) {
        super(3);
        this.Q = a1;
        this.P = i;
    }
}
