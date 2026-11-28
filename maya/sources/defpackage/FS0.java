package defpackage;

/* loaded from: classes.dex */
public final class FS0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0204By1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FS0(C0204By1 c0204By1, int i) {
        super(1);
        this.O = i;
        this.P = c0204By1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return new ES0(this.P, 0);
            default:
                C0204By1 c0204By1 = this.P;
                KX2.d(c0204By1.v, null, 0, new C1655Px1(c0204By1, null), 3);
                return new ES0(c0204By1, 1);
        }
    }
}
