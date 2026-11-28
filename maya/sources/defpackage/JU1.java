package defpackage;

/* loaded from: classes.dex */
public final class JU1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1854Rv0 O;
    public final /* synthetic */ String P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ InterfaceC0216Cb1 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ String U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JU1(C1854Rv0 c1854Rv0, String str, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, long j, String str3, int i) {
        super(2);
        this.O = c1854Rv0;
        this.P = str;
        this.Q = str2;
        this.R = interfaceC0439Ef0;
        this.S = interfaceC0216Cb1;
        this.T = j;
        this.U = str3;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.V | 1);
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.R;
        InterfaceC0216Cb1 interfaceC0216Cb1 = this.S;
        AbstractC5106jZ2.i(this.O, this.P, this.Q, interfaceC0439Ef0, interfaceC0216Cb1, this.T, this.U, (TO) obj, h);
        return C0589Fq2.a;
    }
}
