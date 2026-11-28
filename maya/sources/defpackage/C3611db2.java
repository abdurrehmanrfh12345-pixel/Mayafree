package defpackage;

/* renamed from: db2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3611db2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C3861eb2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3611db2(C3861eb2 c3861eb2, CS cs) {
        super(2, cs);
        this.T = c3861eb2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3611db2) r((CS) obj2, (C0329Dd2) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C3611db2 c3611db2 = new C3611db2(this.T, cs);
        c3611db2.S = obj;
        return c3611db2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C0329Dd2 c0329Dd2 = (C0329Dd2) this.S;
            C3360cb2 c3360cb2 = new C3360cb2(this.T, null);
            this.R = 1;
            if (AbstractC4574hR2.b(c0329Dd2, c3360cb2, this) == enumC7579tT) {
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
