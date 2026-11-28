package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class W9 extends AbstractC0432Ed1 implements VA0 {
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W9(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i);
        this.U = i2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        return get();
    }

    @Override // defpackage.AbstractC1749Qv
    public final NA0 c() {
        AbstractC5784mH1.a.getClass();
        return this;
    }

    @Override // defpackage.VA0
    public final Object get() {
        switch (this.U) {
            case 0:
                return ((C4105fa) this.O).getLayoutDirection();
            default:
                return ((InterfaceC1367Nd1) this.O).getValue();
        }
    }
}
