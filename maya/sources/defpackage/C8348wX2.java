package defpackage;

/* renamed from: wX2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8348wX2 extends IM2 implements NN2 {
    private static final C8348wX2 zzb;
    private int zzd;
    private WK2 zze;
    private VM2 zzh;
    private VM2 zzi;
    private VM2 zzj;
    private VM2 zzk;
    private String zzl;
    private byte zzm = 2;
    private String zzf = "";
    private String zzg = "";

    static {
        C8348wX2 c8348wX2 = new C8348wX2();
        zzb = c8348wX2;
        IM2.h(C8348wX2.class, c8348wX2);
    }

    public C8348wX2() {
        C4060fO2 c4060fO2 = C4060fO2.Q;
        this.zzh = c4060fO2;
        this.zzi = c4060fO2;
        this.zzj = c4060fO2;
        this.zzk = c4060fO2;
        this.zzl = "";
    }

    public static C8348wX2 o() {
        return zzb;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0004\u0001\u0001ဉ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004\u001b\u0005\u001b\u0006\u001a\u0007Л\bဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", C3296cL2.class, "zzi", D03.class, "zzj", "zzk", SK2.class, "zzl"});
        }
        if (i2 == 3) {
            return new C8348wX2();
        }
        if (i2 == 4) {
            return new AbstractC8804yM2(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final WK2 n() {
        WK2 wk2 = this.zze;
        return wk2 == null ? WK2.n() : wk2;
    }

    public final String p() {
        return this.zzf;
    }

    public final String q() {
        return this.zzg;
    }

    public final VM2 r() {
        return this.zzk;
    }

    public final VM2 s() {
        return this.zzi;
    }

    public final VM2 t() {
        return this.zzh;
    }

    public final VM2 u() {
        return this.zzj;
    }
}
