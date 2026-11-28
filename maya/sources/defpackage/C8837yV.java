package defpackage;

/* renamed from: yV, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8837yV extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C9087zV S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8837yV(C9087zV c9087zV, CS cs) {
        super(2, cs);
        this.S = c9087zV;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8837yV) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8837yV(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
            return C0589Fq2.a;
        }
        LX2.c(obj);
        Object obj2 = new Object();
        Object obj3 = new Object();
        Object obj4 = new Object();
        C9087zV c9087zV = this.S;
        C8601xY1 c8601xY1 = c9087zV.a0.a;
        C7761uC c7761uC = new C7761uC(obj2, obj3, obj4, c9087zV, 2);
        this.R = 1;
        c8601xY1.getClass();
        C8601xY1.j(c8601xY1, c7761uC, this);
        return enumC7579tT;
    }
}
