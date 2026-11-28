package defpackage;

/* renamed from: s41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7231s41 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ U41 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7231s41(U41 u41, CS cs) {
        super(2, cs);
        this.T = u41;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7231s41) r((CS) obj2, (String) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7231s41 c7231s41 = new C7231s41(this.T, cs);
        c7231s41.S = obj;
        return c7231s41;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            String str = (String) this.S;
            G81 m = G81.o.m(this.T.a);
            this.R = 1;
            obj = m.i(str, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return ((C6498p81) obj).a;
    }
}
