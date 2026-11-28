package defpackage;

/* renamed from: xg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8633xg1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ AbstractC8883yg1 P;
    public final /* synthetic */ AbstractC0112Bb1 Q;
    public final /* synthetic */ InterfaceC8133vg1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ C8410wn0 T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ boolean V;
    public final /* synthetic */ float W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8633xg1(AbstractC8883yg1 abstractC8883yg1, AbstractC0112Bb1 abstractC0112Bb1, InterfaceC8133vg1 interfaceC8133vg1, long j, C8410wn0 c8410wn0, boolean z, boolean z2, float f, int i) {
        super(0);
        this.O = i;
        this.P = abstractC8883yg1;
        this.Q = abstractC0112Bb1;
        this.R = interfaceC8133vg1;
        this.S = j;
        this.T = c8410wn0;
        this.U = z;
        this.V = z2;
        this.W = f;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                AbstractC0112Bb1 b = SN2.b(this.Q, this.R.f());
                boolean z = this.V;
                AbstractC8883yg1 abstractC8883yg1 = this.P;
                InterfaceC8133vg1 interfaceC8133vg1 = this.R;
                long j = this.S;
                C8410wn0 c8410wn0 = this.T;
                boolean z2 = this.U;
                if (b == null) {
                    abstractC8883yg1.e1(interfaceC8133vg1, j, c8410wn0, z2, z);
                } else {
                    abstractC8883yg1.getClass();
                    float f = this.W;
                    c8410wn0.e(b, f, z, new C8633xg1(abstractC8883yg1, b, interfaceC8133vg1, j, c8410wn0, z2, z, f, 0));
                }
                return C0589Fq2.a;
            default:
                this.P.q1(SN2.b(this.Q, this.R.f()), this.R, this.S, this.T, this.U, this.V, this.W);
                return C0589Fq2.a;
        }
    }
}
