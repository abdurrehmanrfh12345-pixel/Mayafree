package defpackage;

/* renamed from: t00, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7463t00 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC0959Jf0 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7463t00(InterfaceC0959Jf0 interfaceC0959Jf0, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                OA1 oa1 = (OA1) obj;
                this.P.j(oa1, Float.valueOf(C7891ui1.e(AbstractC2827aT2.i(oa1, false))));
                oa1.a();
                return C0589Fq2.a;
            default:
                this.P.j((InterfaceC2489Xy) obj, null);
                return C0589Fq2.a;
        }
    }
}
