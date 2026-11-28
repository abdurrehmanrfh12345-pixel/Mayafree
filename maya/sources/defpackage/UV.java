package defpackage;

/* loaded from: classes.dex */
public final class UV extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ XV T;
    public final /* synthetic */ InterfaceC0959Jf0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UV(XV xv, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        super(2, cs);
        this.T = xv;
        this.U = interfaceC0959Jf0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((UV) r((CS) obj2, (ZP1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        UV uv = new UV(this.T, this.U, cs);
        uv.S = obj;
        return uv;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        XV xv = this.T;
        try {
            if (i == 0) {
                LX2.c(obj);
                ZP1 zp1 = (ZP1) this.S;
                xv.d.setValue(Boolean.TRUE);
                InterfaceC0959Jf0 interfaceC0959Jf0 = this.U;
                this.R = 1;
                if (interfaceC0959Jf0.j(zp1, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            xv.d.setValue(Boolean.FALSE);
            return C0589Fq2.a;
        } catch (Throwable th) {
            xv.d.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
