package defpackage;

/* loaded from: classes.dex */
public final class W4 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ String P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ C6906qm S;
    public final /* synthetic */ String T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ InterfaceC0439Ef0 V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W4(String str, String str2, boolean z, boolean z2, C6906qm c6906qm, String str3, boolean z3, U4 u4, int i) {
        super(2);
        this.O = str;
        this.P = str2;
        this.Q = z;
        this.R = z2;
        this.S = c6906qm;
        this.T = str3;
        this.U = z3;
        this.V = u4;
        this.W = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.W | 1);
        String str = this.T;
        U4 u4 = (U4) this.V;
        AbstractC7074rR2.v(this.O, this.P, this.Q, this.R, this.S, str, this.U, u4, (TO) obj, h);
        return C0589Fq2.a;
    }
}
