package defpackage;

/* renamed from: Qt, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1741Qt extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ C1569Pc S;
    public final /* synthetic */ float T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ C1845Rt V;
    public final /* synthetic */ InterfaceC1139Ky0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1741Qt(C1569Pc c1569Pc, float f, boolean z, C1845Rt c1845Rt, InterfaceC1139Ky0 interfaceC1139Ky0, CS cs) {
        super(2, cs);
        this.S = c1569Pc;
        this.T = f;
        this.U = z;
        this.V = c1845Rt;
        this.W = interfaceC1139Ky0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1741Qt) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1741Qt(this.S, this.T, this.U, this.V, this.W, cs);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            C1569Pc c1569Pc = this.S;
            float f = ((LZ) c1569Pc.e.getValue()).N;
            float f2 = this.T;
            if (!LZ.a(f, f2)) {
                if (this.U) {
                    float f3 = ((LZ) c1569Pc.e.getValue()).N;
                    C1845Rt c1845Rt = this.V;
                    SB1 sb1 = LZ.a(f3, c1845Rt.b) ? new SB1(0L) : LZ.a(f3, c1845Rt.d) ? new Object() : LZ.a(f3, c1845Rt.c) ? new Object() : null;
                    this.R = 2;
                    if (F20.a(c1569Pc, f2, sb1, this.W, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    LZ lz = new LZ(f2);
                    this.R = 1;
                    if (c1569Pc.e(this, lz) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        return C0589Fq2.a;
    }
}
