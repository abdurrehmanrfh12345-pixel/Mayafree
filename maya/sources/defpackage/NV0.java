package defpackage;

/* loaded from: classes.dex */
public final class NV0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ String P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;
    public final /* synthetic */ InterfaceC0216Cb1 R;
    public final /* synthetic */ C1854Rv0 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ long U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ NV0(String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, C1854Rv0 c1854Rv0, boolean z, long j, int i, int i2, int i3) {
        super(2);
        this.O = i3;
        this.P = str;
        this.Q = interfaceC0439Ef0;
        this.R = interfaceC0216Cb1;
        this.S = c1854Rv0;
        this.T = z;
        this.U = j;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.V | 1);
                boolean z = this.T;
                long j = this.U;
                OV0.a(this.P, this.Q, this.R, this.S, z, j, (TO) obj, h, this.W);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.V | 1);
                boolean z2 = this.T;
                long j2 = this.U;
                OV0.a(this.P, this.Q, this.R, this.S, z2, j2, (TO) obj, h2, this.W);
                return C0589Fq2.a;
            case 2:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.V | 1);
                boolean z3 = this.T;
                long j3 = this.U;
                OV0.c(this.P, this.Q, this.R, this.S, z3, j3, (TO) obj, h3, this.W);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h4 = LU2.h(this.V | 1);
                boolean z4 = this.T;
                long j4 = this.U;
                OV0.c(this.P, this.Q, this.R, this.S, z4, j4, (TO) obj, h4, this.W);
                return C0589Fq2.a;
        }
    }
}
