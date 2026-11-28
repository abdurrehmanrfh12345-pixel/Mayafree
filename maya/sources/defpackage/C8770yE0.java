package defpackage;

/* renamed from: yE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C8770yE0 extends JD1 implements VA0 {
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8770yE0(int i, int i2, Class cls, Object obj, String str, String str2) {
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
                return ((J92) this.O).getValue();
            case 1:
                return ((J92) this.O).getValue();
            case 2:
                return this.O.getClass().getSimpleName();
            default:
                return ((J92) this.O).getValue();
        }
    }
}
