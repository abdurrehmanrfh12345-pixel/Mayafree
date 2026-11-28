package defpackage;

/* renamed from: lI2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5539lI2 extends IM2 implements NN2 {
    private static final C5539lI2 zzb;
    private int zzd;
    private String zze = "";
    private JL2 zzf;
    private String zzg;
    private JL2 zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private float zzl;
    private int zzm;

    static {
        C5539lI2 c5539lI2 = new C5539lI2();
        zzb = c5539lI2;
        IM2.h(C5539lI2.class, c5539lI2);
    }

    public C5539lI2() {
        HL2 hl2 = JL2.O;
        this.zzf = hl2;
        this.zzg = "";
        this.zzh = hl2;
        this.zzi = 0.25f;
        this.zzj = 0.25f;
        this.zzk = 0.5f;
        this.zzl = 0.85f;
        this.zzm = 1;
    }

    public static C5038jI2 n() {
        return (C5038jI2) zzb.d();
    }

    public static /* synthetic */ void o(C5539lI2 c5539lI2, JL2 jl2) {
        jl2.getClass();
        c5539lI2.zzd |= 2;
        c5539lI2.zzf = jl2;
    }

    public static /* synthetic */ void p(C5539lI2 c5539lI2, JL2 jl2) {
        jl2.getClass();
        c5539lI2.zzd |= 8;
        c5539lI2.zzh = jl2;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ည\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bခ\u0007\tင\b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new C5539lI2();
        }
        if (i2 == 4) {
            return new AbstractC8804yM2(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
