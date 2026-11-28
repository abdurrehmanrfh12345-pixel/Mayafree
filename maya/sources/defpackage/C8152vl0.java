package defpackage;

import androidx.compose.foundation.layout.d;

/* renamed from: vl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8152vl0 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8152vl0(String str, int i, boolean z) {
        super(3);
        this.O = i;
        this.P = z;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        boolean z = this.P;
        switch (this.O) {
            case 0:
                TO to = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to.F()) {
                    to.V();
                } else {
                    L62 l62 = C7402sl0.a;
                    C1854Rv0 c1854Rv0 = (C1854Rv0) C7402sl0.c.getValue();
                    long j = z ? C0651Gg0.p : C0651Gg0.k;
                    C9113zb1 c9113zb1 = C9113zb1.b;
                    AbstractC0699Gs0.a(c1854Rv0, null, d.l(c9113zb1, AbstractC0443Eg0.K), j, to, 432, 0);
                    AbstractC8216w03.a(to, d.p(c9113zb1, 10));
                    AbstractC8582xT2.b(this.Q, AbstractC0547Fg0.g, z ? C0651Gg0.p : C0651Gg0.k, null, 0, 0L, to, 48, 56);
                }
                return c0589Fq2;
            default:
                TO to2 = (TO) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && to2.F()) {
                    to2.V();
                } else {
                    AbstractC2020Tk2.b(this.Q, null, z ? C0651Gg0.z : C0651Gg0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0547Fg0.G, to2, 0, 1572864, 65530);
                }
                return c0589Fq2;
        }
    }
}
