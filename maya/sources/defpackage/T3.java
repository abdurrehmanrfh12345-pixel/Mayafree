package defpackage;

/* loaded from: classes.dex */
public final class T3 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IW1 S;
    public final /* synthetic */ EnumC0576Fn1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T3(IW1 iw1, EnumC0576Fn1 enumC0576Fn1, CS cs) {
        super(2, cs);
        this.S = iw1;
        this.T = enumC0576Fn1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((T3) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new T3(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String str = this.T.N;
            this.R = 1;
            if (DT2.c(UU1.a(IW1.g, this.S.a), new C4593hW1(str, null), this) == enumC7579tT) {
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
