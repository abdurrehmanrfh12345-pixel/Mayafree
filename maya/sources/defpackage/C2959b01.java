package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.Set;

/* renamed from: b01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2959b01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ short[] S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2959b01(MayaForegroundService mayaForegroundService, short[] sArr, CS cs) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = sArr;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2959b01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2959b01(this.R, this.S, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0128  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        boolean c;
        boolean e;
        EnumC6882qg b;
        LX2.c(obj);
        if (this.R.y0 || this.R.d0) {
            C3706dz2.a.h(this.R.getApplicationContext(), false, C2955az2.Z);
            C3706dz2.b.i(null);
        }
        boolean z = this.R.y0;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (z) {
            this.R.x3();
            return c0589Fq2;
        }
        if (!this.R.d0) {
            R91.a.c();
            return c0589Fq2;
        }
        MayaForegroundService mayaForegroundService = this.R;
        mayaForegroundService.getClass();
        Object obj2 = YL0.N;
        Object obj3 = YL0.O;
        C7131rg c7131rg = C7131rg.a;
        try {
            Set set = ZL0.a;
            c = C7131rg.b.c();
            e = C7131rg.b.e();
            b = C7131rg.b.b();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (c && e) {
            if (b == EnumC6882qg.R) {
                rk1 = obj3;
                if (!(rk1 instanceof RK1)) {
                    obj2 = rk1;
                }
                if (((YL0) obj2) != obj3) {
                    W5.c("APPLOCK wake ignored (locked, wake word off) - listening for SOS words only");
                    F82 f82 = mayaForegroundService.h0;
                    if (f82 != null) {
                        f82.g(null);
                    }
                    C0105Az2 c0105Az2 = mayaForegroundService.f0;
                    if (c0105Az2 != null) {
                        c0105Az2.d();
                    }
                    mayaForegroundService.f0 = null;
                    R91.a.c();
                    F82 f822 = mayaForegroundService.c4;
                    if (f822 != null) {
                        f822.g(null);
                    }
                    mayaForegroundService.b4 = true;
                    mayaForegroundService.c4 = KX2.d(mayaForegroundService.N, null, 0, new WY0(mayaForegroundService, null), 3);
                    return c0589Fq2;
                }
                C3841eW2.g0.C();
                F82 f823 = this.R.h0;
                if (f823 != null) {
                    f823.g(null);
                }
                this.R.i0 = 0;
                C0105Az2 c0105Az22 = this.R.f0;
                if (c0105Az22 != null) {
                    c0105Az22.d();
                }
                MayaForegroundService mayaForegroundService2 = this.R;
                mayaForegroundService2.f0 = null;
                mayaForegroundService2.d0 = false;
                M92 m92 = MayaForegroundService.t6;
                Boolean bool = Boolean.FALSE;
                m92.getClass();
                m92.j(null, bool);
                this.R.getClass();
                this.R.n0 = false;
                this.R.e0 = true;
                this.R.g4 = System.currentTimeMillis();
                MayaForegroundService.g3(this.R, false, false, 3);
                MayaForegroundService mayaForegroundService3 = this.R;
                short[] sArr = this.S;
                mayaForegroundService3.getClass();
                if (sArr != null && sArr.length != 0) {
                    C2172Uw2 c2172Uw2 = C2172Uw2.a;
                    String B = C2172Uw2.B();
                    if (!TX2.b(B, "everyone") && C2172Uw2.z() && C2172Uw2.t()) {
                        KX2.d(mayaForegroundService3.N, AbstractC7349sY.a, 0, new C3474d31(sArr, B, mayaForegroundService3, mayaForegroundService3.g4, null), 2);
                    }
                }
                this.R.F3(0);
                MayaForegroundService mayaForegroundService4 = this.R;
                long j = mayaForegroundService4.g4;
                if (j != 0) {
                    mayaForegroundService4.R0 = j;
                    boolean z2 = AbstractC7710tz2.b;
                    AbstractC7710tz2.b = false;
                    AbstractC7710tz2.a = j;
                    F82 f824 = mayaForegroundService4.S0;
                    if (f824 != null) {
                        f824.g(null);
                    }
                    mayaForegroundService4.S0 = KX2.d(mayaForegroundService4.N, null, 0, new C6478p31(j, null, mayaForegroundService4), 3);
                }
                return c0589Fq2;
            }
        }
        rk1 = obj2;
        if (!(rk1 instanceof RK1)) {
        }
        if (((YL0) obj2) != obj3) {
        }
    }
}
