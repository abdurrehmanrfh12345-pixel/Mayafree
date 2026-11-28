package defpackage;

/* renamed from: Xk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2434Xk0 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC0439Ef0 R;
    public final /* synthetic */ InterfaceC0216Cb1 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ int W;
    public final /* synthetic */ int X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2434Xk0(String str, InterfaceC0543Ff0 interfaceC0543Ff0, String str2, InterfaceC0439Ef0 interfaceC0439Ef0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, InterfaceC0439Ef0 interfaceC0439Ef02, boolean z2, int i, int i2) {
        super(2);
        this.O = str;
        this.P = interfaceC0543Ff0;
        this.Q = str2;
        this.R = interfaceC0439Ef0;
        this.S = interfaceC0216Cb1;
        this.T = z;
        this.U = interfaceC0439Ef02;
        this.V = z2;
        this.W = i;
        this.X = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.W | 1);
        InterfaceC0439Ef0 interfaceC0439Ef0 = this.U;
        boolean z = this.V;
        AbstractC5333kT2.d(this.O, this.P, this.Q, this.R, this.S, this.T, interfaceC0439Ef0, z, (TO) obj, h, this.X);
        return C0589Fq2.a;
    }
}
