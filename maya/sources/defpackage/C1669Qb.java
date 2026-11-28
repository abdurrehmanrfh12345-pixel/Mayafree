package defpackage;

/* renamed from: Qb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1669Qb extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ YA1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1669Qb(YA1 ya1, CS cs) {
        super(2, cs);
        this.T = ya1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1669Qb) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C1669Qb c1669Qb = new C1669Qb(this.T, cs);
        c1669Qb.S = obj;
        return c1669Qb;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0040 -> B:5:0x0043). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        InterfaceC7329sT interfaceC7329sT;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC7329sT = (InterfaceC7329sT) this.S;
            LX2.c(obj);
            YA1 ya1 = this.T;
            int[] iArr = ya1.q0;
            int i2 = iArr[0];
            int i3 = iArr[1];
            ya1.b0.getLocationOnScreen(iArr);
            if (i2 == iArr[0] || i3 != iArr[1]) {
                ya1.l();
            }
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
                G1 g1 = G1.q0;
                this.S = interfaceC7329sT;
                this.R = 1;
                InterfaceC5580lT interfaceC5580lT = this.O;
                AbstractC3637di0.n(interfaceC5580lT.P(C7363sb1.j0));
                if (AbstractC7542tJ2.f(interfaceC5580lT).z(g1, this) == enumC7579tT) {
                    return enumC7579tT;
                }
                YA1 ya12 = this.T;
                int[] iArr2 = ya12.q0;
                int i22 = iArr2[0];
                int i32 = iArr2[1];
                ya12.b0.getLocationOnScreen(iArr2);
                if (i22 == iArr2[0]) {
                }
                ya12.l();
                if (AbstractC5815mP0.d(interfaceC7329sT)) {
                    return C0589Fq2.a;
                }
            }
        }
    }
}
