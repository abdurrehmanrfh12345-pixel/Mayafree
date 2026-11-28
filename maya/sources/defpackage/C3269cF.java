package defpackage;

/* renamed from: cF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3269cF extends AbstractC8122vd2 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int R;
    public int S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3269cF(int i, int i2, CS cs) {
        super(1, cs);
        this.R = i2;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        CS cs = (CS) obj;
        switch (this.R) {
            case 0:
                return new C3269cF(this.T, 0, cs).u(C0589Fq2.a);
            case 1:
                return new C3269cF(this.T, 1, cs).u(C0589Fq2.a);
            default:
                return new C3269cF(this.T, 2, cs).u(C0589Fq2.a);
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
                    C5520lE c5520lE = C5520lE.a;
                    this.S = 1;
                    if (c5520lE.k(this.T, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            case 1:
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                int i2 = this.S;
                if (i2 == 0) {
                    LX2.c(obj);
                    C5520lE c5520lE2 = C5520lE.a;
                    this.S = 1;
                    if (c5520lE2.o(this.T, this) == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
            default:
                EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                int i3 = this.S;
                if (i3 == 0) {
                    LX2.c(obj);
                    C5520lE c5520lE3 = C5520lE.a;
                    DD dd = DD.N;
                    this.S = 1;
                    if (c5520lE3.G(this.T, dd, this) == enumC7579tT3) {
                        return enumC7579tT3;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return C0589Fq2.a;
        }
    }
}
