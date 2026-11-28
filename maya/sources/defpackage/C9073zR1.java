package defpackage;

/* renamed from: zR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9073zR1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ IW1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9073zR1(IW1 iw1, CS cs) {
        super(2, cs);
        this.S = iw1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9073zR1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C9073zR1(this.S, cs);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [vd2, Jf0] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (DT2.c(UU1.a(IW1.g, this.S.a), new AbstractC8122vd2(2, null), this) == enumC7579tT) {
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
