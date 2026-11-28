package defpackage;

/* renamed from: v70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7992v70 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ U80 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7992v70(U80 u80, int i) {
        super(0);
        this.O = i;
        this.P = u80;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                Q80 q80 = (Q80) this.P;
                long j = q80.b;
                return Float.valueOf(j > 0 ? ((float) q80.a) / ((float) j) : 0.0f);
            case 1:
                Q80 q802 = (Q80) this.P;
                long j2 = q802.b;
                return Float.valueOf(j2 > 0 ? ((float) q802.a) / ((float) j2) : 0.0f);
            default:
                Q80 q803 = (Q80) this.P;
                long j3 = q803.b;
                return Float.valueOf(j3 > 0 ? ((float) q803.a) / ((float) j3) : 0.0f);
        }
    }
}
