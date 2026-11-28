package defpackage;

/* renamed from: Dk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0356Dk1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ C0460Ek1 T;
    public final /* synthetic */ J40 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0356Dk1(C0460Ek1 c0460Ek1, J40 j40, CS cs) {
        super(2, cs);
        this.T = c0460Ek1;
        this.U = j40;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0356Dk1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0356Dk1 c0356Dk1 = new C0356Dk1(this.T, this.U, cs);
        c0356Dk1.S = obj;
        return c0356Dk1;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C0460Ek1 c0460Ek1 = this.T;
                J40 j40 = this.U;
                E40 e40 = c0460Ek1.b;
                Object obj2 = new Object();
                C0644Ge1 c0644Ge1 = C0644Ge1.i0;
                this.R = 1;
                obj = ((GA1) e40).j(j40, obj2, 10000L, 20000L, c0644Ge1, this);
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
