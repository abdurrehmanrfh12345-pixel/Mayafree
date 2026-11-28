package defpackage;

/* renamed from: oV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6339oV0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1854Rv0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ InterfaceC0216Cb1 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ long U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6339oV0(C1854Rv0 c1854Rv0, String str, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, long j, int i, int i2) {
        super(2);
        this.O = i2;
        this.P = c1854Rv0;
        this.Q = str;
        this.R = interfaceC0439Ef0;
        this.S = interfaceC0216Cb1;
        this.T = z;
        this.U = j;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                ((Number) obj2).intValue();
                int h = LU2.h(this.V | 1);
                long j = this.U;
                J03.a(h, j, (TO) obj, this.R, this.P, this.S, this.Q, this.T);
                return C0589Fq2.a;
            case 1:
                ((Number) obj2).intValue();
                int h2 = LU2.h(this.V | 1);
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.R;
                InterfaceC0216Cb1 interfaceC0216Cb1 = this.S;
                OV0.b(h2, this.U, (TO) obj, interfaceC0439Ef0, this.P, interfaceC0216Cb1, this.Q, this.T);
                return C0589Fq2.a;
            default:
                ((Number) obj2).intValue();
                int h3 = LU2.h(this.V | 1);
                InterfaceC0439Ef0 interfaceC0439Ef02 = this.R;
                InterfaceC0216Cb1 interfaceC0216Cb12 = this.S;
                OV0.b(h3, this.U, (TO) obj, interfaceC0439Ef02, this.P, interfaceC0216Cb12, this.Q, this.T);
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6339oV0(InterfaceC0216Cb1 interfaceC0216Cb1, C1854Rv0 c1854Rv0, String str, boolean z, long j, InterfaceC0439Ef0 interfaceC0439Ef0, int i) {
        super(2);
        this.O = 0;
        this.S = interfaceC0216Cb1;
        this.P = c1854Rv0;
        this.Q = str;
        this.T = z;
        this.U = j;
        this.R = interfaceC0439Ef0;
        this.V = i;
    }
}
