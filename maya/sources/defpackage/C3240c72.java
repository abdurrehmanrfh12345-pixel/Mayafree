package defpackage;

/* renamed from: c72, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3240c72 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C3354ca0 S;
    public final /* synthetic */ V90 T;
    public final /* synthetic */ InterfaceC7329sT U;
    public final /* synthetic */ C6986r52 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3240c72(C3354ca0 c3354ca0, V90 v90, AS as, C6986r52 c6986r52, CS cs) {
        super(2, cs);
        this.S = c3354ca0;
        this.T = v90;
        this.U = as;
        this.V = c6986r52;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3240c72) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3240c72(this.S, this.T, (AS) this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        C3354ca0 c3354ca0 = this.S;
        if (i == 0) {
            LX2.c(obj);
            LV lv = AbstractC7349sY.b;
            C2990b72 c2990b72 = new C2990b72(c3354ca0, this.T, null);
            this.R = 1;
            if (KX2.h(lv, c2990b72, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        AbstractC7966v03.g(this.U, this.V, c3354ca0);
        return C0589Fq2.a;
    }
}
