package defpackage;

/* renamed from: o5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6234o5 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ EnumC7733u5 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6234o5(EnumC7733u5 enumC7733u5, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.S = enumC7733u5;
        this.T = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6234o5) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6234o5(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        EnumC7733u5 enumC7733u5 = this.S;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.T;
        if (i == 0) {
            LX2.c(obj);
            if (enumC7733u5 == null) {
                interfaceC1367Nd1.setValue(null);
                return C0589Fq2.a;
            }
            if (((EnumC7733u5) interfaceC1367Nd1.getValue()) == null) {
                this.R = 1;
                if (AbstractC4040fJ2.d(700L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        interfaceC1367Nd1.setValue(enumC7733u5);
        return C0589Fq2.a;
    }
}
