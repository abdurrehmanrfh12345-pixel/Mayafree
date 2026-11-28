package defpackage;

/* renamed from: iM0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4803iM0 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC2640Zj2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4803iM0(InterfaceC2640Zj2 interfaceC2640Zj2, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC2640Zj2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.c(((C7891ui1) obj).a);
                return C0589Fq2.a;
            default:
                OA1 oa1 = (OA1) obj;
                this.P.e(AbstractC2827aT2.i(oa1, false));
                oa1.a();
                return C0589Fq2.a;
        }
    }
}
