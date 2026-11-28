package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.agentic.ondevice.PocketTtsNative;

/* loaded from: classes.dex */
public abstract class SO2 {
    public static volatile InterfaceC0772Hk1 a;

    public static final void a(long j, C6819qQ0 c6819qQ0, TO to, int i) {
        int i2;
        C7294sK0 c7294sK0 = C7294sK0.e0;
        to.d0(1255175522);
        if ((i & 14) == 0) {
            i2 = (to.f(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= to.i(c6819qQ0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= to.i(c7294sK0) ? MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE : 128;
        }
        if ((i2 & 731) == 146 && to.F()) {
            to.V();
        } else {
            C1589Ph c1589Ph = C1589Ph.a;
            O31 c = C1589Ph.c();
            c1589Ph.a();
            long j2 = C1589Ph.c().m;
            c1589Ph.a();
            DS2.a(c7294sK0, new C4097fY(3), AbstractC1416Np2.o(1515426553, to, new K40(AbstractC5216k03.h(c.t ? 0.22f : 0.16f, C1589Ph.c().h, j2), j2, c, j, c6819qQ0)), to, ((i2 >> 6) & 14) | 432, 0);
        }
        C5276kF1 v = to.v();
        if (v != null) {
            v.d = new L40(i, 0, j, c6819qQ0);
        }
    }

    public static InterfaceC0772Hk1 b(Context context) {
        InterfaceC0772Hk1 c0564Fk1;
        InterfaceC0772Hk1 interfaceC0772Hk1 = a;
        if (interfaceC0772Hk1 != null) {
            return interfaceC0772Hk1;
        }
        boolean e = e();
        boolean g = g(context);
        if (!e) {
            c0564Fk1 = new C0564Fk1(1, "this process is not arm64-v8a");
        } else if (g) {
            c0564Fk1 = new C0564Fk1(2, "low-memory phone");
        } else {
            String load = PocketTtsNative.INSTANCE.load();
            c0564Fk1 = load == null ? C0668Gk1.a : new C0564Fk1(3, load);
        }
        a = c0564Fk1;
        return c0564Fk1;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean e() {
        Object rk1;
        boolean z;
        String[] strArr;
        try {
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (Process.is64Bit() && (strArr = Build.SUPPORTED_64_BIT_ABIS) != null) {
            z = true;
            if (AbstractC6140ni.f(strArr, "arm64-v8a")) {
                rk1 = Boolean.valueOf(z);
                Object obj = Boolean.FALSE;
                if (rk1 instanceof RK1) {
                    rk1 = obj;
                }
                return ((Boolean) rk1).booleanValue();
            }
        }
        z = false;
        rk1 = Boolean.valueOf(z);
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
        }
        return ((Boolean) rk1).booleanValue();
    }

    public static InterfaceC0772Hk1 f(Context context) {
        InterfaceC0772Hk1 interfaceC0772Hk1 = a;
        if (interfaceC0772Hk1 != null) {
            return interfaceC0772Hk1;
        }
        if (!e()) {
            return new C0564Fk1(1, "this process is not arm64-v8a");
        }
        if (g(context)) {
            return new C0564Fk1(2, "low-memory phone");
        }
        return null;
    }

    public static boolean g(Context context) {
        Object rk1;
        Object rk12;
        try {
            rk1 = Boolean.valueOf(h(context));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        boolean booleanValue = ((Boolean) rk1).booleanValue();
        try {
            rk12 = Boolean.valueOf(context.getApplicationContext().getSharedPreferences("maya_ondevice_override", 0).getBoolean("voice_low_ram", false));
        } catch (Throwable th2) {
            rk12 = new RK1(th2);
        }
        Object obj2 = Boolean.FALSE;
        if (rk12 instanceof RK1) {
            rk12 = obj2;
        }
        return booleanValue && !((Boolean) rk12).booleanValue();
    }

    public static boolean h(Context context) {
        Object rk1;
        try {
            rk1 = Boolean.valueOf(Log.isLoggable("MayaLowRam", 2));
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj;
        }
        if (((Boolean) rk1).booleanValue()) {
            return true;
        }
        Object systemService = context.getApplicationContext().getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            return false;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        boolean isLowRamDevice = activityManager.isLowRamDevice();
        long j = memoryInfo.totalMem;
        if (isLowRamDevice) {
            return true;
        }
        return 1 <= j && j < 3221225472L;
    }

    public static final C6655pl2 i(C6655pl2 c6655pl2, HD0 hd0) {
        int i;
        C7494t72 c7494t72 = c6655pl2.a;
        InterfaceC0981Jk2 interfaceC0981Jk2 = AbstractC7744u72.d;
        InterfaceC0981Jk2 interfaceC0981Jk22 = c7494t72.a;
        if (interfaceC0981Jk22.equals(C0877Ik2.a)) {
            interfaceC0981Jk22 = AbstractC7744u72.d;
        }
        InterfaceC0981Jk2 interfaceC0981Jk23 = interfaceC0981Jk22;
        long j = c7494t72.b;
        if (UO2.f(j)) {
            j = AbstractC7744u72.a;
        }
        long j2 = j;
        C3370ce0 c3370ce0 = c7494t72.c;
        if (c3370ce0 == null) {
            c3370ce0 = C3370ce0.R;
        }
        C3370ce0 c3370ce02 = c3370ce0;
        C2510Yd0 c2510Yd0 = c7494t72.d;
        C2510Yd0 c2510Yd02 = new C2510Yd0(c2510Yd0 != null ? c2510Yd0.a : 0);
        C2614Zd0 c2614Zd0 = c7494t72.e;
        C2614Zd0 c2614Zd02 = new C2614Zd0(c2614Zd0 != null ? c2614Zd0.a : 1);
        AbstractC0223Cd0 abstractC0223Cd0 = c7494t72.f;
        if (abstractC0223Cd0 == null) {
            abstractC0223Cd0 = AbstractC0223Cd0.N;
        }
        AbstractC0223Cd0 abstractC0223Cd02 = abstractC0223Cd0;
        String str = c7494t72.g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j3 = c7494t72.h;
        if (UO2.f(j3)) {
            j3 = AbstractC7744u72.b;
        }
        C8663xo c8663xo = c7494t72.i;
        C8663xo c8663xo2 = new C8663xo(c8663xo != null ? c8663xo.a : 0.0f);
        C1085Kk2 c1085Kk2 = c7494t72.j;
        if (c1085Kk2 == null) {
            c1085Kk2 = C1085Kk2.c;
        }
        C1085Kk2 c1085Kk22 = c1085Kk2;
        C8298wL0 c8298wL0 = c7494t72.k;
        if (c8298wL0 == null) {
            C8298wL0 c8298wL02 = C8298wL0.P;
            c8298wL0 = AbstractC7947uw1.a.u();
        }
        C8298wL0 c8298wL03 = c8298wL0;
        long j4 = c7494t72.l;
        if (j4 == 16) {
            j4 = AbstractC7744u72.c;
        }
        long j5 = j4;
        C2224Vj2 c2224Vj2 = c7494t72.m;
        if (c2224Vj2 == null) {
            c2224Vj2 = C2224Vj2.b;
        }
        C2224Vj2 c2224Vj22 = c2224Vj2;
        C4601hY1 c4601hY1 = c7494t72.n;
        if (c4601hY1 == null) {
            c4601hY1 = C4601hY1.d;
        }
        C4601hY1 c4601hY12 = c4601hY1;
        AbstractC3213c10 abstractC3213c10 = c7494t72.p;
        if (abstractC3213c10 == null) {
            abstractC3213c10 = C1770Ra0.a;
        }
        C7494t72 c7494t722 = new C7494t72(interfaceC0981Jk23, j2, c3370ce02, c2510Yd02, c2614Zd02, abstractC0223Cd02, str2, j3, c8663xo2, c1085Kk22, c8298wL03, j5, c2224Vj22, c4601hY12, c7494t72.o, abstractC3213c10);
        int i2 = AbstractC2455Xp1.b;
        C2351Wp1 c2351Wp1 = c6655pl2.b;
        int i3 = 5;
        int i4 = C1496Oj2.b(c2351Wp1.a, Integer.MIN_VALUE) ? 5 : c2351Wp1.a;
        int i5 = c2351Wp1.b;
        if (C2536Yj2.a(i5, 3)) {
            int ordinal = hd0.ordinal();
            if (ordinal == 0) {
                i3 = 4;
                i = 1;
            } else {
                if (ordinal != 1) {
                    throw new RuntimeException();
                }
                i = 1;
            }
        } else if (C2536Yj2.a(i5, Integer.MIN_VALUE)) {
            int ordinal2 = hd0.ordinal();
            if (ordinal2 != 0) {
                i = 1;
                if (ordinal2 != 1) {
                    throw new RuntimeException();
                }
                i3 = 2;
            } else {
                i = 1;
                i3 = 1;
            }
        } else {
            i = 1;
            i3 = i5;
        }
        long j6 = c2351Wp1.c;
        if (UO2.f(j6)) {
            j6 = AbstractC2455Xp1.a;
        }
        C1189Lk2 c1189Lk2 = c2351Wp1.d;
        if (c1189Lk2 == null) {
            c1189Lk2 = C1189Lk2.c;
        }
        int i6 = c2351Wp1.g;
        if (i6 == 0) {
            i6 = II0.b;
        }
        int i7 = c2351Wp1.h;
        if (C8180vs0.a(i7, Integer.MIN_VALUE)) {
            i7 = i;
        }
        C3901el2 c3901el2 = c2351Wp1.i;
        if (c3901el2 == null) {
            c3901el2 = C3901el2.c;
        }
        return new C6655pl2(c7494t722, new C2351Wp1(i4, i3, j6, c1189Lk2, c2351Wp1.e, c2351Wp1.f, i6, i7, c3901el2), c6655pl2.c);
    }

    public abstract long c();

    public abstract C5744m71 d();

    public abstract void j(InterfaceC5183jt interfaceC5183jt);
}
