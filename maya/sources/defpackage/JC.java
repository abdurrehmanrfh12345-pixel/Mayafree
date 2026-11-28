package defpackage;

/* loaded from: classes.dex */
public final class JC extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 1;
    public final /* synthetic */ String P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ long S;
    public final /* synthetic */ int T;
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ InterfaceC0751Hf0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JC(String str, C1854Rv0 c1854Rv0, boolean z, boolean z2, long j, InterfaceC0439Ef0 interfaceC0439Ef0, int i, int i2) {
        super(2);
        this.P = str;
        this.V = c1854Rv0;
        this.Q = z;
        this.R = z2;
        this.S = j;
        this.W = interfaceC0439Ef0;
        this.T = i;
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.T | 1);
                boolean z = this.R;
                InterfaceC1063Kf0 interfaceC1063Kf0 = (InterfaceC1063Kf0) this.W;
                AbstractC6107nZ2.b(this.Q, this.P, this.S, (String) this.V, z, interfaceC1063Kf0, (TO) obj, h, this.U);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.T | 1);
                long j = this.S;
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.W;
                AbstractC4839iV0.c(this.P, (C1854Rv0) this.V, this.Q, this.R, j, interfaceC0439Ef0, (TO) obj, h2, this.U);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JC(boolean z, String str, long j, String str2, boolean z2, InterfaceC1063Kf0 interfaceC1063Kf0, int i, int i2) {
        super(2);
        this.Q = z;
        this.P = str;
        this.S = j;
        this.V = str2;
        this.R = z2;
        this.W = interfaceC1063Kf0;
        this.T = i;
        this.U = i2;
    }
}
