package defpackage;

/* renamed from: bS1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3073bS1 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C8827yS1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3073bS1(C8827yS1 c8827yS1, int i) {
        super(1);
        this.O = i;
        this.P = c8827yS1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        VR1 vr1;
        VR1 vr12;
        boolean z;
        switch (this.O) {
            case 0:
                return new O2(this.P, 14);
            case 1:
                long longValue = ((Number) obj).longValue();
                C8827yS1 c8827yS1 = this.P;
                if (c8827yS1.a.a().a(longValue)) {
                    c8827yS1.n();
                    c8827yS1.p();
                }
                return C0589Fq2.a;
            case 2:
                long longValue2 = ((Number) obj).longValue();
                C8827yS1 c8827yS12 = this.P;
                if (c8827yS12.a.a().a(longValue2)) {
                    c8827yS12.i();
                    c8827yS12.m(null);
                }
                return C0589Fq2.a;
            case 3:
                long longValue3 = ((Number) obj).longValue();
                C8827yS1 c8827yS13 = this.P;
                WR1 e = c8827yS13.e();
                if (e != null && (vr12 = e.a) != null && longValue3 == vr12.c) {
                    c8827yS13.n.setValue(null);
                }
                WR1 e2 = c8827yS13.e();
                if (e2 != null && (vr1 = e2.b) != null && longValue3 == vr1.c) {
                    c8827yS13.o.setValue(null);
                }
                if (c8827yS13.a.a().a(longValue3)) {
                    c8827yS13.p();
                }
                return C0589Fq2.a;
            case 4:
                GD0 gd0 = (GD0) obj;
                C8827yS1 c8827yS14 = this.P;
                c8827yS14.k = gd0;
                if (c8827yS14.d() && c8827yS14.e() != null) {
                    C7891ui1 c7891ui1 = gd0 != null ? new C7891ui1(gd0.g(0L)) : null;
                    if (!TX2.b(c8827yS14.j, c7891ui1)) {
                        c8827yS14.j = c7891ui1;
                        c8827yS14.n();
                        c8827yS14.p();
                    }
                }
                return C0589Fq2.a;
            case 5:
                EnumC1778Rc0 enumC1778Rc0 = (EnumC1778Rc0) obj;
                boolean a = enumC1778Rc0.a();
                C8827yS1 c8827yS15 = this.P;
                if (!a && c8827yS15.d()) {
                    c8827yS15.i();
                }
                c8827yS15.i.setValue(Boolean.valueOf(enumC1778Rc0.a()));
                return C0589Fq2.a;
            case 6:
                this.P.l(((Boolean) obj).booleanValue());
                return C0589Fq2.a;
            case 7:
                if (YJ2.a.f(((C4257gB0) obj).a) == 17) {
                    this.P.b();
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                this.P.m((WR1) obj);
                return C0589Fq2.a;
        }
    }
}
