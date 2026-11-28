package defpackage;

/* renamed from: cL2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3296cL2 extends IM2 implements NN2 {
    private static final C3296cL2 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        C3296cL2 c3296cL2 = new C3296cL2();
        zzb = c3296cL2;
        IM2.h(C3296cL2.class, c3296cL2);
    }

    public static C3296cL2 n() {
        return zzb;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", C8538xI2.f, "zzf"});
        }
        if (i2 == 3) {
            return new C3296cL2();
        }
        if (i2 == 4) {
            return new C3328cT2(11, zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String o() {
        return this.zzf;
    }

    public final int p() {
        int i;
        int i2 = this.zze;
        if (i2 != 0) {
            i = 2;
            if (i2 != 1) {
                if (i2 != 2) {
                    i = 4;
                    if (i2 != 3) {
                        i = i2 != 4 ? 0 : 5;
                    }
                } else {
                    i = 3;
                }
            }
        } else {
            i = 1;
        }
        if (i == 0) {
            return 1;
        }
        return i;
    }
}
