package defpackage;

/* renamed from: yH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8783yH1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3534dI1 S;
    public final /* synthetic */ Integer T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8783yH1(C3534dI1 c3534dI1, Integer num, CS cs) {
        super(2, cs);
        this.S = c3534dI1;
        this.T = num;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8783yH1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8783yH1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object j;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C3534dI1 c3534dI1 = this.S;
        if (i == 0) {
            LX2.c(obj);
            C4971j2 c4971j2 = c3534dI1.b;
            this.R = 1;
            C3841eW2 c3841eW2 = C4971j2.f;
            j = c4971j2.j(null, this);
            if (j == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            j = ((SK1) obj).N;
        }
        StringBuilder sb = new StringBuilder("relink after ");
        sb.append(this.T);
        sb.append(" ok=");
        sb.append(!(j instanceof RK1));
        String sb2 = sb.toString();
        c3534dI1.getClass();
        C3534dI1.L(sb2);
        c3534dI1.j();
        return C0589Fq2.a;
    }
}
