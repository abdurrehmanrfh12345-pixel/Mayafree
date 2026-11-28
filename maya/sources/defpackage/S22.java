package defpackage;

/* loaded from: classes.dex */
public final class S22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ long S;
    public final /* synthetic */ C2723a32 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S22(long j, CS cs, C2723a32 c2723a32) {
        super(2, cs);
        this.S = j;
        this.T = c2723a32;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((S22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new S22(this.S, cs, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(this.S, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C2723a32 c2723a32 = this.T;
        C1279Mh1 c1279Mh1 = c2723a32.k;
        if (c1279Mh1 != null) {
            c1279Mh1.e();
        }
        c2723a32.k = null;
        return C0589Fq2.a;
    }
}
