package defpackage;

/* renamed from: rf0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7128rf0 extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ C0204By1 T;
    public final /* synthetic */ C5879mf0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7128rf0(C0204By1 c0204By1, C5879mf0 c5879mf0, CS cs, int i) {
        super(1, cs);
        this.R = i;
        this.T = c0204By1;
        this.U = c5879mf0;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        CS cs = (CS) obj;
        switch (this.R) {
            case 0:
                return new C7128rf0(this.T, this.U, cs, 0).u(C0589Fq2.a);
            default:
                return new C7128rf0(this.T, this.U, cs, 1).u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        switch (this.R) {
            case 0:
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                int i = this.S;
                if (i == 0) {
                    LX2.c(obj);
                    String str = this.U.a;
                    this.S = 1;
                    obj = this.T.c(this, str, true);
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
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                int i2 = this.S;
                if (i2 == 0) {
                    LX2.c(obj);
                    String str2 = this.U.a;
                    this.S = 1;
                    obj = this.T.c(this, str2, false);
                    if (obj == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
        }
    }
}
