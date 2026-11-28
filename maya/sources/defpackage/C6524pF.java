package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: pF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6524pF extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6524pF(int i, boolean z) {
        super(3);
        this.P = i;
        this.Q = z;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else if (this.Q) {
                    to.b0(786856659);
                    AbstractC0699Gs0.a(M03.q(), null, d.l(C9113zb1.b, 20), C0651Gg0.s, to, 432, 0);
                    to.r(false);
                } else {
                    to.b0(786955239);
                    AbstractC2020Tk2.b(String.valueOf(this.P + 1), null, C0651Gg0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.Z, to, 0, 1572864, 65530);
                    to.r(false);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    InterfaceC0216Cb1 f = LZ2.f(d.l(C9113zb1.b, 10), AbstractC6304oM1.a);
                    int i = this.P;
                    AbstractC5426kr.a(a.b(f, i == 0 ? AbstractC7023rF.a : AbstractC7023rF.b, PO2.a), to2, 0);
                    String g = p13.g(i == 0 ? R.string.toolsui_proom_white : R.string.toolsui_proom_black, to2);
                    C6655pl2 c6655pl2 = AbstractC0547Fg0.M;
                    AbstractC2020Tk2.b(g, null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, c6655pl2, to2, 0, 1575936, 57338);
                    if (this.Q) {
                        AbstractC2020Tk2.b(p13.g(R.string.toolsui_play_offline, to2), null, C0651Gg0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, c6655pl2, to2, 0, 1575936, 57338);
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6524pF(boolean z, int i) {
        super(3);
        this.Q = z;
        this.P = i;
    }
}
