package defpackage;

/* loaded from: classes.dex */
public final class SK2 extends IM2 implements NN2 {
    private static final SK2 zzb;
    private int zzd;
    private int zze;
    private C6059nN2 zzg;
    private byte zzh = 2;
    private VM2 zzf = C4060fO2.Q;

    static {
        SK2 sk2 = new SK2();
        zzb = sk2;
        IM2.h(SK2.class, sk2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001᠌\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zzd", "zze", C8538xI2.e, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new SK2();
        }
        if (i2 == 4) {
            return new C3328cT2(9, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final VM2 n() {
        return this.zzf;
    }

    public final int o() {
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                i = i2 != 2 ? 0 : 3;
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }
}
