package defpackage;

/* loaded from: classes.dex */
public final class F22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C2723a32 T;
    public final /* synthetic */ C8970z12 U;
    public final /* synthetic */ boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F22(C2723a32 c2723a32, C8970z12 c8970z12, boolean z, CS cs) {
        super(2, cs);
        this.T = c2723a32;
        this.U = c8970z12;
        this.V = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((F22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        F22 f22 = new F22(this.T, this.U, this.V, cs);
        f22.S = obj;
        return f22;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C2723a32 c2723a32 = this.T;
                C8970z12 c8970z12 = this.U;
                boolean z = this.V;
                this.R = 1;
                if (C2723a32.g(c2723a32, c8970z12, z, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
