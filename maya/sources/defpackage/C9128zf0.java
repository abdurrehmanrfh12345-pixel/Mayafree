package defpackage;

/* renamed from: zf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9128zf0 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R = 0;
    public int S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C0204By1 U;
    public final /* synthetic */ C4628hf0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9128zf0(C0204By1 c0204By1, C4628hf0 c4628hf0, String str, CS cs) {
        super(1, cs);
        this.U = c0204By1;
        this.V = c4628hf0;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        CS cs = (CS) obj;
        switch (this.R) {
            case 0:
                return new C9128zf0(this.U, this.V, this.T, cs).u(C0589Fq2.a);
            default:
                return new C9128zf0(this.T, this.U, this.V, cs).u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C0204By1 c0204By1 = this.U;
        C4628hf0 c4628hf0 = this.V;
        String str = this.T;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        switch (this.R) {
            case 0:
                int i = this.S;
                if (i == 0) {
                    LX2.c(obj);
                    C5756mA1 c5756mA1 = new C5756mA1(c4628hf0.a, c4628hf0.b);
                    this.S = 1;
                    C0555Fi0 c0555Fi0 = C0204By1.Y;
                    obj = c0204By1.I(c5756mA1, str, null, this);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
            default:
                int i2 = this.S;
                if (i2 == 0) {
                    LX2.c(obj);
                    if (TX2.b(str, "block")) {
                        C5756mA1 c5756mA12 = new C5756mA1(c4628hf0.a, c4628hf0.b);
                        this.S = 1;
                        obj = c0204By1.g(c5756mA12, this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        String str2 = c4628hf0.a;
                        this.S = 2;
                        obj = c0204By1.D(str2, this);
                        if (obj == enumC7579tT) {
                            return enumC7579tT;
                        }
                    }
                } else {
                    if (i2 != 1 && i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return (AbstractC4701hx1) obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9128zf0(String str, C0204By1 c0204By1, C4628hf0 c4628hf0, CS cs) {
        super(1, cs);
        this.T = str;
        this.U = c0204By1;
        this.V = c4628hf0;
    }
}
