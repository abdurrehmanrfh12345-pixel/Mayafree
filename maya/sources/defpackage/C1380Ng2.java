package defpackage;

import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;

/* renamed from: Ng2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1380Ng2 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ UJ0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1380Ng2(UJ0 uj0, int i) {
        super(3);
        this.O = i;
        this.P = uj0;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    AbstractC1073Kh2.f(0, to, p13.h(R.string.toolsui_term_dropped, new Object[]{String.valueOf(this.P.l)}, to));
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC0216Cb1 q = a.q(C9113zb1.b, 0.0f, 4, 0.0f, 10, 5);
                    C7547tL a = AbstractC7047rL.a(AbstractC3385ci.c, C7363sb1.a0, to2, 0);
                    int i = to2.P;
                    InterfaceC3431ct1 n = to2.n();
                    InterfaceC0216Cb1 h = CP0.h(to2, q);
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
                    YQ2.c(to2, JO.f, a);
                    YQ2.c(to2, JO.e, n);
                    C6060nO c6060nO = JO.g;
                    if (to2.O || !TX2.b(to2.Q(), Integer.valueOf(i))) {
                        AbstractC4244g8.n(i, to2, i, c6060nO);
                    }
                    YQ2.c(to2, JO.d, h);
                    UJ0 uj0 = this.P;
                    AbstractC1073Kh2.b(uj0.f, uj0.g, uj0.h, to2, 0);
                    to2.r(true);
                }
                return C0589Fq2.a;
        }
    }
}
