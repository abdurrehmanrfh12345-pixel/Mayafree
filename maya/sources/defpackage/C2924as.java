package defpackage;

/* renamed from: as, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2924as extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3425cs S;
    public final /* synthetic */ InterfaceC0439Ef0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2924as(C3425cs c3425cs, InterfaceC0439Ef0 interfaceC0439Ef0, CS cs) {
        super(2, cs);
        this.S = c3425cs;
        this.T = interfaceC0439Ef0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2924as) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2924as(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        InterfaceC2149Ur interfaceC2149Ur;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C3425cs c3425cs = this.S;
            if (c3425cs.Z) {
                if (c3425cs.N.Z) {
                    interfaceC2149Ur = (InterfaceC2149Ur) RP2.b(c3425cs, C3425cs.c0);
                    if (interfaceC2149Ur == null) {
                        interfaceC2149Ur = new C3675ds(c3425cs);
                    }
                } else {
                    interfaceC2149Ur = null;
                }
                if (interfaceC2149Ur != null) {
                    AbstractC8883yg1 f = AbstractC4793iJ2.f(c3425cs);
                    this.R = 1;
                    if (interfaceC2149Ur.d0(f, this.T, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
