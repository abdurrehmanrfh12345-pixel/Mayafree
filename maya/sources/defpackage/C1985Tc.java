package defpackage;

/* renamed from: Tc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1985Tc extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1985Tc(Object obj, int i) {
        super(1);
        this.O = i;
        this.P = obj;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return Boolean.valueOf(TX2.b(obj, this.P));
            case 1:
                ((Number) obj).intValue();
                return this.P;
            case 2:
                ((Number) obj).intValue();
                return this.P;
            default:
                ((Number) obj).intValue();
                return this.P;
        }
    }
}
