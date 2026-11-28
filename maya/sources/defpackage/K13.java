package defpackage;

/* loaded from: classes2.dex */
public final class K13 extends IM2 implements NN2 {
    private static final K13 zzb;
    private int zzd;
    private double zze;
    private double zzf;
    private byte zzg = 2;

    static {
        K13 k13 = new K13();
        zzb = k13;
        IM2.h(K13.class, k13);
    }

    public static K13 p() {
        return zzb;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔀ\u0000\u0002ᔀ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new K13();
        }
        if (i2 == 4) {
            return new AbstractC8804yM2(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final double n() {
        return this.zze;
    }

    public final double o() {
        return this.zzf;
    }
}
