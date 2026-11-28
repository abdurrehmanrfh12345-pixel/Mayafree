package defpackage;

/* renamed from: fI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4033fI extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4033fI(int i, int i2, int i3) {
        super(0);
        this.O = i3;
        this.P = i;
        this.Q = i2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return Float.valueOf(BU2.k(this.P / this.Q, 0.0f, 1.0f));
            case 1:
                return new QE0(this.P, this.Q);
            default:
                return new JF0(this.P, this.Q);
        }
    }
}
