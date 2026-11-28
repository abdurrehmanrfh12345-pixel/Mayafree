package defpackage;

/* loaded from: classes.dex */
public final class AS1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8575xS P;
    public final /* synthetic */ C8827yS1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ AS1(C8575xS c8575xS, C8827yS1 c8827yS1, int i) {
        super(0);
        this.O = i;
        this.P = c8575xS;
        this.Q = c8827yS1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                this.Q.b();
                X03.a(this.P);
                return C0589Fq2.a;
            default:
                this.Q.k();
                X03.a(this.P);
                return C0589Fq2.a;
        }
    }
}
