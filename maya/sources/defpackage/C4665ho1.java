package defpackage;

/* renamed from: ho1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4665ho1 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C5165jo1 O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ C7121rd1 R;
    public final /* synthetic */ InterfaceC0216Cb1 S;
    public final /* synthetic */ C2895ak2 T;
    public final /* synthetic */ InterfaceC5352kY1 U;
    public final /* synthetic */ float V;
    public final /* synthetic */ float W;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4665ho1(C5165jo1 c5165jo1, boolean z, boolean z2, C7121rd1 c7121rd1, InterfaceC0216Cb1 interfaceC0216Cb1, C2895ak2 c2895ak2, InterfaceC5352kY1 interfaceC5352kY1, float f, float f2, int i, int i2) {
        super(2);
        this.O = c5165jo1;
        this.P = z;
        this.Q = z2;
        this.R = c7121rd1;
        this.S = interfaceC0216Cb1;
        this.T = c2895ak2;
        this.U = interfaceC5352kY1;
        this.V = f;
        this.W = f2;
        this.X = i;
        this.Y = i2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int h = LU2.h(this.X | 1);
        float f = this.V;
        float f2 = this.W;
        this.O.a(this.P, this.Q, this.R, this.S, this.T, this.U, f, f2, (TO) obj, h, this.Y);
        return C0589Fq2.a;
    }
}
