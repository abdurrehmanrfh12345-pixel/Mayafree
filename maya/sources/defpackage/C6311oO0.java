package defpackage;

/* renamed from: oO0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6311oO0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ PM0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6311oO0(int i, PM0 pm0, CS cs) {
        super(2, cs);
        this.S = i;
        this.T = pm0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6311oO0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6311oO0(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C5056jN0 c5056jN0 = C5056jN0.a;
            this.R = 1;
            if (c5056jN0.g(this.S, this.T, this) == enumC7579tT) {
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
