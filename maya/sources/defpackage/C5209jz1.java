package defpackage;

/* renamed from: jz1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5209jz1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ C0204By1 Q;
    public final /* synthetic */ C3299cM1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5209jz1(AS as, C0204By1 c0204By1, C3299cM1 c3299cM1, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = as;
        this.Q = c0204By1;
        this.R = c3299cM1;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                KX2.d(this.P, null, 0, new C4958iz1(this.Q, this.R, this.S, null), 3);
                return C0589Fq2.a;
            case 1:
                KX2.d(this.P, null, 0, new C5460kz1(this.Q, this.R, this.S, null), 3);
                return C0589Fq2.a;
            default:
                KX2.d(this.P, null, 0, new C5710lz1(this.Q, this.R, this.S, null), 3);
                return C0589Fq2.a;
        }
    }
}
