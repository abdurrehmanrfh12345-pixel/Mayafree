package defpackage;

/* renamed from: tI, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7535tI extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7785uI P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7535tI(C7785uI c7785uI, int i) {
        super(0);
        this.O = i;
        this.P = c7785uI;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.P.S;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                }
                return C0589Fq2.a;
            case 1:
                C7785uI.a(this.P, true);
                return C0589Fq2.a;
            default:
                C7785uI.a(this.P, false);
                return C0589Fq2.a;
        }
    }
}
