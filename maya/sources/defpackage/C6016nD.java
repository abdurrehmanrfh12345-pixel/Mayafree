package defpackage;

/* renamed from: nD, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6016nD extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ C1569Pc T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6016nD(int i, C1569Pc c1569Pc, CS cs) {
        super(2, cs);
        this.S = i;
        this.T = c1569Pc;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6016nD) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6016nD(this.S, this.T, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0049 A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            int i2 = this.S;
            C1569Pc c1569Pc = this.T;
            if (i2 < 0) {
                Float f = new Float(0.0f);
                this.R = 4;
                if (c1569Pc.e(this, f) == enumC7579tT) {
                    return enumC7579tT;
                }
                return C0589Fq2.a;
            }
            Float f2 = new Float(0.0f);
            this.R = 1;
            if (c1569Pc.e(this, f2) == enumC7579tT) {
                return enumC7579tT;
            }
            this.R = 2;
            if (AbstractC4040fJ2.d(320L, this) == enumC7579tT) {
            }
        } else if (i == 1) {
            LX2.c(obj);
            this.R = 2;
            if (AbstractC4040fJ2.d(320L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        Float f3 = new Float(1.0f);
        C8498x82 o = AbstractC4833iT2.o(0.45f, 200.0f, null, 4);
        this.R = 3;
        if (C1569Pc.c(this.T, f3, o, null, this, 12) == enumC7579tT) {
            return enumC7579tT;
        }
        return C0589Fq2.a;
    }
}
