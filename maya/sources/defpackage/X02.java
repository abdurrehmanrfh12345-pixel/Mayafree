package defpackage;

/* loaded from: classes.dex */
public final class X02 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ float O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ InterfaceC0216Cb1 Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ ZG S;
    public final /* synthetic */ int T;
    public final /* synthetic */ InterfaceC0439Ef0 U;
    public final /* synthetic */ R02 V;
    public final /* synthetic */ C7121rd1 W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X02(float f, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, ZG zg, int i, InterfaceC0439Ef0 interfaceC0439Ef0, R02 r02, C7121rd1 c7121rd1, int i2, int i3) {
        super(2);
        this.O = f;
        this.P = interfaceC0543Ff0;
        this.Q = interfaceC0216Cb1;
        this.R = z;
        this.S = zg;
        this.T = i;
        this.U = interfaceC0439Ef0;
        this.V = r02;
        this.W = c7121rd1;
        this.X = i2;
        this.Y = i3;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.X | 1);
        R02 r02 = this.V;
        C7121rd1 c7121rd1 = this.W;
        AbstractC3466d12.a(this.O, this.P, this.Q, this.R, this.S, this.T, this.U, r02, c7121rd1, (TO) obj, h, this.Y);
        return C0589Fq2.a;
    }
}
