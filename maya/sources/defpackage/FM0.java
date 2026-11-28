package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class FM0 extends AbstractC1790Rf0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int V;
    public final /* synthetic */ float W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FM0(float f, int i) {
        super(2, AbstractC6209nz0.class, "at", "invoke$at(IFFF)J", 0);
        this.V = i;
        this.W = f;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        float floatValue = ((Number) obj).floatValue();
        float floatValue2 = ((Number) obj2).floatValue();
        int i = 0;
        float f = floatValue;
        float f2 = floatValue2;
        while (i < this.V) {
            float f3 = 15.0f - f;
            i++;
            f = f2;
            f2 = f3;
        }
        float f4 = this.W;
        return new C7891ui1(HO2.a(f2 * f4, f * f4));
    }
}
