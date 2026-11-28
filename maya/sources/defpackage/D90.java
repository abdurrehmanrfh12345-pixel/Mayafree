package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class D90 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8610xa2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ D90(C8610xa2 c8610xa2, int i) {
        super(3);
        this.O = i;
        this.P = c8610xa2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        long j;
        long j2;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    C1854Rv0 K = M03.K();
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC0699Gs0.a(K, null, d.l(c9113zb1, 18), 0L, to, 432, 8);
                    AbstractC8216w03.a(to, d.p(c9113zb1, 6));
                    AbstractC2020Tk2.b(p13.g(this.P != null ? R.string.settings_safety_faces_rescan_mine : R.string.settings_safety_faces_add_mine, to), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 0, 0, 131070);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    C2553Yo c2553Yo = C7363sb1.Y;
                    C9113zb1 c9113zb12 = C9113zb1.b;
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to2, 48);
                    int i = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, c9113zb12);
                    KO.f.getClass();
                    C0995Jo0 c0995Jo0 = JO.b;
                    boolean z = to2.a instanceof InterfaceC1693Qh;
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    C6060nO c6060nO = JO.f;
                    YQ2.c(to2, c6060nO, b);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to2, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to2, i, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to2, c6060nO4, h);
                    C1854Rv0 i2 = M03.i();
                    C8610xa2 c8610xa2 = this.P;
                    if (c8610xa2 != null) {
                        C1589Ph.a.a();
                        j = C1589Ph.c().k;
                    } else {
                        C1589Ph.a.a();
                        j = C1589Ph.c().r;
                    }
                    AbstractC0699Gs0.a(i2, null, null, j, to2, 48, 4);
                    AbstractC8216w03.a(to2, d.p(c9113zb12, 10));
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i3 = to2.P;
                    InterfaceC3431ct1 n2 = to2.n();
                    InterfaceC0216Cb1 h2 = CP0.h(to2, c9113zb12);
                    if (!z) {
                        AbstractC7216s03.c();
                        throw null;
                    }
                    to2.f0();
                    if (to2.O) {
                        to2.m(c0995Jo0);
                    } else {
                        to2.o0();
                    }
                    YQ2.c(to2, c6060nO, a);
                    YQ2.c(to2, c6060nO2, n2);
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i3))) {
                        AbstractC4244g8.n(i3, to2, i3, c6060nO3);
                    }
                    YQ2.c(to2, c6060nO4, h2);
                    String g = p13.g(R.string.settings_safety_faces_add_person, to2);
                    if (c8610xa2 != null) {
                        C1589Ph.a.a();
                        j2 = C1589Ph.c().p;
                    } else {
                        C1589Ph.a.a();
                        j2 = C1589Ph.c().r;
                    }
                    AbstractC2020Tk2.b(g, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.x(), to2, 0, 0, 65530);
                    String g2 = p13.g(c8610xa2 != null ? R.string.settings_safety_faces_add_person_sub : R.string.settings_safety_faces_add_person_need_owner, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g2, null, C1589Ph.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.I(13.0f, 18.0f, C3370ce0.S, 0.0f), to2, 0, 0, 65530);
                    to2.r(true);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }
}
