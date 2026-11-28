package defpackage;

/* loaded from: classes.dex */
public final class X9 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8866yc0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X9(C8866yc0 c8866yc0, int i) {
        super(1);
        this.O = i;
        this.P = c8866yc0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                Boolean j = NQ2.j((C1882Sc0) obj, this.P.a);
                return Boolean.valueOf(j != null ? j.booleanValue() : true);
            default:
                Boolean j2 = NQ2.j((C1882Sc0) obj, this.P.a);
                return Boolean.valueOf(j2 != null ? j2.booleanValue() : true);
        }
    }
}
