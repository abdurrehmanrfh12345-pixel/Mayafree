package defpackage;

/* renamed from: v61, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7989v61 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ E61 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7989v61(E61 e61, CS cs) {
        super(2, cs);
        this.T = e61;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7989v61) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C7989v61 c7989v61 = new C7989v61(this.T, cs);
        c7989v61.S = obj;
        return c7989v61;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0031 -> B:5:0x0034). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
            if (this.T.t) {
                this.T.e();
            }
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
                this.S = interfaceC7329sT;
                this.R = 1;
                if (AbstractC4040fJ2.d(250L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                if (this.T.t) {
                }
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                    return C0589Fq2.a;
                }
            }
        }
    }
}
