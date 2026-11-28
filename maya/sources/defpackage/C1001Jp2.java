package defpackage;

/* renamed from: Jp2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C1001Jp2 extends AbstractC1105Kp2 {
    public final /* synthetic */ AbstractC1105Kp2 a;

    public C1001Jp2(AbstractC1105Kp2 abstractC1105Kp2) {
        this.a = abstractC1105Kp2;
    }

    @Override // defpackage.AbstractC1105Kp2
    public final Object read(DA0 da0) {
        if (da0.s0() != EA0.V) {
            return this.a.read(da0);
        }
        da0.c0();
        return null;
    }

    @Override // defpackage.AbstractC1105Kp2
    public final void write(KA0 ka0, Object obj) {
        if (obj == null) {
            ka0.D();
        } else {
            this.a.write(ka0, obj);
        }
    }
}
