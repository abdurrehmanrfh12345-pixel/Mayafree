package defpackage;

/* renamed from: fL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4047fL1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C4298gL1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4047fL1(C4298gL1 c4298gL1, int i) {
        super(1);
        this.O = i;
        this.P = c4298gL1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                double doubleValue = ((Number) obj).doubleValue();
                return Double.valueOf(this.P.n.d(BU2.j(doubleValue, r10.e, r10.f)));
            default:
                return Double.valueOf(BU2.j(this.P.k.d(((Number) obj).doubleValue()), r10.e, r10.f));
        }
    }
}
