package defpackage;

/* renamed from: ps0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6681ps0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C7680ts0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6681ps0(C7680ts0 c7680ts0, CS cs) {
        super(2, cs);
        this.S = c7680ts0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6681ps0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6681ps0(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C7680ts0 c7680ts0 = this.S;
        if (i == 0) {
            LX2.c(obj);
            long j = c7680ts0.g;
            this.R = 1;
            if (AbstractC4040fJ2.d(j, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        c7680ts0.o();
        return C0589Fq2.a;
    }
}
