package defpackage;

/* loaded from: classes.dex */
public final class FQ2 extends IM2 implements NN2 {
    private static final FQ2 zzb;
    private int zzd;
    private String zze = "";
    private int zzf = 1;
    private boolean zzg;
    private int zzh;

    static {
        FQ2 fq2 = new FQ2();
        zzb = fq2;
        IM2.h(FQ2.class, fq2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", C8538xI2.i, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new FQ2();
        }
        if (i2 == 4) {
            return new C3328cT2(19, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
