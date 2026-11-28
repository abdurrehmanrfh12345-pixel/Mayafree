package defpackage;

import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* renamed from: yg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8882yg0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ J92 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8882yg0(InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(3);
        this.O = i;
        this.P = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    J92 j92 = this.P;
                    AbstractC0699Gs0.a(LR2.c(j92) ? M03.r0() : M03.q0(), null, d.l(C9113zb1.b, AbstractC0443Eg0.l), ((Boolean) j92.getValue()).booleanValue() ? C0651Gg0.i : C0651Gg0.k, to, 432, 0);
                }
                return C0589Fq2.a;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC5833mT2.h(p13.g(R.string.toolsui_play_room_accept_failed, to2), null, false, true, AbstractC0547Fg0.a0, null, to2, 27648, 38);
                    C2275Vw1 c2275Vw1 = (C2275Vw1) this.P.getValue();
                    AbstractC4701hx1 abstractC4701hx1 = c2275Vw1 != null ? c2275Vw1.b : null;
                    to2.b0(1870331181);
                    String l = abstractC4701hx1 != null ? YS2.l(abstractC4701hx1, to2) : null;
                    to2.r(false);
                    YS2.c(l, true, to2, 48, 0);
                }
                return C0589Fq2.a;
        }
    }
}
