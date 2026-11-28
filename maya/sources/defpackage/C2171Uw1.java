package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import java.util.List;

/* renamed from: Uw1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2171Uw1 extends AbstractC5016jD0 implements InterfaceC1167Lf0 {
    public final /* synthetic */ List O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0543Ff0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2171Uw1(List list, boolean z, String str, InterfaceC0543Ff0 interfaceC0543Ff0) {
        super(4);
        this.O = list;
        this.P = z;
        this.Q = str;
        this.R = interfaceC0543Ff0;
    }

    @Override // defpackage.InterfaceC1167Lf0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        TE0 te0 = (TE0) obj;
        int intValue = ((Number) obj2).intValue();
        TO to = (TO) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i = (to.g(te0) ? 4 : 2) | intValue2;
        } else {
            i = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i |= to.e(intValue) ? 32 : 16;
        }
        if ((i & 147) == 146 && to.F()) {
            to.V();
        } else {
            String str = (String) this.O.get(intValue);
            to.b0(-1434795143);
            InterfaceC0216Cb1 b = a.b(d.l(C9113zb1.b, AbstractC0443Eg0.V0), C0651Gg0.c, AbstractC6304oM1.a);
            JL1 jl1 = new JL1(0);
            to.b0(369365244);
            InterfaceC0543Ff0 interfaceC0543Ff0 = this.R;
            boolean g = to.g(interfaceC0543Ff0) | to.g(str);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new C2642Zk0(2, str, interfaceC0543Ff0);
                to.l0(Q);
            }
            to.r(false);
            InterfaceC0216Cb1 a = CP0.a(b, new G4(this.P, this.Q, jl1, (InterfaceC0439Ef0) Q));
            I61 e = AbstractC5426kr.e(C7363sb1.S, false);
            int i2 = to.P;
            InterfaceC3431ct1 n = to.n();
            InterfaceC0216Cb1 h = CP0.h(to, a);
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
            if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                AbstractC4244g8.n(i2, to, i2, c6060nO);
            }
            YQ2.c(to, JO.d, h);
            AbstractC2020Tk2.b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.W, to, 0, 1572864, 65534);
            to.r(true);
            to.r(false);
        }
        return C0589Fq2.a;
    }
}
