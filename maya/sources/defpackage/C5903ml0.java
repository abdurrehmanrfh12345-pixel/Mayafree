package defpackage;

/* renamed from: ml0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5903ml0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1854Rv0 O;
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ InterfaceC0216Cb1 S;
    public final /* synthetic */ C1914Sk0 T;
    public final /* synthetic */ long U;
    public final /* synthetic */ int V;
    public final /* synthetic */ int W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5903ml0(C1854Rv0 c1854Rv0, String str, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, C1914Sk0 c1914Sk0, long j, int i, int i2) {
        super(2);
        this.O = c1854Rv0;
        this.P = str;
        this.Q = str2;
        this.R = interfaceC0439Ef0;
        this.S = interfaceC0216Cb1;
        this.T = c1914Sk0;
        this.U = j;
        this.V = i;
        this.W = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        C1914Sk0 c1914Sk0 = this.T;
        long j = this.U;
        AbstractC5833mT2.i(this.O, this.P, this.Q, this.R, this.S, c1914Sk0, j, (TO) obj, h, this.W);
        return C0589Fq2.a;
    }
}
