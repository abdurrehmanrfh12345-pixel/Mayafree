package defpackage;

/* renamed from: Va1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2187Va1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ DialogC2291Wa1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2187Va1(DialogC2291Wa1 dialogC2291Wa1, int i) {
        super(1);
        this.O = i;
        this.P = dialogC2291Wa1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                DialogC2291Wa1 dialogC2291Wa1 = this.P;
                if (dialogC2291Wa1.R.a) {
                    dialogC2291Wa1.Q.a();
                }
                return C0589Fq2.a;
            default:
                DialogC2291Wa1 dialogC2291Wa12 = this.P;
                dialogC2291Wa12.show();
                return new O2(dialogC2291Wa12, 11);
        }
    }
}
