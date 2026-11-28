package defpackage;

/* renamed from: Jb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0945Jb2 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1049Kb2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0945Jb2(C1049Kb2 c1049Kb2, int i) {
        super(2);
        this.O = i;
        this.P = c1049Kb2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                this.P.a().O = (VO) obj2;
                return C0589Fq2.a;
            case 1:
                C5271kE0 a = this.P.a();
                ((UD0) obj).a0(new C4520hE0(a, (InterfaceC0959Jf0) obj2, a.c0));
                return C0589Fq2.a;
            default:
                UD0 ud0 = (UD0) obj;
                C5271kE0 c5271kE0 = ud0.l0;
                C1049Kb2 c1049Kb2 = this.P;
                if (c5271kE0 == null) {
                    c5271kE0 = new C5271kE0(ud0, c1049Kb2.a);
                    ud0.l0 = c5271kE0;
                }
                c1049Kb2.b = c5271kE0;
                c1049Kb2.a().b();
                C5271kE0 a2 = c1049Kb2.a();
                InterfaceC1360Nb2 interfaceC1360Nb2 = a2.P;
                InterfaceC1360Nb2 interfaceC1360Nb22 = c1049Kb2.a;
                if (interfaceC1360Nb2 != interfaceC1360Nb22) {
                    a2.P = interfaceC1360Nb22;
                    a2.f(false);
                    UD0.U(a2.N, false, 7);
                }
                return C0589Fq2.a;
        }
    }
}
