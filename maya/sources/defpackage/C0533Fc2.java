package defpackage;

/* renamed from: Fc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0533Fc2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ InterfaceC5592lW S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0533Fc2(C5842mW c5842mW, CS cs) {
        super(2, cs);
        this.S = c5842mW;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0533Fc2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0533Fc2((C5842mW) this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            obj = this.S.J(this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return new C7897uk(obj);
    }
}
