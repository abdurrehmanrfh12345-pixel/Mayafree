package defpackage;

/* renamed from: t92, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7502t92 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ int T;
    public final /* synthetic */ InterfaceC0439Ef0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7502t92(int i, C7252s92 c7252s92, CS cs) {
        super(2, cs);
        this.T = i;
        this.U = c7252s92;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7502t92) r((CS) obj2, (C3495d82) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7502t92 c7502t92 = new C7502t92(this.T, (C7252s92) this.U, cs);
        c7502t92.S = obj;
        return c7502t92;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C3495d82 c3495d82 = (C3495d82) this.S;
            C7752u92 c7752u92 = C7752u92.a;
            this.R = 1;
            obj = KX2.h(AbstractC7349sY.b, new C5503l92(c3495d82, this.T, this.U, null), this);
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
