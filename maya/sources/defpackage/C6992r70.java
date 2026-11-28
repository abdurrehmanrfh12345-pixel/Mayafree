package defpackage;

/* renamed from: r70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6992r70 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC0259Cm0 S;
    public final /* synthetic */ C1569Pc T;
    public final /* synthetic */ J92 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6992r70(InterfaceC0259Cm0 interfaceC0259Cm0, C1569Pc c1569Pc, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = interfaceC0259Cm0;
        this.T = c1569Pc;
        this.U = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6992r70) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6992r70(this.S, this.T, (InterfaceC1367Nd1) this.U, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064 A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Float f;
        C0793Hp2 q;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            int i2 = AbstractC8992z70.b;
            if (((C8707xz) this.U.getValue()).b > 0) {
                ((C7447sw1) this.S).a(0);
                Float f2 = new Float(0.55f);
                this.R = 1;
                if (this.T.e(this, f2) == enumC7579tT) {
                    return enumC7579tT;
                }
                f = new Float(0.0f);
                q = AbstractC4833iT2.q(450, 0, null, 6);
                this.R = 2;
                if (C1569Pc.c(this.T, f, q, null, this, 12) == enumC7579tT) {
                }
            }
        } else if (i == 1) {
            LX2.c(obj);
            f = new Float(0.0f);
            q = AbstractC4833iT2.q(450, 0, null, 6);
            this.R = 2;
            if (C1569Pc.c(this.T, f, q, null, this, 12) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
