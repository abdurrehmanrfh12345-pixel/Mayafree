package defpackage;

/* loaded from: classes.dex */
public final class OS extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8900yk2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OS(C8900yk2 c8900yk2, int i) {
        super(1);
        this.O = i;
        this.P = c8900yk2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return new O2(this.P, 5);
            default:
                long j = ((C7891ui1) obj).a;
                this.P.t();
                return C0589Fq2.a;
        }
    }
}
