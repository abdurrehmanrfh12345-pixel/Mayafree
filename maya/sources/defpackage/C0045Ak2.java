package defpackage;

/* renamed from: Ak2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0045Ak2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC2640Zj2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0045Ak2(InterfaceC2640Zj2 interfaceC2640Zj2, CS cs) {
        super(2, cs);
        this.T = interfaceC2640Zj2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0045Ak2) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0045Ak2 c0045Ak2 = new C0045Ak2(this.T, cs);
        c0045Ak2.S = obj;
        return c0045Ak2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            this.R = 1;
            if (AbstractC2710a03.d(c0329Dd2, this.T, this) == enumC7579tT) {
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
