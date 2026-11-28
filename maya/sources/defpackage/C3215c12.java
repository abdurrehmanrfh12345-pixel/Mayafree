package defpackage;

/* renamed from: c12, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3215c12 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C3967f12 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3215c12(C3967f12 c3967f12, CS cs) {
        super(2, cs);
        this.T = c3967f12;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3215c12) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3215c12 c3215c12 = new C3215c12(this.T, cs);
        c3215c12.S = obj;
        return c3215c12;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            C3967f12 c3967f12 = this.T;
            C2965b12 c2965b12 = new C2965b12(c3967f12, null);
            Z02 z02 = new Z02(c3967f12, 2);
            this.R = 1;
            if (AbstractC3380cg2.d(c0329Dd2, c2965b12, z02, this, 3) == enumC7579tT) {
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
