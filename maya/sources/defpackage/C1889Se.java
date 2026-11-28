package defpackage;

import androidx.compose.foundation.layout.d;

/* renamed from: Se, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1889Se extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ OD2 O;
    public final /* synthetic */ float P;
    public final /* synthetic */ C2907an2 Q;
    public final /* synthetic */ InterfaceC0959Jf0 R;
    public final /* synthetic */ C6655pl2 S;
    public final /* synthetic */ boolean T = true;
    public final /* synthetic */ InterfaceC0959Jf0 U;
    public final /* synthetic */ InterfaceC0959Jf0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1889Se(OD2 od2, float f, C2907an2 c2907an2, C5802mM c5802mM, C6655pl2 c6655pl2, InterfaceC0959Jf0 interfaceC0959Jf0, C5802mM c5802mM2) {
        super(2);
        this.O = od2;
        this.P = f;
        this.Q = c2907an2;
        this.R = c5802mM;
        this.S = c6655pl2;
        this.U = interfaceC0959Jf0;
        this.V = c5802mM2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        TO to = (TO) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && to.F()) {
            to.V();
        } else {
            InterfaceC0216Cb1 h = d.h(LZ2.g(AbstractC6523pE2.a(C9113zb1.b, this.O)), 0.0f, this.P, 1);
            boolean g = to.g(null);
            Object Q = to.Q();
            if (g || Q == OO.a) {
                Q = new Object();
                to.l0(Q);
            }
            C1961Sw c1961Sw = (C1961Sw) Q;
            C2907an2 c2907an2 = this.Q;
            long j = c2907an2.c;
            C2317Wh c2317Wh = AbstractC3385ci.e;
            AbstractC2513Ye.c(h, c1961Sw, j, c2907an2.d, c2907an2.e, (C5802mM) this.R, this.S, c2317Wh, this.T ? c2317Wh : AbstractC3385ci.a, this.U, (C5802mM) this.V, to, 113246208, 3126);
        }
        return C0589Fq2.a;
    }
}
