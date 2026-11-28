package defpackage;

/* renamed from: Pt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1637Pt extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C7121rd1 S;
    public final /* synthetic */ C6986r52 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1637Pt(C7121rd1 c7121rd1, C6986r52 c6986r52, CS cs) {
        super(2, cs);
        this.S = c7121rd1;
        this.T = c6986r52;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1637Pt) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1637Pt(this.S, this.T, cs);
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
        C8601xY1 c8601xY1 = this.S.a;
        C1533Ot c1533Ot = new C1533Ot(this.T, 0);
        this.R = 1;
        c8601xY1.getClass();
        C8601xY1.j(c8601xY1, c1533Ot, this);
        return enumC7579tT;
    }
}
