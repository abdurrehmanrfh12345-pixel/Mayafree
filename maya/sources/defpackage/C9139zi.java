package defpackage;

/* renamed from: zi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9139zi extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0034Ai S;
    public final /* synthetic */ C7045rK1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9139zi(C0034Ai c0034Ai, C7045rK1 c7045rK1, CS cs) {
        super(2, cs);
        this.S = c0034Ai;
        this.T = c7045rK1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9139zi) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C9139zi(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C2856ab c2856ab = this.S.R;
            this.R = 1;
            obj = c2856ab.b(this.T, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return obj;
    }
}
