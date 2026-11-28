package defpackage;

/* loaded from: classes.dex */
public final class MM0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O = 0;
    public final /* synthetic */ long P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ String S;
    public final /* synthetic */ float T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MM0(int i, long j, PM0 pm0, boolean z, String str, float f, InterfaceC0439Ef0 interfaceC0439Ef0, int i2) {
        super(2);
        this.Q = i;
        this.P = j;
        this.W = pm0;
        this.R = z;
        this.S = str;
        this.T = f;
        this.U = interfaceC0439Ef0;
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.V | 1);
                boolean z = this.R;
                String str = this.S;
                NM0.b(this.Q, this.P, (PM0) this.W, z, str, this.T, this.U, (TO) obj, h);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.V | 1);
                boolean z2 = this.R;
                String str2 = this.S;
                AbstractC7478t32.b((Integer) this.W, this.P, this.Q, z2, str2, this.T, this.U, (TO) obj, h2);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MM0(Integer num, long j, int i, boolean z, String str, float f, InterfaceC0439Ef0 interfaceC0439Ef0, int i2) {
        super(2);
        this.W = num;
        this.P = j;
        this.Q = i;
        this.R = z;
        this.S = str;
        this.T = f;
        this.U = interfaceC0439Ef0;
        this.V = i2;
    }
}
