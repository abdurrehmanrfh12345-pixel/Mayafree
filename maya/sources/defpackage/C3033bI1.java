package defpackage;

/* renamed from: bI1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3033bI1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3534dI1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3033bI1(C3534dI1 c3534dI1, CS cs) {
        super(2, cs);
        this.S = c3534dI1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3033bI1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3033bI1(this.S, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0028 -> B:5:0x002b). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            if (!(this.S.B instanceof C1022Jv)) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            this.S.d(C5442kv.a);
            if (!(this.S.B instanceof C1022Jv)) {
                this.R = 1;
                if (AbstractC4040fJ2.d(1000L, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                this.S.d(C5442kv.a);
                if (!(this.S.B instanceof C1022Jv)) {
                    return C0589Fq2.a;
                }
            }
        }
    }
}
