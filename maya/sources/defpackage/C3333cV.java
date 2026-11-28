package defpackage;

/* renamed from: cV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3333cV extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC0959Jf0 S;
    public final /* synthetic */ AU T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3333cV(InterfaceC0959Jf0 interfaceC0959Jf0, AU au, CS cs) {
        super(2, cs);
        this.S = interfaceC0959Jf0;
        this.T = au;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3333cV) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3333cV(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            Object obj2 = this.T.b;
            this.R = 1;
            obj = this.S.j(obj2, this);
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
    }
}
