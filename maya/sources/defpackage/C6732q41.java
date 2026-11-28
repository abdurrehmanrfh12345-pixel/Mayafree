package defpackage;

/* renamed from: q41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6732q41 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ U41 P;
    public final /* synthetic */ InterfaceC3694dw2 Q;
    public final /* synthetic */ C8741y7 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6732q41(U41 u41, C8731y41 c8731y41, C8741y7 c8741y7, int i) {
        super(0);
        this.O = i;
        this.P = u41;
        this.Q = c8731y41;
        this.R = c8741y7;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.P.e0.A(new C6482p41((C8731y41) this.Q, this.R, 0));
                return C0589Fq2.a;
            default:
                this.P.e0.A(new C6482p41((C8731y41) this.Q, this.R, 1));
                return C0589Fq2.a;
        }
    }
}
