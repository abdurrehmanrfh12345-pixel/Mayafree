package defpackage;

/* renamed from: i7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4742i7 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C8237w6 S;
    public final /* synthetic */ C8741y7 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4742i7(C8237w6 c8237w6, C8741y7 c8741y7, CS cs) {
        super(2, cs);
        this.S = c8237w6;
        this.T = c8741y7;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4742i7) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4742i7(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C8237w6 c8237w6 = this.S;
            C7987v6 c7987v6 = c8237w6.a;
            C4491h7 c4491h7 = new C4491h7(c8237w6, this.T, null);
            this.R = 1;
            if (c7987v6.e(c4491h7, this) == enumC7579tT) {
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
