package defpackage;

/* loaded from: classes.dex */
public final class XR2 extends IM2 implements NN2 {
    private static final XR2 zzb;
    private int zzd;
    private int zze;

    /* JADX WARN: Type inference failed for: r0v0, types: [XR2, IM2] */
    static {
        ?? im2 = new IM2();
        zzb = im2;
        IM2.h(XR2.class, im2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001င\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new IM2();
        }
        if (i2 == 4) {
            return new C3328cT2(29, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
