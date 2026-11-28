package defpackage;

/* renamed from: cL1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C3295cL1 implements CZ {
    public final /* synthetic */ int N;
    public final /* synthetic */ C4298gL1 O;

    public /* synthetic */ C3295cL1(C4298gL1 c4298gL1, int i) {
        this.N = i;
        this.O = c4298gL1;
    }

    @Override // defpackage.CZ
    public final double d(double d) {
        switch (this.N) {
            case 0:
                return BU2.j(this.O.k.d(d), r0.e, r0.f);
            default:
                return this.O.n.d(BU2.j(d, r0.e, r0.f));
        }
    }
}
