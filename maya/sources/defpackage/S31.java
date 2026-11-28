package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class S31 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S31(long j, Object obj, int i) {
        super(3);
        this.O = i;
        this.P = j;
        this.Q = obj;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j;
        long j2 = this.P;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj4 = this.Q;
        C9113zb1 c9113zb1 = C9113zb1.b;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C9169zp1 c9169zp1 = AbstractC1429Nt.a;
                    C1325Mt a = AbstractC1429Nt.a(this.P, 0L, 0L, 0L, to, 14);
                    InterfaceC0216Cb1 d = d.d(c9113zb1, 1.0f);
                    to.b0(1976710092);
                    Object Q = to.Q();
                    if (Q == OO.a) {
                        Q = new ON0((InterfaceC1367Nd1) obj4, 25);
                        to.l0(Q);
                    }
                    to.r(false);
                    AbstractC6028nG.c((InterfaceC0439Ef0) Q, d, false, null, a, null, null, null, null, AbstractC8055vN.b, to, 805306422, 492);
                }
                return c0589Fq2;
            case 1:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC0216Cb1 n = a.n(c9113zb1, 12, 10);
                    C7547tL a2 = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, n);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    if (!(to2.a instanceof InterfaceC1693Qh)) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, JO.f, a2);
                    YQ2.c(to2, JO.e, n2);
                    C6060nO c6060nO = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to2, i, c6060nO);
                    }
                    YQ2.c(to2, JO.d, h);
                    String h2 = p13.h(R.string.settings_voice_subagents_plan_name, new Object[]{"DeepSeek flash"}, to2);
                    C1589Ph c1589Ph = C1589Ph.a;
                    c1589Ph.a();
                    AbstractC2020Tk2.b(h2, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(14.0f, 20.0f, C3370ce0.R, 0.0f), to2, 0, 0, 65530);
                    String g = p13.g(R.string.settings_voice_subagents_plan_note, to2);
                    c1589Ph.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                    J92 j92 = (J92) obj4;
                    String g2 = p13.g(((C5197jw1) j92.getValue()).a.f(j2) ? R.string.settings_voice_subagents_plan_idle : R.string.settings_voice_subagents_plan_in_use, to2);
                    if (((C5197jw1) j92.getValue()).a.f(j2)) {
                        c1589Ph.a();
                        j = C1589Ph.c().m;
                    } else {
                        c1589Ph.a();
                        j = C1589Ph.c().q;
                    }
                    AbstractC2020Tk2.b(g2, null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to2, 0, 0, 65530);
                    to2.r(true);
                }
                return c0589Fq2;
            default:
                TO to3 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to3.F()) {
                    to3.V();
                } else {
                    AbstractC8216w03.a(to3, d.f(c9113zb1, 4));
                    FU2.b(j2, (InterfaceC0439Ef0) obj4, to3, 0);
                }
                return c0589Fq2;
        }
    }
}
