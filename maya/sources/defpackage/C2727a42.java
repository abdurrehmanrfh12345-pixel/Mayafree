package defpackage;

/* renamed from: a42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2727a42 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C0204By1 S;
    public final /* synthetic */ C3299cM1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2727a42(C0204By1 c0204By1, C3299cM1 c3299cM1, CS cs) {
        super(2, cs);
        this.S = c0204By1;
        this.T = c3299cM1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2727a42) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2727a42(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            ME1 me1 = this.S.i;
            Z32 z32 = new Z32(this.T, null);
            this.R = 1;
            obj = AbstractC7070rQ2.j(me1, z32, this);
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
