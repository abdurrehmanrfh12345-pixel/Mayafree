package defpackage;

/* renamed from: uo, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7913uo extends IM2 implements NN2 {
    private static final C7913uo zzb;
    private int zzd;
    private VQ2 zze;
    private C5539lI2 zzf;
    private ZX2 zzg;

    /* JADX WARN: Type inference failed for: r0v0, types: [uo, IM2] */
    static {
        ?? im2 = new IM2();
        zzb = im2;
        IM2.h(C7913uo.class, im2);
    }

    public static C7082rT2 n() {
        return (C7082rT2) zzb.d();
    }

    public static /* synthetic */ void o(C7913uo c7913uo, VQ2 vq2) {
        c7913uo.zze = vq2;
        c7913uo.zzd |= 1;
    }

    public static /* synthetic */ void p(C7913uo c7913uo, C5539lI2 c5539lI2) {
        c7913uo.zzf = c5539lI2;
        c7913uo.zzd |= 2;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002", new Object[]{"zzd", "zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new IM2();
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
