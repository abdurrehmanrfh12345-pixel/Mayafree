package defpackage;

/* renamed from: dI0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3533dI0 extends AbstractC8122vd2 implements InterfaceC1063Kf0 {
    public final /* synthetic */ int R;
    public /* synthetic */ EnumC2336Wl2 S;
    public /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3533dI0(int i, int i2, CS cs) {
        super(i, cs);
        this.R = i2;
    }

    @Override // defpackage.InterfaceC1063Kf0
    public final Object i(Object obj, Object obj2, Object obj3) {
        switch (this.R) {
            case 0:
                C3533dI0 c3533dI0 = new C3533dI0(3, 0, (CS) obj3);
                c3533dI0.S = (EnumC2336Wl2) obj;
                c3533dI0.T = (EnumC4787iI0) obj2;
                return c3533dI0.u(C0589Fq2.a);
            default:
                C3533dI0 c3533dI02 = new C3533dI0(3, 1, (CS) obj3);
                c3533dI02.T = (V41) obj;
                c3533dI02.S = (EnumC2336Wl2) obj2;
                return c3533dI02.u(C0589Fq2.a);
        }
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC2336Wl2 enumC2336Wl2;
        switch (this.R) {
            case 0:
                LX2.c(obj);
                EnumC2336Wl2 enumC2336Wl22 = this.S;
                switch (((EnumC4787iI0) this.T).ordinal()) {
                    case 0:
                    case 2:
                    case 4:
                        enumC2336Wl2 = EnumC2336Wl2.O;
                        break;
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                        enumC2336Wl2 = EnumC2336Wl2.N;
                        break;
                    default:
                        throw new RuntimeException();
                }
                return enumC2336Wl22.compareTo(enumC2336Wl2) >= 0 ? enumC2336Wl22 : enumC2336Wl2;
            default:
                LX2.c(obj);
                return new C1727Qp1((V41) this.T, this.S);
        }
    }
}
