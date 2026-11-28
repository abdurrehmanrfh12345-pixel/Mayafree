package defpackage;

/* loaded from: classes.dex */
public final class R40 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ InterfaceC0439Ef0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ R40(int i, InterfaceC0439Ef0 interfaceC0439Ef0, boolean z) {
        super(1);
        this.O = i;
        this.P = z;
        this.Q = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                ((TK1) obj).e(!this.P && ((Boolean) this.Q.a()).booleanValue());
                return C0589Fq2.a;
            case 1:
                if (this.P) {
                    this.Q.a();
                }
                return C0589Fq2.a;
            default:
                if (this.P) {
                    this.Q.a();
                }
                return C0589Fq2.a;
        }
    }
}
