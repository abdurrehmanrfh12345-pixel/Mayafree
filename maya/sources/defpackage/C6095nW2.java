package defpackage;

/* renamed from: nW2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6095nW2 extends IM2 implements NN2 {
    private static final C6095nW2 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private C8086vU2 zzj;
    private C8086vU2 zzk;

    static {
        C6095nW2 c6095nW2 = new C6095nW2();
        zzb = c6095nW2;
        IM2.h(C6095nW2.class, c6095nW2);
    }

    public static C6095nW2 p() {
        return zzb;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new C6095nW2();
        }
        if (i2 == 4) {
            return new AbstractC8804yM2(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final C8086vU2 n() {
        C8086vU2 c8086vU2 = this.zzk;
        return c8086vU2 == null ? C8086vU2.t() : c8086vU2;
    }

    public final C8086vU2 o() {
        C8086vU2 c8086vU2 = this.zzj;
        return c8086vU2 == null ? C8086vU2.t() : c8086vU2;
    }

    public final String q() {
        return this.zzf;
    }

    public final String r() {
        return this.zzg;
    }

    public final String s() {
        return this.zzh;
    }

    public final String t() {
        return this.zzi;
    }

    public final String u() {
        return this.zze;
    }
}
