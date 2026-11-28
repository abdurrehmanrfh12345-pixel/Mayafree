package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: fA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4001fA extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4001fA(int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = i;
        this.Q = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        long j;
        switch (this.O) {
            case 0:
                TO to = (TO) obj;
                if ((((Number) obj2).intValue() & 11) == 2 && to.F()) {
                    to.V();
                } else {
                    C2449Xo c2449Xo = C7363sb1.c0;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, c2449Xo, to, 48);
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
                    YQ2.c(to, c6060nO, a);
                    C6060nO c6060nO2 = JO.e;
                    YQ2.c(to, c6060nO2, n);
                    C6060nO c6060nO3 = JO.g;
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to, i, c6060nO3);
                    }
                    C6060nO c6060nO4 = JO.d;
                    YQ2.c(to, c6060nO4, h);
                    C8803yM1 b = AbstractC8553xM1.b(AbstractC3385ci.a, C7363sb1.X, to, 0);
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
                    YQ2.c(to, c6060nO, b);
                    YQ2.c(to, c6060nO2, n2);
                    if (to.O || !TX2.b(to.Q(), Integer.valueOf(i2))) {
                        AbstractC4244g8.n(i2, to, i2, c6060nO3);
                    }
                    YQ2.c(to, c6060nO4, h2);
                    to.b0(684198392);
                    int i3 = 0;
                    while (true) {
                        int i4 = this.P;
                        if (i3 < 9) {
                            InterfaceC0216Cb1 f = LZ2.f(d.l(a.m(c9113zb1, 1), 9), AbstractC6304oM1.a);
                            if (i3 < i4) {
                                j = AbstractC5216k03.d(this.Q == 0 ? 4293516484L : 4282004786L);
                            } else {
                                j = C0651Gg0.c;
                            }
                            AbstractC5426kr.a(androidx.compose.foundation.a.b(f, j, PO2.a), to, 0);
                            i3++;
                        } else {
                            to.r(false);
                            to.r(true);
                            AbstractC2020Tk2.b(p13.h(R.string.toolsui_carrom_score, new Object[]{String.valueOf(i4)}, to), null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, AbstractC0547Fg0.N, to, 0, 1575936, 57338);
                            to.r(true);
                        }
                    }
                }
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                AbstractC8375we1.c(this.P, LU2.h(this.Q | 1), (TO) obj);
                return C0589Fq2.a;
        }
    }
}
