package defpackage;

/* loaded from: classes.dex */
public final class MQ2 extends IM2 implements NN2 {
    private static final MQ2 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh = 2;

    static {
        MQ2 mq2 = new MQ2();
        zzb = mq2;
        IM2.h(MQ2.class, mq2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"zzd", "zze", C8538xI2.j, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new MQ2();
        }
        if (i2 == 4) {
            return new C3328cT2(20, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
