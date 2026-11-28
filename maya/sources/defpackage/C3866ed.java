package defpackage;

/* renamed from: ed, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3866ed extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1620Po2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3866ed(C1620Po2 c1620Po2, int i) {
        super(0);
        this.O = i;
        this.P = c1620Po2;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                C1620Po2 c1620Po2 = this.P;
                Object c = c1620Po2.c();
                O40 o40 = O40.P;
                return Boolean.valueOf(c == o40 && c1620Po2.d.getValue() == o40);
            default:
                return Long.valueOf(this.P.b());
        }
    }
}
