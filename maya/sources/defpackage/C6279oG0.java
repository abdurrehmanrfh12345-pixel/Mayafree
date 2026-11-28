package defpackage;

/* renamed from: oG0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6279oG0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ BG0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6279oG0(BG0 bg0, int i) {
        super(0);
        this.O = i;
        this.P = bg0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return C1221Lt.i.C(this.P.b);
            default:
                return C6029nG0.i.u(this.P.b);
        }
    }
}
