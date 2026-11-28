package defpackage;

/* renamed from: aF, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2768aF extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ AD S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2768aF(AD ad, CS cs) {
        super(2, cs);
        this.S = ad;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2768aF) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2768aF(this.S, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        C5520lE c5520lE;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            if (this.S.g) {
                this.R = 1;
                if (AbstractC4040fJ2.d(1300L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                c5520lE = C5520lE.a;
                this.R = 2;
                if (c5520lE.l(this) == enumC7579tT) {
                }
            }
        } else if (i == 1) {
            LX2.c(obj);
            c5520lE = C5520lE.a;
            this.R = 2;
            if (c5520lE.l(this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
