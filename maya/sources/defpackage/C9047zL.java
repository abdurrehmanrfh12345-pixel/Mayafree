package defpackage;

/* renamed from: zL, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9047zL extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ AL P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9047zL(AL al, int i) {
        super(1);
        this.O = i;
        this.P = al;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                long j = ((C7891ui1) obj).a;
                InterfaceC0439Ef0 interfaceC0439Ef0 = this.P.w0;
                if (interfaceC0439Ef0 != null) {
                    interfaceC0439Ef0.a();
                }
                return C0589Fq2.a;
            case 1:
                long j2 = ((C7891ui1) obj).a;
                InterfaceC0439Ef0 interfaceC0439Ef02 = this.P.v0;
                if (interfaceC0439Ef02 != null) {
                    interfaceC0439Ef02.a();
                }
                return C0589Fq2.a;
            default:
                long j3 = ((C7891ui1) obj).a;
                AL al = this.P;
                if (al.g0) {
                    al.h0.a();
                }
                return C0589Fq2.a;
        }
    }
}
