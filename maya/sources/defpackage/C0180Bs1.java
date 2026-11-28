package defpackage;

/* renamed from: Bs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0180Bs1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C5682ls1 S;
    public final /* synthetic */ C3677ds1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0180Bs1(C5682ls1 c5682ls1, C3677ds1 c3677ds1, CS cs) {
        super(2, cs);
        this.S = c5682ls1;
        this.T = c3677ds1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0180Bs1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0180Bs1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            String str = this.T.a;
            this.R = 1;
            C5682ls1 c5682ls1 = this.S;
            c5682ls1.getClass();
            Object b = c5682ls1.b(new C4909in(str, 14), this);
            if (b != enumC7579tT) {
                b = c0589Fq2;
            }
            if (b == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return c0589Fq2;
    }
}
