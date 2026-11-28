package defpackage;

/* renamed from: oR2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6325oR2 extends IM2 implements NN2 {
    private static final C6325oR2 zzb;
    private int zzd;
    private int zze;
    private XQ2 zzh;
    private int zzj;
    private int zzk;
    private int zzn;
    private VM2 zzf = C4060fO2.Q;
    private int zzg = -1;
    private String zzi = "";
    private TM2 zzl = KM2.Q;
    private String zzm = "";

    static {
        C6325oR2 c6325oR2 = new C6325oR2();
        zzb = c6325oR2;
        IM2.h(C6325oR2.class, c6325oR2);
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\n\u0000\u0001\u0001\n\n\u0000\u0002\u0000\u0001᠌\u0000\u0002\u001b\u0003င\u0001\u0004ဉ\u0002\u0005ဈ\u0003\u0006᠌\u0004\u0007᠌\u0005\b'\tဈ\u0006\n᠌\u0007", new Object[]{"zzd", "zze", C8538xI2.n, "zzf", C3320cR2.class, "zzg", "zzh", "zzi", "zzj", C8538xI2.o, "zzk", C8538xI2.p, "zzl", "zzm", "zzn", C8538xI2.q});
        }
        if (i2 == 3) {
            return new C6325oR2();
        }
        if (i2 == 4) {
            return new C3328cT2(24, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
