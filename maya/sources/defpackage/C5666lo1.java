package defpackage;

/* renamed from: lo1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5666lo1 extends AbstractC5016jD0 implements InterfaceC1063Kf0 {
    public final /* synthetic */ String O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC2376Wv2 R;
    public final /* synthetic */ C7121rd1 S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ InterfaceC0959Jf0 U;
    public final /* synthetic */ InterfaceC0959Jf0 V;
    public final /* synthetic */ InterfaceC0959Jf0 W;
    public final /* synthetic */ InterfaceC0959Jf0 X;
    public final /* synthetic */ InterfaceC0959Jf0 Y;
    public final /* synthetic */ InterfaceC0959Jf0 Z;
    public final /* synthetic */ InterfaceC0959Jf0 a0;
    public final /* synthetic */ C2895ak2 b0;
    public final /* synthetic */ InterfaceC5352kY1 c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5666lo1(String str, boolean z, boolean z2, InterfaceC2376Wv2 interfaceC2376Wv2, C7121rd1 c7121rd1, boolean z3, InterfaceC0959Jf0 interfaceC0959Jf0, InterfaceC0959Jf0 interfaceC0959Jf02, InterfaceC0959Jf0 interfaceC0959Jf03, InterfaceC0959Jf0 interfaceC0959Jf04, InterfaceC0959Jf0 interfaceC0959Jf05, InterfaceC0959Jf0 interfaceC0959Jf06, InterfaceC0959Jf0 interfaceC0959Jf07, C2895ak2 c2895ak2, InterfaceC5352kY1 interfaceC5352kY1) {
        super(3);
        this.O = str;
        this.P = z;
        this.Q = z2;
        this.R = interfaceC2376Wv2;
        this.S = c7121rd1;
        this.T = z3;
        this.U = interfaceC0959Jf0;
        this.V = interfaceC0959Jf02;
        this.W = interfaceC0959Jf03;
        this.X = interfaceC0959Jf04;
        this.Y = interfaceC0959Jf05;
        this.Z = interfaceC0959Jf06;
        this.a0 = interfaceC0959Jf07;
        this.b0 = c2895ak2;
        this.c0 = interfaceC5352kY1;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        InterfaceC0959Jf0 interfaceC0959Jf0 = (InterfaceC0959Jf0) obj;
        TO to = (TO) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= to.i(interfaceC0959Jf0) ? 4 : 2;
        }
        int i = intValue;
        if ((i & 19) == 18 && to.F()) {
            to.V();
        } else {
            C5165jo1 c5165jo1 = C5165jo1.a;
            InterfaceC5352kY1 interfaceC5352kY1 = this.c0;
            boolean z = this.P;
            boolean z2 = this.T;
            C7121rd1 c7121rd1 = this.S;
            C2895ak2 c2895ak2 = this.b0;
            C5802mM o = AbstractC1416Np2.o(2108828640, to, new C5416ko1(z, z2, c7121rd1, c2895ak2, interfaceC5352kY1));
            c5165jo1.b((i << 3) & 112, 14155776, to, interfaceC0959Jf0, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, o, c7121rd1, null, c2895ak2, this.R, this.O, z, this.Q, z2);
        }
        return C0589Fq2.a;
    }
}
