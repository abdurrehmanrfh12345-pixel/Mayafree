package defpackage;

/* loaded from: classes.dex */
public final class VQ2 extends IM2 implements NN2 {
    private static final VQ2 zzb;
    private int zzd;
    private C6309oN2 zzj;
    private C5070jQ2 zzl;
    private String zze = "";
    private JL2 zzf = JL2.O;
    private int zzg = 10;
    private float zzh = 0.5f;
    private float zzi = 0.05f;
    private int zzk = 1;
    private int zzm = 320;
    private int zzn = 4;
    private int zzo = 2;

    static {
        VQ2 vq2 = new VQ2();
        zzb = vq2;
        IM2.h(VQ2.class, vq2);
    }

    public static JP2 n() {
        return (JP2) zzb.d();
    }

    public static /* synthetic */ void o(VQ2 vq2, C6309oN2 c6309oN2) {
        vq2.zzj = c6309oN2;
        vq2.zzd |= 32;
    }

    public static /* synthetic */ void p(VQ2 vq2, JL2 jl2) {
        jl2.getClass();
        vq2.zzd |= 2;
        vq2.zzf = jl2;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u000b\u0000\u0001\u0001\f\u000b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဋ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ဉ\u0005\bင\u0006\tဉ\u0007\nင\b\u000bင\t\fင\n", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i2 == 3) {
            return new VQ2();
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
