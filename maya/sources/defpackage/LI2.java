package defpackage;

/* loaded from: classes2.dex */
public final class LI2 extends IM2 implements NN2 {
    private static final LI2 zzb;
    private int zzd;
    private byte zzg = 2;
    private String zze = "";
    private String zzf = "";

    static {
        LI2 li2 = new LI2();
        zzb = li2;
        IM2.h(LI2.class, li2);
    }

    public static LI2 n() {
        return zzb;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0001\u0001ဈ\u0000\u0002ᔈ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new LI2();
        }
        if (i2 == 4) {
            return new C3328cT2(7, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String o() {
        return this.zze;
    }

    public final String p() {
        return this.zzf;
    }
}
