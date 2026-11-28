package defpackage;

/* renamed from: fT2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4080fT2 extends BM2 {
    private static final C4080fT2 zzd;
    private byte zze;

    static {
        C4080fT2 c4080fT2 = new C4080fT2();
        zzd = c4080fT2;
        IM2.h(C4080fT2.class, c4080fT2);
    }

    public C4080fT2() {
        this.zzb = C6305oM2.d;
        this.zze = (byte) 2;
    }

    public static C4080fT2 o() {
        return zzd;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zze);
        }
        if (i2 == 2) {
            return new C4813iO2(zzd, "\u0003\u0000", null);
        }
        if (i2 == 3) {
            return new C4080fT2();
        }
        if (i2 == 4) {
            return new C3328cT2(0, zzd);
        }
        if (i2 == 5) {
            return zzd;
        }
        this.zze = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
