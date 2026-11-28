package defpackage;

/* renamed from: i9, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4750i9 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C7749u9 P;
    public final /* synthetic */ RG1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4750i9(C7749u9 c7749u9, RG1 rg1, int i) {
        super(2);
        this.O = i;
        this.P = c7749u9;
        this.Q = rg1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        switch (this.O) {
            case 0:
                float floatValue = ((Number) obj).floatValue();
                float floatValue2 = ((Number) obj2).floatValue();
                C6027nF2 c6027nF2 = this.P.a;
                ((C2559Yp1) c6027nF2.j).i(floatValue);
                ((C2559Yp1) c6027nF2.k).i(floatValue2);
                this.Q.N = floatValue;
                return C0589Fq2.a;
            default:
                float floatValue3 = ((Number) obj).floatValue();
                float floatValue4 = ((Number) obj2).floatValue();
                C6027nF2 c6027nF22 = this.P.a;
                ((C2559Yp1) c6027nF22.j).i(floatValue3);
                ((C2559Yp1) c6027nF22.k).i(floatValue4);
                this.Q.N = floatValue3;
                return C0589Fq2.a;
        }
    }
}
