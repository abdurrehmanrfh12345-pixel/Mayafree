package defpackage;

/* loaded from: classes.dex */
public final class JI2 extends IM2 implements NN2 {
    private static final JI2 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";

    static {
        JI2 ji2 = new JI2();
        zzb = ji2;
        IM2.h(JI2.class, ji2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new JI2();
        }
        if (i2 == 4) {
            return new C3328cT2(6, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
