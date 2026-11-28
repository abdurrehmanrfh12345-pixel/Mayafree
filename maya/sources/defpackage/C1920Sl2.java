package defpackage;

/* renamed from: Sl2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1920Sl2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2024Tl2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1920Sl2(C2024Tl2 c2024Tl2, CS cs) {
        super(2, cs);
        this.S = c2024Tl2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1920Sl2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1920Sl2(this.S, cs);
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
        C2024Tl2 c2024Tl2 = this.S;
        C8601xY1 c8601xY1 = c2024Tl2.a0.a;
        C3112bc0 c3112bc0 = new C3112bc0(11, obj2, c2024Tl2);
        this.R = 1;
        c8601xY1.getClass();
        C8601xY1.j(c8601xY1, c3112bc0, this);
        return enumC7579tT;
    }
}
