package defpackage;

/* renamed from: xr1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8677xr1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C1631Pr1 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8677xr1(C1631Pr1 c1631Pr1, String str, CS cs) {
        super(2, cs);
        this.S = c1631Pr1;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8677xr1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8677xr1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        String str = this.T;
        C1631Pr1 c1631Pr1 = this.S;
        try {
            if (i == 0) {
                LX2.c(obj);
                this.R = 1;
                if (C1631Pr1.e(c1631Pr1, str, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
            c1631Pr1.k.remove(str);
            return C0589Fq2.a;
        } catch (Throwable th) {
            c1631Pr1.k.remove(str);
            throw th;
        }
    }
}
