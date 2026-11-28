package defpackage;

/* renamed from: k80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5247k80 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0543Ff0 P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ InterfaceC1367Nd1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5247k80(InterfaceC0543Ff0 interfaceC0543Ff0, String str, InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC0543Ff0;
        this.Q = str;
        this.R = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.R.setValue(null);
                this.P.l(this.Q);
                return C0589Fq2.a;
            default:
                this.R.setValue(Boolean.FALSE);
                this.P.l(this.Q);
                return C0589Fq2.a;
        }
    }
}
