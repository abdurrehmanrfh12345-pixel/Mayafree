package defpackage;

/* loaded from: classes.dex */
public final class TR2 extends IM2 implements NN2 {
    private static final TR2 zzb;
    private int zzd;
    private int zze;
    private int zzf = 100;
    private int zzg;

    static {
        TR2 tr2 = new TR2();
        zzb = tr2;
        IM2.h(TR2.class, tr2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", C8538xI2.x, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new TR2();
        }
        if (i2 == 4) {
            return new C3328cT2(28, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
