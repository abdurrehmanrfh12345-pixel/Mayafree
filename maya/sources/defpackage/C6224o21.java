package defpackage;

/* renamed from: o21, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6224o21 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int R;
    public int S;
    public /* synthetic */ String T;
    public /* synthetic */ String U;
    public final /* synthetic */ C9114zb2 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6224o21(C9114zb2 c9114zb2, CS cs, int i) {
        super(3, cs);
        this.R = i;
        this.V = c9114zb2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        String str2 = (String) obj2;
        CS cs = (CS) obj3;
        switch (this.R) {
            case 0:
                C6224o21 c6224o21 = new C6224o21(this.V, cs, 0);
                c6224o21.T = str;
                c6224o21.U = str2;
                return c6224o21.u(C0589Fq2.a);
            default:
                C6224o21 c6224o212 = new C6224o21(this.V, cs, 1);
                c6224o212.T = str;
                c6224o212.U = str2;
                return c6224o212.u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        switch (this.R) {
            case 0:
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                int i = this.S;
                if (i == 0) {
                    LX2.c(obj);
                    String str = this.T;
                    String str2 = this.U;
                    this.T = null;
                    this.S = 1;
                    obj = C9114zb2.q(this.V, str, str2, this);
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
            default:
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                int i2 = this.S;
                if (i2 == 0) {
                    LX2.c(obj);
                    String str3 = this.T;
                    String str4 = this.U;
                    this.T = null;
                    this.S = 1;
                    obj = C9114zb2.q(this.V, str3, str4, this);
                    if (obj == enumC7579tT2) {
                        return enumC7579tT2;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return obj;
        }
    }
}
