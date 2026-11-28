package defpackage;

/* renamed from: So2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1932So2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1620Po2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1932So2(C1620Po2 c1620Po2, int i) {
        super(1);
        this.O = i;
        this.P = c1620Po2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return new C1828Ro2(this.P, 0);
            default:
                return new C1828Ro2(this.P, 1);
        }
    }
}
