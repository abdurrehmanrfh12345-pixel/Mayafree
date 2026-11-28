package defpackage;

/* renamed from: eG, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3774eG extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ InterfaceC0439Ef0 P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ C1854Rv0 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3774eG(String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, C1854Rv0 c1854Rv0, boolean z2, boolean z3, int i, int i2) {
        super(2);
        this.O = str;
        this.P = interfaceC0439Ef0;
        this.Q = interfaceC0216Cb1;
        this.R = z;
        this.S = c1854Rv0;
        this.T = z2;
        this.U = z3;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        boolean z = this.T;
        boolean z2 = this.U;
        AbstractC6028nG.a(this.O, this.P, this.Q, this.R, this.S, z, z2, (TO) obj, h, this.W);
        return C0589Fq2.a;
    }
}
