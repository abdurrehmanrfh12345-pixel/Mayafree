package defpackage;

import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class EK2 extends IM2 implements NN2 {
    private static final EK2 zzb;
    private int zzd;
    private RM2 zze;
    private RM2 zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        EK2 ek2 = new EK2();
        zzb = ek2;
        IM2.h(EK2.class, ek2);
    }

    public EK2() {
        C7304sM2 c7304sM2 = C7304sM2.Q;
        this.zze = c7304sM2;
        this.zzf = c7304sM2;
    }

    public static EJ2 n() {
        return (EJ2) zzb.d();
    }

    public static /* synthetic */ void o(EK2 ek2, int i) {
        ek2.zzd |= 2;
        ek2.zzh = i;
    }

    public static void p(EK2 ek2, float f) {
        RandomAccess randomAccess = ek2.zze;
        if (!((AbstractC5551lL2) randomAccess).N) {
            C7304sM2 c7304sM2 = (C7304sM2) randomAccess;
            int i = c7304sM2.P;
            int i2 = i == 0 ? 10 : i + i;
            if (i2 < i) {
                throw new IllegalArgumentException();
            }
            ek2.zze = new C7304sM2(Arrays.copyOf(c7304sM2.O, i2), c7304sM2.P, true);
        }
        ((C7304sM2) ek2.zze).g(f);
    }

    public static void q(EK2 ek2, float f) {
        RandomAccess randomAccess = ek2.zzf;
        if (!((AbstractC5551lL2) randomAccess).N) {
            C7304sM2 c7304sM2 = (C7304sM2) randomAccess;
            int i = c7304sM2.P;
            int i2 = i == 0 ? 10 : i + i;
            if (i2 < i) {
                throw new IllegalArgumentException();
            }
            ek2.zzf = new C7304sM2(Arrays.copyOf(c7304sM2.O, i2), c7304sM2.P, true);
        }
        ((C7304sM2) ek2.zzf).g(f);
    }

    public static /* synthetic */ void r(EK2 ek2, int i) {
        ek2.zzd |= 1;
        ek2.zzg = i;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new EK2();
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
