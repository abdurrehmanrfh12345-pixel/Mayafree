package defpackage;

/* renamed from: al2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2899al2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2785aJ0 S;
    public final /* synthetic */ C7121rd1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2899al2(C2785aJ0 c2785aJ0, C7121rd1 c7121rd1, CS cs) {
        super(2, cs);
        this.S = c2785aJ0;
        this.T = c7121rd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2899al2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2899al2(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            return C0589Fq2.a;
        }
        LX2.c(obj);
        this.R = 1;
        C2785aJ0 c2785aJ0 = this.S;
        c2785aJ0.getClass();
        C9121zd1 c9121zd1 = new C9121zd1();
        C8601xY1 c8601xY1 = this.T.a;
        C3112bc0 c3112bc0 = new C3112bc0(2, c9121zd1, c2785aJ0);
        c8601xY1.getClass();
        C8601xY1.j(c8601xY1, c3112bc0, this);
        return enumC7579tT;
    }
}
