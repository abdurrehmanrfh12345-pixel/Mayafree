package defpackage;

/* renamed from: zx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9202zx2 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C1552Ox2 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9202zx2(C1552Ox2 c1552Ox2, int i) {
        super(1);
        this.O = i;
        this.P = c1552Ox2;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                this.P.getClass();
                C1552Ox2.q0((String) obj);
                return C0589Fq2.a;
            case 1:
                P61 p61 = (P61) obj;
                if (p61 != this.P.d0) {
                    this.P.d0 = p61;
                    C1552Ox2.q0("BARGE setting mode=" + p61.N + " route_taken=" + this.P.f0);
                }
                return C0589Fq2.a;
            case 2:
                this.P.d.l((byte[]) obj);
                return C0589Fq2.a;
            case 3:
                int intValue = ((Number) obj).intValue();
                C1552Ox2 c1552Ox2 = this.P;
                FL fl = c1552Ox2.s1;
                if (fl != null && fl.h && c1552Ox2.U(250L)) {
                    try {
                        FL fl2 = c1552Ox2.s1;
                        if (fl2 != null && c1552Ox2.T2 == 3 && !c1552Ox2.C2 && fl2.f == intValue && fl2.g && !fl2.j && fl2.h && !fl2.i) {
                            fl2.i = true;
                            int i = c1552Ox2.z2;
                            c1552Ox2.x2.unlock();
                            c1552Ox2.h(1L, new C0305Cx2(c1552Ox2, i, 6));
                        }
                    } finally {
                        c1552Ox2.x2.unlock();
                    }
                }
                return C0589Fq2.a;
            case 4:
                this.P.S("pause: ".concat((String) obj), true);
                return C0589Fq2.a;
            default:
                this.P.getClass();
                C1552Ox2.q0((String) obj);
                return C0589Fq2.a;
        }
    }
}
