package defpackage;

/* renamed from: u22, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7724u22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2723a32 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ int U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7724u22(C2723a32 c2723a32, String str, int i, CS cs) {
        super(2, cs);
        this.S = c2723a32;
        this.T = str;
        this.U = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7724u22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7724u22(this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        try {
            if (i == 0) {
                LX2.c(obj);
                C2723a32 c2723a32 = this.S;
                String str = this.T;
                int i2 = this.U;
                this.R = 1;
                if (C2723a32.h(c2723a32, str, i2, this) == enumC7579tT) {
                    return enumC7579tT;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
            }
        } catch (Exception e) {
            e.getMessage();
        }
        return C0589Fq2.a;
    }
}
