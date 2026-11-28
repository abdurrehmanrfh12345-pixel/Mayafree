package defpackage;

/* loaded from: classes.dex */
public final class VV extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ XV S;
    public final /* synthetic */ EnumC2407Xd1 T;
    public final /* synthetic */ InterfaceC0959Jf0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VV(XV xv, EnumC2407Xd1 enumC2407Xd1, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.S = xv;
        this.T = enumC2407Xd1;
        this.U = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((VV) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new VV(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            XV xv = this.S;
            C3371ce1 c3371ce1 = xv.c;
            UV uv = new UV(xv, this.U, null);
            this.R = 1;
            c3371ce1.getClass();
            if (AbstractC5815mP0.c(new C3121be1(this.T, c3371ce1, uv, xv.b, null), this) == enumC7579tT) {
                return enumC7579tT;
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
