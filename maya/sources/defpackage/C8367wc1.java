package defpackage;

/* renamed from: wc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8367wc1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C4625he1 R;
    public C8617xc1 S;
    public int T;
    public final /* synthetic */ C8617xc1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8367wc1(C8617xc1 c8617xc1, CS cs) {
        super(2, cs);
        this.U = c8617xc1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8367wc1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8367wc1(this.U, cs);
    }

    /* JADX WARN: Finally extract failed */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C4625he1 c4625he1;
        C8617xc1 c8617xc1;
        C3363cc1 c3363cc1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        if (i == 0) {
            LX2.c(obj);
            C8617xc1 c8617xc12 = this.U;
            c4625he1 = c8617xc12.W;
            this.R = c4625he1;
            this.S = c8617xc12;
            this.T = 1;
            if (c4625he1.d(this, null) == enumC7579tT) {
                return enumC7579tT;
            }
            c8617xc1 = c8617xc12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8617xc1 = this.S;
            c4625he1 = this.R;
            LX2.c(obj);
        }
        try {
            if (!c8617xc1.Y && c8617xc1.d().length() <= 0) {
                C4868ic1 c4868ic1 = c8617xc1.X;
                String n = c4868ic1 == null ? "none" : c8617xc1.n(c4868ic1, c8617xc1.V.k(), true);
                if (n != null) {
                    if (c4868ic1 != null) {
                        c8617xc1.e(c4868ic1);
                        if (c4868ic1.i && c4868ic1.a == EnumC8867yc1.FAST && (c3363cc1 = c4868ic1.k) != null) {
                            c8617xc1.h(c3363cc1, c4868ic1.a);
                        }
                    }
                    if (c8617xc1.X == null && c8617xc1.d().length() == 0) {
                        c8617xc1.i(c8617xc1.V.k());
                        if (c4868ic1 != null) {
                            c8617xc1.S.l("MOUTH warm replaced the session before the line (why=" + n + ")");
                        }
                    }
                }
            }
            c4625he1.f(null);
            return C0589Fq2.a;
        } catch (Throwable th) {
            c4625he1.f(null);
            throw th;
        }
    }
}
