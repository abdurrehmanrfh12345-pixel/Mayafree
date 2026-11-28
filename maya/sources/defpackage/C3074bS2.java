package defpackage;

/* renamed from: bS2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3074bS2 extends IM2 implements NN2 {
    private static final C3074bS2 zzb;
    private int zzd;
    private VM2 zzf;
    private int zzg;
    private C3712e03 zzh;
    private C7848uX2 zzi;
    private C4080fT2 zzj;
    private int zzk;
    private VM2 zzl;
    private byte zzm = 2;
    private int zze = 17;

    static {
        C3074bS2 c3074bS2 = new C3074bS2();
        zzb = c3074bS2;
        IM2.h(C3074bS2.class, c3074bS2);
    }

    public C3074bS2() {
        C4060fO2 c4060fO2 = C4060fO2.Q;
        this.zzf = c4060fO2;
        this.zzl = c4060fO2;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0002\u0004\u0001᠌\u0000\u0003Л\u0004င\u0001\u0005ᐉ\u0002\u0006ᐉ\u0003\u0007င\u0005\b\u001b\u000fᐉ\u0004", new Object[]{"zzd", "zze", C8538xI2.m, "zzf", BI2.class, "zzg", "zzh", "zzi", "zzk", "zzl", JI2.class, "zzj"});
        }
        if (i2 == 3) {
            return new C3074bS2();
        }
        if (i2 == 4) {
            return new C3328cT2(13, zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
