package defpackage;

/* loaded from: classes.dex */
public final class R70 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C5383kg0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ R70(C5383kg0 c5383kg0, int i) {
        super(0);
        this.O = i;
        this.P = c5383kg0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                int i = this.P.b;
                return Float.valueOf(i > 0 ? r0.a / i : 0.0f);
            default:
                int i2 = this.P.b;
                return Float.valueOf(i2 > 0 ? r0.a / i2 : 0.0f);
        }
    }
}
