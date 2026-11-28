package defpackage;

/* loaded from: classes.dex */
public final class WV implements ZP1 {
    public final /* synthetic */ XV a;

    public WV(XV xv) {
        this.a = xv;
    }

    @Override // defpackage.ZP1
    public final float a(float f) {
        if (Float.isNaN(f)) {
            return 0.0f;
        }
        XV xv = this.a;
        float floatValue = ((Number) xv.a.l(Float.valueOf(f))).floatValue();
        xv.e.setValue(Boolean.valueOf(floatValue > 0.0f));
        xv.f.setValue(Boolean.valueOf(floatValue < 0.0f));
        return floatValue;
    }
}
