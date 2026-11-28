package defpackage;

/* renamed from: nr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6178nr1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1631Pr1 P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6178nr1(C1631Pr1 c1631Pr1, String str, int i) {
        super(0);
        this.O = i;
        this.P = c1631Pr1;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return Boolean.valueOf(this.P.l.contains(this.Q));
            case 1:
                return Boolean.valueOf(this.P.l.contains(this.Q));
            default:
                return Boolean.valueOf(this.P.l.contains(this.Q));
        }
    }
}
