package defpackage;

/* renamed from: aS0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2821aS0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C6077nS0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2821aS0(C6077nS0 c6077nS0, int i) {
        super(0);
        this.O = i;
        this.P = c6077nS0;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return C1221Lt.i.C(this.P.b);
            case 1:
                return C3572dS.h.s(this.P.b);
            default:
                return new E62(this.P.b);
        }
    }
}
