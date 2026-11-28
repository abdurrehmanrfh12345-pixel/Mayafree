package defpackage;

/* renamed from: La, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1146La extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ DialogC4850iY P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1146La(DialogC4850iY dialogC4850iY, int i) {
        super(1);
        this.O = i;
        this.P = dialogC4850iY;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                DialogC4850iY dialogC4850iY = this.P;
                dialogC4850iY.show();
                return new O2(dialogC4850iY, 2);
            default:
                DialogC4850iY dialogC4850iY2 = this.P;
                if (dialogC4850iY2.R.a) {
                    dialogC4850iY2.Q.a();
                }
                return C0589Fq2.a;
        }
    }
}
