package defpackage;

import androidx.security.crypto.MasterKey;

/* loaded from: classes2.dex */
public final class FK2 extends IM2 implements NN2 {
    private static final FK2 zzb;
    private byte zzA = 2;
    private int zzd;
    private int zze;
    private JL2 zzf;
    private String zzg;
    private C6789qI2 zzh;
    private int zzi;
    private C8348wX2 zzj;
    private D03 zzk;
    private C3296cL2 zzl;
    private DI2 zzm;
    private XI2 zzn;
    private LI2 zzo;
    private K13 zzp;
    private C6095nW2 zzq;
    private C8852yY2 zzr;
    private C3575dS2 zzs;
    private VM2 zzt;
    private TM2 zzu;
    private String zzv;
    private VM2 zzw;
    private boolean zzx;
    private double zzy;
    private JL2 zzz;

    static {
        FK2 fk2 = new FK2();
        zzb = fk2;
        IM2.h(FK2.class, fk2);
    }

    public FK2() {
        HL2 hl2 = JL2.O;
        this.zzf = hl2;
        this.zzg = "";
        C4060fO2 c4060fO2 = C4060fO2.Q;
        this.zzt = c4060fO2;
        this.zzu = KM2.Q;
        this.zzv = "";
        this.zzw = c4060fO2;
        this.zzx = true;
        this.zzz = hl2;
    }

    public static void B(FK2 fk2, int i, C8038vI2 c8038vI2) {
        VM2 vm2 = fk2.zzt;
        if (!((AbstractC5551lL2) vm2).N) {
            int size = vm2.size();
            fk2.zzt = vm2.b(size == 0 ? 10 : size + size);
        }
        fk2.zzt.set(i, c8038vI2);
    }

    public final VM2 A() {
        return this.zzt;
    }

    public final boolean C() {
        return (this.zzd & 4096) != 0;
    }

    public final boolean D() {
        return (this.zzd & 32) != 0;
    }

    public final boolean E() {
        return (this.zzd & 8192) != 0;
    }

    public final boolean F() {
        return (this.zzd & 64) != 0;
    }

    public final boolean G() {
        return (this.zzd & 2048) != 0;
    }

    public final boolean H() {
        return (this.zzd & 128) != 0;
    }

    public final boolean I() {
        return (this.zzd & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0;
    }

    public final boolean J() {
        return (this.zzd & 1024) != 0;
    }

    public final boolean K() {
        return (this.zzd & 512) != 0;
    }

    public final int L() {
        int h = AbstractC4590hV2.h(this.zze);
        if (h == 0) {
            return 1;
        }
        return h;
    }

    @Override // defpackage.IM2
    public final Object m(int i, IM2 im2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzA);
        }
        if (i2 == 2) {
            return new C4813iO2(zzb, "\u0004\u0016\u0000\u0001\u0001\u0017\u0016\u0000\u0003\u000b\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔈ\u0002\u0004ᴌ\u0004\u0005ᐉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bᐉ\b\tᐉ\t\nᐉ\n\u000bЛ\fဈ\u000f\rЛ\u000eည\u0012\u000fᐉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012\u0016\u0013ဉ\u000e\u0014ဇ\u0010\u0015က\u0011\u0017ဉ\u0003", new Object[]{"zzd", "zze", C8538xI2.g, "zzf", "zzg", "zzi", C8538xI2.h, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzt", C8038vI2.class, "zzv", "zzw", C8038vI2.class, "zzz", "zzp", "zzq", "zzr", "zzu", "zzs", "zzx", "zzy", "zzh"});
        }
        if (i2 == 3) {
            return new FK2();
        }
        if (i2 == 4) {
            return new AbstractC8804yM2(zzb);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzA = im2 == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int n() {
        int e = YV2.e(this.zzi);
        if (e == 0) {
            return 1;
        }
        return e;
    }

    public final int o() {
        return this.zzt.size();
    }

    public final C3296cL2 p() {
        C3296cL2 c3296cL2 = this.zzl;
        return c3296cL2 == null ? C3296cL2.n() : c3296cL2;
    }

    public final C6095nW2 q() {
        C6095nW2 c6095nW2 = this.zzq;
        return c6095nW2 == null ? C6095nW2.p() : c6095nW2;
    }

    public final C8348wX2 r() {
        C8348wX2 c8348wX2 = this.zzj;
        return c8348wX2 == null ? C8348wX2.o() : c8348wX2;
    }

    public final C8852yY2 s() {
        C8852yY2 c8852yY2 = this.zzr;
        return c8852yY2 == null ? C8852yY2.n() : c8852yY2;
    }

    public final D03 t() {
        D03 d03 = this.zzk;
        return d03 == null ? D03.n() : d03;
    }

    public final K13 u() {
        K13 k13 = this.zzp;
        return k13 == null ? K13.p() : k13;
    }

    public final DI2 v() {
        DI2 di2 = this.zzm;
        return di2 == null ? DI2.n() : di2;
    }

    public final LI2 w() {
        LI2 li2 = this.zzo;
        return li2 == null ? LI2.n() : li2;
    }

    public final XI2 x() {
        XI2 xi2 = this.zzn;
        return xi2 == null ? XI2.n() : xi2;
    }

    public final JL2 y() {
        return this.zzf;
    }

    public final String z() {
        return this.zzg;
    }
}
