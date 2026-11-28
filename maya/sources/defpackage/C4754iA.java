package defpackage;

import androidx.compose.foundation.layout.a;
import com.getmaya.android.R;

/* renamed from: iA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4754iA extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4754iA(String str, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(3);
        this.O = i;
        this.P = str;
        this.Q = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                ((Number) obj3).intValue();
                InterfaceC0216Cb1 n = a.n(androidx.compose.foundation.a.b(LZ2.f(C9113zb1.b, AbstractC6304oM1.b(16)), AbstractC5216k03.d(3424326154L), PO2.a), 18, 8);
                I61 e = AbstractC5426kr.e(C7363sb1.O, false);
                int i = to.P;
                InterfaceC3431ct1 n2 = to.n();
                InterfaceC0216Cb1 h = CP0.h(to, n);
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
                YQ2.c(to, JO.e, n2);
                C6060nO c6060nO = JO.g;
                if (to.O || !TX2.b(to.Q(), Integer.valueOf(i))) {
                    AbstractC4244g8.n(i, to, i, c6060nO);
                }
                YQ2.c(to, JO.d, h);
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                String str = (String) interfaceC1367Nd1.getValue();
                if (str == null) {
                    str = "";
                }
                AbstractC2020Tk2.b(str, null, AbstractC5216k03.d(TX2.b((String) interfaceC1367Nd1.getValue(), this.P) ? 4294937216L : 4294959234L), UO2.e(30), null, C3370ce0.W, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, to, 199680, 0, 131026);
                to.r(true);
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    String g = p13.g(((Boolean) this.Q.getValue()).booleanValue() ? R.string.settings_voice_common_listening : TX2.b(this.P, "other") ? R.string.settings_voice_guardian_test_other : R.string.settings_voice_guardian_test_voice, to2);
                    C1589Ph.a.a();
                    AbstractC2020Tk2.b(g, null, C1589Ph.c().k, 0L, null, C3370ce0.U, null, 0L, null, null, 0L, 0, false, 1, 0, null, null, to2, 196608, 3072, 122842);
                }
                return C0589Fq2.a;
        }
    }
}
