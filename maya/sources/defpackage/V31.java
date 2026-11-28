package defpackage;

/* loaded from: classes.dex */
public final class V31 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ R31 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ V31(R31 r31, int i) {
        super(1);
        this.O = i;
        this.P = r31;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return Boolean.valueOf(((R31) obj).a == this.P.a);
            default:
                return Boolean.valueOf(((R31) obj).a == this.P.a);
        }
    }
}
