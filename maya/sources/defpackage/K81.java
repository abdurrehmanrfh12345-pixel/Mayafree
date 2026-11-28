package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* loaded from: classes.dex */
public final class K81 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ InterfaceC0439Ef0 O;
    public final /* synthetic */ C4686ht2 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K81(InterfaceC0439Ef0 interfaceC0439Ef0, C4686ht2 c4686ht2, String str, int i, long j) {
        super(3);
        this.O = interfaceC0439Ef0;
        this.P = c4686ht2;
        this.Q = str;
        this.R = i;
        this.S = j;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            C2553Yo c2553Yo = C7363sb1.Y;
            C9113zb1 c9113zb1 = C9113zb1.b;
            C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, c2553Yo, to, 48);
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
            C6060nO c6060nO = JO.f;
            YQ2.c(to, c6060nO, b);
            C6060nO c6060nO2 = JO.e;
            YQ2.c(to, c6060nO2, n);
            C6060nO c6060nO3 = JO.g;
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                AbstractC4244g8.n(i, to, i, c6060nO3);
            }
            C6060nO c6060nO4 = JO.d;
            YQ2.c(to, c6060nO4, h);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(BU2.h(1.0f, Float.MAX_VALUE), true);
            C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to, 0);
            int i2 = to.P;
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
            YQ2.c(to, c6060nO, a);
            YQ2.c(to, c6060nO2, n2);
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO3);
            }
            YQ2.c(to, c6060nO4, h2);
            C4686ht2 c4686ht2 = this.P;
            String str = c4686ht2.b;
            C1589Ph c1589Ph = C1589Ph.a;
            c1589Ph.a();
            AbstractC2020Tk2.b(str, null, C1589Ph.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.z(), to, 0, 0, 65530);
            AbstractC8216w03.a(to, d.f(c9113zb1, 4));
            AbstractC2020Tk2.b(p13.h(R.string.shell_yaad_doc_sub, new Object[]{this.Q, String.valueOf(c4686ht2.h), String.valueOf(this.R)}, to), null, ZK.b(0.85f, this.S), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C1779Rc1.D(), to, 0, 0, 65530);
            to.r(true);
            String g = p13.g(R.string.shell_common_delete, to);
            c1589Ph.a();
            AbstractC2127Ul1.g(g, C1589Ph.c().q, this.O, to, 0);
            to.r(true);
        }
        return C0589Fq2.a;
    }
}
