package defpackage;

/* renamed from: mI2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C5789mI2 extends IM2 implements NN2 {
    private static final C5789mI2 zzb;
    private int zzd;
    private int zze;
    private JL2 zzf = JL2.O;

    static {
        C5789mI2 c5789mI2 = new C5789mI2();
        zzb = c5789mI2;
        IM2.h(C5789mI2.class, c5789mI2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new C5789mI2();
        }
        if (i2 == 4) {
            return new C3328cT2(2, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
