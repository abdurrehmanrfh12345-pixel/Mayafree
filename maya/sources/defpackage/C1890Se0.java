package defpackage;

/* renamed from: Se0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1890Se0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C4536hI0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1890Se0(C4536hI0 c4536hI0, CS cs) {
        super(2, cs);
        this.S = c4536hI0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1890Se0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1890Se0(this.S, cs);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [vd2, Jf0] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            ME1 me1 = this.S.p;
            ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
            this.R = 1;
            obj = AbstractC7070rQ2.j(me1, abstractC8122vd2, this);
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
