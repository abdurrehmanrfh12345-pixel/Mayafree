package defpackage;

/* renamed from: ry1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7205ry1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C0204By1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7205ry1(boolean z, C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.T = z;
        this.U = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7205ry1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7205ry1 c7205ry1 = new C7205ry1(this.T, this.U, cs);
        c7205ry1.S = obj;
        return c7205ry1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.S;
            if (this.T) {
                this.S = interfaceC7329sT;
                this.R = 1;
                if (AbstractC4040fJ2.d(2000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C0204By1 c0204By1 = this.U;
        try {
            ((C0728Gz1) c0204By1.x.getValue()).b((C0308Cy1) c0204By1.d.getValue());
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}
