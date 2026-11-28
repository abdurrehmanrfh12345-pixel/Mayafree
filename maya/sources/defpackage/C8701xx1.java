package defpackage;

/* renamed from: xx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8701xx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0204By1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8701xx1(C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.S = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8701xx1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8701xx1(this.S, cs);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [vd2, Jf0] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            M92 m92 = this.S.b;
            ?? abstractC8122vd2 = new AbstractC8122vd2(2, null);
            this.R = 1;
            obj = AbstractC7070rQ2.j(m92, abstractC8122vd2, this);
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
