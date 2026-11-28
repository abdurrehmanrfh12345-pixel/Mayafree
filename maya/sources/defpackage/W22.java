package defpackage;

/* loaded from: classes.dex */
public final class W22 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C2723a32 S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W22(C2723a32 c2723a32, String str, CS cs) {
        super(2, cs);
        this.S = c2723a32;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((W22) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new W22(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        String str = this.T;
        if (i == 0) {
            LX2.c(obj);
            C2909ao0 c2909ao0 = this.S.c;
            this.R = 1;
            C5744m71 c5744m71 = C2909ao0.d;
            c2909ao0.getClass();
            obj = KX2.h(AbstractC7349sY.b, new C2342Wn0(c2909ao0, str, "", null), this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C7164ro0 c7164ro0 = (C7164ro0) obj;
        if (c7164ro0 != null) {
            return new C1727Qp1(str, c7164ro0);
        }
        return null;
    }
}
