package defpackage;

/* renamed from: tQ2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7570tQ2 extends IM2 implements NN2 {
    private static final C7570tQ2 zzb;
    private int zzd;
    private int zze = -1;

    static {
        C7570tQ2 c7570tQ2 = new C7570tQ2();
        zzb = c7570tQ2;
        IM2.h(C7570tQ2.class, c7570tQ2);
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
            return new C7570tQ2();
        }
        if (i2 == 4) {
            return new C3328cT2(17, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
