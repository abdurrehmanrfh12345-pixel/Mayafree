package defpackage;

/* loaded from: classes.dex */
public final class J13 extends IM2 implements NN2 {
    private static final J13 zzb;

    /* JADX WARN: Type inference failed for: r0v0, types: [J13, IM2] */
    static {
        ?? im2 = new IM2();
        zzb = im2;
        IM2.h(J13.class, im2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new IM2();
        }
        if (i2 == 4) {
            return new AbstractC8804yM2(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
