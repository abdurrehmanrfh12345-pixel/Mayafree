package defpackage;

/* renamed from: by1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3200by1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public AbstractC4701hx1 R;
    public int S;
    public final /* synthetic */ C0204By1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3200by1(C0204By1 c0204By1, String str, int i, CS cs) {
        super(2, cs);
        this.T = c0204By1;
        this.U = str;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3200by1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3200by1(this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0092 A[RETURN] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object i;
        AbstractC4701hx1 abstractC4701hx1;
        C0204By1 c0204By1;
        int i2;
        Object h;
        C7878uf0 c7878uf0;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i3 = this.S;
        int i4 = this.V;
        String str = this.U;
        C0204By1 c0204By12 = this.T;
        if (i3 == 0) {
            LX2.c(obj);
            C1447Nx1 c1447Nx1 = new C1447Nx1(str, i4, 2);
            this.S = 1;
            i = C0204By1.i(this.T, 0L, c1447Nx1, this, 3);
            if (i == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    return C0589Fq2.a;
                }
                abstractC4701hx1 = this.R;
                LX2.c(obj);
                h = obj;
                c0204By1 = c0204By12;
                i2 = 3;
                AbstractC2825aT0 abstractC2825aT0 = (AbstractC2825aT0) h;
                if ((abstractC4701hx1 instanceof C4199fx1) && (abstractC2825aT0 instanceof VS0)) {
                    c7878uf0 = new C7878uf0(c0204By1, 7);
                    this.R = null;
                    this.S = i2;
                    C0555Fi0 c0555Fi0 = C0204By1.Y;
                    if (c0204By1.y(c7878uf0, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return C0589Fq2.a;
            }
            LX2.c(obj);
            i = obj;
        }
        abstractC4701hx1 = (AbstractC4701hx1) i;
        C0555Fi0 c0555Fi02 = C0204By1.Y;
        c0204By12.getClass();
        c0204By1 = c0204By12;
        i2 = 3;
        C1343Mx1 c1343Mx1 = new C1343Mx1(c0204By12, str, C0204By1.s(abstractC4701hx1), i4, 1);
        this.R = abstractC4701hx1;
        this.S = 2;
        h = KX2.h(c0204By1.u, new C2279Vx1(c1343Mx1, null), this);
        if (h == enumC7579tT) {
            return enumC7579tT;
        }
        AbstractC2825aT0 abstractC2825aT02 = (AbstractC2825aT0) h;
        if (abstractC4701hx1 instanceof C4199fx1) {
            c7878uf0 = new C7878uf0(c0204By1, 7);
            this.R = null;
            this.S = i2;
            C0555Fi0 c0555Fi03 = C0204By1.Y;
            if (c0204By1.y(c7878uf0, this) == enumC7579tT) {
            }
        }
        return C0589Fq2.a;
    }
}
