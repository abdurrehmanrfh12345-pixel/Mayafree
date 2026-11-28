package defpackage;

/* renamed from: yq2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8924yq2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC1151Lb0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8924yq2(InterfaceC1151Lb0 interfaceC1151Lb0, CS cs) {
        super(2, cs);
        this.T = interfaceC1151Lb0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8924yq2) r((CS) obj2, obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C8924yq2 c8924yq2 = new C8924yq2(this.T, cs);
        c8924yq2.S = obj;
        return c8924yq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            Object obj2 = this.S;
            this.R = 1;
            if (this.T.n(obj2, this) == enumC7579tT) {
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
