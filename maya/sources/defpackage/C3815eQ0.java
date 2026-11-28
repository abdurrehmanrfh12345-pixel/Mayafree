package defpackage;

/* renamed from: eQ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3815eQ0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C6761qB2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3815eQ0(C6761qB2 c6761qB2, CS cs) {
        super(2, cs);
        this.S = c6761qB2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3815eQ0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3815eQ0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C3565dQ0 c3565dQ0 = new C3565dQ0(this.S, null);
            this.R = 1;
            obj = AbstractC6067nP2.e(55000L, c3565dQ0, this);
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
