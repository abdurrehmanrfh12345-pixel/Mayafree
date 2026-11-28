package defpackage;

/* loaded from: classes.dex */
public final class BI2 extends IM2 implements NN2 {
    private static final BI2 zzb;
    private int zzd;
    private m13 zzj;
    private C4080fT2 zzk;
    private byte zzl = 2;
    private String zze = "";
    private String zzf = "";
    private TM2 zzg = KM2.Q;
    private String zzh = "";
    private String zzi = "";

    static {
        BI2 bi2 = new BI2();
        zzb = bi2;
        IM2.h(BI2.class, bi2);
        C4080fT2 o = C4080fT2.o();
        XP2 xp2 = XP2.O;
        if (o == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0007\u0000\u0001\u0001Ǵ\u0007\u0000\u0001\u0002\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ࠞ\u0005ဈ\u0002\u0006ဈ\u0003\u000fᐉ\u0005Ǵဉ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", C8538xI2.b, "zzh", "zzi", "zzk", "zzj"});
        }
        if (i2 == 3) {
            return new BI2();
        }
        if (i2 == 4) {
            return new C3328cT2(4, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzl = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
