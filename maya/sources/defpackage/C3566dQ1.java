package defpackage;

/* renamed from: dQ1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3566dQ1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C3816eQ1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3566dQ1(C3816eQ1 c3816eQ1, int i) {
        super(0);
        this.O = i;
        this.P = c3816eQ1;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return Boolean.valueOf(this.P.g() > 0);
            default:
                C3816eQ1 c3816eQ1 = this.P;
                return Boolean.valueOf(c3816eQ1.g() < c3816eQ1.f());
        }
    }
}
