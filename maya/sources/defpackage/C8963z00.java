package defpackage;

/* renamed from: z00, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8963z00 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ G00 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8963z00(G00 g00, int i) {
        super(0);
        this.O = i;
        this.P = g00;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                InterfaceC5262kC interfaceC5262kC = this.P.g0;
                if (interfaceC5262kC != null) {
                    interfaceC5262kC.o(C4713i00.a);
                }
                return C0589Fq2.a;
            default:
                return Boolean.valueOf(!this.P.a1());
        }
    }
}
