package defpackage;

/* renamed from: n22, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5975n22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C2723a32 T;
    public final /* synthetic */ UG1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5975n22(C2723a32 c2723a32, UG1 ug1, CS cs) {
        super(2, cs);
        this.T = c2723a32;
        this.U = ug1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5975n22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C5975n22 c5975n22 = new C5975n22(this.T, this.U, cs);
        c5975n22.S = obj;
        return c5975n22;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C2723a32 c2723a32 = this.T;
                C8970z12 c8970z12 = (C8970z12) this.U.N;
                this.R = 1;
                C3160bo0 c3160bo0 = C2723a32.I;
                obj = c2723a32.J(c8970z12, this);
                if (obj == enumC7579tT) {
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
