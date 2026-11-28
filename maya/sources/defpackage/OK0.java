package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class OK0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;
    public final /* synthetic */ InterfaceC1367Nd1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OK0(C3299cM1 c3299cM1, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z, InterfaceC0439Ef0 interfaceC0439Ef02, InterfaceC1367Nd1 interfaceC1367Nd1, C0204By1 c0204By1, C2663Zp1 c2663Zp1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(2);
        this.S = c3299cM1;
        this.T = interfaceC0439Ef0;
        this.P = z;
        this.U = interfaceC0439Ef02;
        this.V = interfaceC1367Nd1;
        this.W = c0204By1;
        this.X = c2663Zp1;
        this.Q = interfaceC1367Nd12;
        this.R = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C2525Yh g = AbstractC3385ci.g(10);
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C7547tL a = AbstractC7047rL.a(g, C7363sb1.a0, to, 6);
                    int i = to.P;
                    InterfaceC3431ct1 n = to.n();
                    InterfaceC0216Cb1 h = CP0.h(to, c9113zb1);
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
                    YQ2.c(to, JO.f, a);
                    YQ2.c(to, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO);
                    }
                    YQ2.c(to, JO.d, h);
                    YS2.a((C2379Ww1) ((J92) this.V).getValue(), new C7878uf0((C0204By1) this.W, 2), null, to, 0);
                    if (((C3299cM1) this.S) != null) {
                        to.b0(-1069879305);
                        AbstractC8082vT2.d(p13.g(R.string.toolsui_plobby_have_room, to), null, false, to, 0, 6);
                        AbstractC8582xT2.f(p13.g(R.string.toolsui_plobby_go_room, to), (InterfaceC0439Ef0) this.T, AbstractC2018Tk0.l, d.d(c9113zb1, 1.0f), false, false, a.b(0.0f, 12, 1), to, 1576320, 48);
                        to.r(false);
                    } else if (this.P) {
                        to.b0(-1069553185);
                        AbstractC8082vT2.d(p13.g(R.string.toolsui_plobby_unsupported, to), null, true, to, 384, 2);
                        AbstractC8582xT2.f(p13.g(R.string.toolsui_plobby_open_friends, to), (InterfaceC0439Ef0) this.U, AbstractC2018Tk0.l, d.d(c9113zb1, 1.0f), false, false, a.b(0.0f, 12, 1), to, 1576320, 48);
                        to.r(false);
                    } else {
                        to.b0(-1069198235);
                        List list = FK0.a;
                        ArrayList arrayList = new ArrayList(UK.t(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new C3649dl0(String.valueOf(((Number) it.next()).intValue()), null));
                        }
                        List list2 = FK0.a;
                        C2663Zp1 c2663Zp1 = (C2663Zp1) this.X;
                        int indexOf = list2.indexOf(Integer.valueOf(c2663Zp1.h()));
                        int i2 = indexOf < 0 ? 0 : indexOf;
                        to.b0(-1419959519);
                        Object Q = to.Q();
                        if (Q == OO.a) {
                            Q = new C6136nh(6, c2663Zp1);
                            to.l0(Q);
                        }
                        to.r(false);
                        AbstractC5833mT2.c(arrayList, i2, (InterfaceC0543Ff0) Q, null, AbstractC0547Fg0.n, to, 24968, 8);
                        AbstractC8082vT2.d(p13.g(R.string.toolsui_plobby_size_note, to), null, false, to, 0, 6);
                        to.b0(-1419953956);
                        if (((Boolean) this.Q.getValue()).booleanValue()) {
                            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.g(8), C7363sb1.Y, to, 54);
                            int i3 = to.P;
                            InterfaceC3431ct1 n2 = to.n();
                            InterfaceC0216Cb1 h2 = CP0.h(to, c9113zb1);
                            KO.f.getClass();
                            C0995Jo0 c0995Jo02 = JO.b;
                            if (!z3) {
                                AbstractC7216s03.c();
                                throw null;
                            }
                            to.f0();
                            if (to.O) {
                                to.m(c0995Jo02);
                            } else {
                                to.o0();
                            }
                            YQ2.c(to, JO.f, b);
                            YQ2.c(to, JO.e, n2);
                            C6060nO c6060nO2 = JO.g;
                            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i3))) {
                                AbstractC4244g8.n(i3, to, i3, c6060nO2);
                            }
                            YQ2.c(to, JO.d, h2);
                            AbstractC5833mT2.o(null, to, 0);
                            AbstractC2020Tk2.b(p13.g(R.string.toolsui_plobby_opening, to), null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.J, to, 0, 1572864, 65530);
                            z = true;
                            to.r(true);
                            z2 = false;
                        } else {
                            z = true;
                            z2 = false;
                        }
                        to.r(z2);
                        AbstractC4701hx1 abstractC4701hx1 = (AbstractC4701hx1) this.R.getValue();
                        if (abstractC4701hx1 != null) {
                            AbstractC8082vT2.d(PZ2.v(abstractC4701hx1, to), null, true, to, 384, 2);
                        }
                        to.r(z2);
                        to.r(z);
                    }
                    z = true;
                    to.r(z);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC1367Nd1 interfaceC1367Nd1 = this.X;
                    AS as = (AS) ((InterfaceC7329sT) this.S);
                    boolean z4 = this.P;
                    RX2.c(new PF2(z4, as, (C6986r52) this.T, (C6986r52) this.U, (C6986r52) this.V, (Context) this.W, this.Q, this.R, interfaceC1367Nd1), null, false, null, null, null, null, null, null, AbstractC1416Np2.o(-1938810288, to2, new C8135vh(z4, 6)), to2, 805306368, 510);
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OK0(boolean z, AS as, C6986r52 c6986r52, C6986r52 c6986r522, C6986r52 c6986r523, Context context, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13) {
        super(2);
        this.P = z;
        this.S = as;
        this.T = c6986r52;
        this.U = c6986r522;
        this.V = c6986r523;
        this.W = context;
        this.Q = interfaceC1367Nd1;
        this.R = interfaceC1367Nd12;
        this.X = interfaceC1367Nd13;
    }
}
