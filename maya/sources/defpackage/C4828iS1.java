package defpackage;

/* renamed from: iS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4828iS1 extends QK1 implements InterfaceC0959Jf0 {
    public int P;
    public /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC2607Zb1 R;
    public final /* synthetic */ C3874ef S;
    public final /* synthetic */ InterfaceC2640Zj2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4828iS1(InterfaceC2607Zb1 interfaceC2607Zb1, C3874ef c3874ef, InterfaceC2640Zj2 interfaceC2640Zj2, CS cs) {
        super(cs);
        this.R = interfaceC2607Zb1;
        this.S = c3874ef;
        this.T = interfaceC2640Zj2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4828iS1) r((CS) obj2, (C0017Ad2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4828iS1 c4828iS1 = new C4828iS1(this.R, this.S, this.T, cs);
        c4828iS1.Q = obj;
        return c4828iS1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C0017Ad2 c0017Ad2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.P;
        if (i == 0) {
            LX2.c(obj);
            c0017Ad2 = (C0017Ad2) this.Q;
            this.Q = c0017Ad2;
            this.P = 1;
            obj = VY2.c(c0017Ad2, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            c0017Ad2 = (C0017Ad2) this.Q;
            LX2.c(obj);
        }
        HA1 ha1 = (HA1) obj;
        if (VY2.f(ha1) && (ha1.c & 33) != 0) {
            int size = ha1.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (!((OA1) r5.get(i2)).b()) {
                }
            }
            this.Q = null;
            this.P = 2;
            if (VY2.d(c0017Ad2, this.R, this.S, ha1, this) == enumC7579tT) {
                return enumC7579tT;
            }
            return C0589Fq2.a;
        }
        if (!VY2.f(ha1)) {
            this.Q = null;
            this.P = 3;
            if (VY2.e(c0017Ad2, this.T, ha1, this) == enumC7579tT) {
                return enumC7579tT;
            }
        }
        return C0589Fq2.a;
    }
}
