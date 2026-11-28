package defpackage;

/* renamed from: lU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5585lU0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ C5218k10 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5585lU0(InterfaceC7329sT interfaceC7329sT, C5218k10 c5218k10, int i) {
        super(0);
        this.O = i;
        this.P = interfaceC7329sT;
        this.Q = c5218k10;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                KX2.d(this.P, null, 0, new C5335kU0(this.Q, null), 3);
                C0030Ah.N.f("drawer");
                return C0589Fq2.a;
            case 1:
                KX2.d(this.P, null, 0, new C6335oU0(this.Q, null), 3);
                return C0589Fq2.a;
            default:
                C5218k10 c5218k10 = this.Q;
                if (((Boolean) ((InterfaceC0543Ff0) c5218k10.a.d).l(EnumC5469l10.N)).booleanValue()) {
                    KX2.d(this.P, null, 0, new C7629tf1(c5218k10, null), 3);
                }
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5585lU0(C5218k10 c5218k10, AS as) {
        super(0);
        this.O = 2;
        this.Q = c5218k10;
        this.P = as;
    }
}
