package defpackage;

/* loaded from: classes2.dex */
public final class E92 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ K92 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E92(C1880Sb2 c1880Sb2, CS cs) {
        super(2, cs);
        this.T = c1880Sb2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        ((E92) r((CS) obj2, (InterfaceC1151Lb0) obj)).u(C0589Fq2.a);
        return EnumC7579tT.N;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        E92 e92 = new E92((C1880Sb2) this.T, cs);
        e92.S = obj;
        return e92;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            int i2 = 10;
            C3112bc0 c3112bc0 = new C3112bc0(i2, new Object(), (InterfaceC1151Lb0) this.S);
            this.R = 1;
            if (this.T.a(c3112bc0, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        throw new RuntimeException();
    }
}
