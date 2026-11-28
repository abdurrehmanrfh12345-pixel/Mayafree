package defpackage;

/* renamed from: rs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7181rs1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C1631Pr1 S;
    public final /* synthetic */ C6432os1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7181rs1(C1631Pr1 c1631Pr1, C6432os1 c6432os1, CS cs) {
        super(2, cs);
        this.S = c1631Pr1;
        this.T = c6432os1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7181rs1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7181rs1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String str = this.T.a;
            this.R = 1;
            if (this.S.g(str, this) == enumC7579tT) {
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
