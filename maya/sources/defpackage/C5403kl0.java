package defpackage;

/* renamed from: kl0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5403kl0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C6655pl2 T;
    public final /* synthetic */ ZK U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5403kl0(String str, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, boolean z2, C6655pl2 c6655pl2, ZK zk, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = str;
        this.Q = interfaceC0216Cb1;
        this.R = z;
        this.S = z2;
        this.T = c6655pl2;
        this.U = zk;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.V | 1);
                C6655pl2 c6655pl2 = this.T;
                ZK zk = this.U;
                AbstractC5833mT2.h(this.P, this.Q, this.R, this.S, c6655pl2, zk, (TO) obj, h, this.W);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.V | 1);
                C6655pl2 c6655pl22 = this.T;
                ZK zk2 = this.U;
                AbstractC5833mT2.h(this.P, this.Q, this.R, this.S, c6655pl22, zk2, (TO) obj, h2, this.W);
                return C0589Fq2.a;
        }
    }
}
