package defpackage;

import androidx.compose.foundation.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: eA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3750eA extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3750eA(String str, int i, boolean z) {
        super(3);
        this.O = i;
        this.P = z;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        TO to = (TO) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 f = LZ2.f(d.l(C9113zb1.b, 11), AbstractC6304oM1.a);
            int i = this.O;
            AbstractC5426kr.a(a.b(f, AbstractC5216k03.d(i == 0 ? 4294373087L : 4280689441L), PO2.a), to, 0);
            String g = p13.g(i == 0 ? R.string.toolsui_carrom_white : R.string.toolsui_carrom_black, to);
            C6655pl2 c6655pl2 = AbstractC0547Fg0.M;
            AbstractC2020Tk2.b(g, null, C0651Gg0.j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, c6655pl2, to, 0, 1575936, 57338);
            TO to2 = to;
            to2.b0(-175372014);
            if (this.P) {
                AbstractC2020Tk2.b(p13.g(R.string.toolsui_play_offline, to2), null, C0651Gg0.z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, c6655pl2, to2, 0, 1575936, 57338);
                to2 = to2;
            }
            to2.r(false);
            String str = this.Q;
            if (str != null) {
                AbstractC2020Tk2.b(str, null, C0651Gg0.q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c6655pl2, to2, 0, 1575984, 55290);
            }
        }
        return C0589Fq2.a;
    }
}
