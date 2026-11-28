package defpackage;

/* loaded from: classes.dex */
public final class ZX2 extends IM2 implements NN2 {
    private static final ZX2 zzb;
    private VM2 zzd;
    private VM2 zze;

    static {
        ZX2 zx2 = new ZX2();
        zzb = zx2;
        IM2.h(ZX2.class, zx2);
    }

    public ZX2() {
        C4060fO2 c4060fO2 = C4060fO2.Q;
        this.zzd = c4060fO2;
        this.zze = c4060fO2;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zzd", C5845mW2.class, "zze", C5845mW2.class});
        }
        if (i2 == 3) {
            return new ZX2();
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
