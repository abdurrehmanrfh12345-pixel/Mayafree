package defpackage;

/* renamed from: as2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2927as2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C4536hI0 T;
    public final /* synthetic */ C4282gH1 U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2927as2(C4536hI0 c4536hI0, C4282gH1 c4282gH1, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.T = c4536hI0;
        this.U = c4282gH1;
        this.V = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2927as2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2927as2 c2927as2 = new C2927as2(this.T, this.U, this.V, cs);
        c2927as2.S = obj;
        return c2927as2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071 A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C4536hI0 c4536hI0 = this.T;
        if (i == 0) {
            LX2.c(obj);
            this.S = (InterfaceC7329sT) this.S;
            this.R = 1;
            obj = c4536hI0.b.k(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    return C0589Fq2.a;
                }
                LX2.c(obj);
                this.S = null;
                this.R = 3;
                if (this.U.b(this) == enumC7579tT) {
                    return enumC7579tT;
                }
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        String str = (String) obj;
        if (str.length() > 10) {
            str = AbstractC1564Pa2.p0(6, str).concat("••••-••••");
        }
        this.V.setValue(str);
        this.S = null;
        this.R = 2;
        if (c4536hI0.C(30000L, this) == enumC7579tT) {
            return enumC7579tT;
        }
        this.S = null;
        this.R = 3;
        if (this.U.b(this) == enumC7579tT) {
        }
        return C0589Fq2.a;
    }
}
