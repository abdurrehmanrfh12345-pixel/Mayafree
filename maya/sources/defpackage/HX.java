package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* loaded from: classes.dex */
public final class HX {
    public static final Set m = AbstractC7835uU1.h("off", "already said full", "already warned this cycle");
    public final Context a;
    public final I50 b;
    public final InterfaceC7329sT c;
    public final InterfaceC0543Ff0 d;
    public long f;
    public boolean g;
    public F82 j;
    public FX l;
    public final H50 e = new H50(new I(this, 20));
    public int h = -1;
    public final ArrayList i = new ArrayList();
    public final C5680ls k = new C5680ls(this, 1);

    public HX(Context context, I50 i50, InterfaceC7329sT interfaceC7329sT, C6343oW0 c6343oW0) {
        this.a = context;
        this.b = i50;
        this.c = interfaceC7329sT;
        this.d = c6343oW0;
    }

    public static final void a(HX hx, Intent intent) {
        String j0;
        hx.getClass();
        String action = intent.getAction();
        if (action != null) {
            int hashCode = action.hashCode();
            Context context = hx.a;
            switch (hashCode) {
                case -1886648615:
                    if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                        hx.d(new EX(EnumC6735q50.U, (String) null, hx.b(), 10));
                        return;
                    }
                    return;
                case -1676458352:
                    if (action.equals("android.intent.action.HEADSET_PLUG")) {
                        hx.d(new EX(intent.getIntExtra("state", -1) == 1 ? EnumC6735q50.a0 : EnumC6735q50.b0, (String) null, hx.h, 10));
                        return;
                    }
                    return;
                case -1538406691:
                    if (action.equals("android.intent.action.BATTERY_CHANGED")) {
                        int intExtra = intent.getIntExtra("level", -1);
                        int intExtra2 = intent.getIntExtra("scale", -1);
                        if (intExtra < 0 || intExtra2 <= 0) {
                            return;
                        }
                        int i = (intExtra * 100) / intExtra2;
                        int intExtra3 = intent.getIntExtra("status", -1);
                        boolean z = intExtra3 == 2 || intExtra3 == 5;
                        int i2 = hx.h;
                        hx.h = i;
                        if (z) {
                            if (intExtra3 == 5 || i >= 100) {
                                hx.d(new EX(EnumC6735q50.V, (String) null, i, 10));
                                return;
                            }
                            return;
                        }
                        if (i2 < 0) {
                            return;
                        }
                        if (i2 > 10 && i <= 10) {
                            hx.d(new EX(EnumC6735q50.X, (String) null, i, 10));
                            return;
                        }
                        I50 i50 = hx.b;
                        if (i2 <= i50.a() || i > i50.a()) {
                            return;
                        }
                        hx.d(new EX(EnumC6735q50.W, (String) null, i, 10));
                        return;
                    }
                    return;
                case -1076576821:
                    if (action.equals("android.intent.action.AIRPLANE_MODE")) {
                        hx.d(new EX(intent.getBooleanExtra("state", false) ? EnumC6735q50.g0 : EnumC6735q50.h0, (String) null, 0, 14));
                        return;
                    }
                    return;
                case -301431627:
                    if (action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                        hx.d(new EX(EnumC6735q50.c0, hx.c(intent), 0, 12));
                        return;
                    }
                    return;
                case 525384130:
                    if (!action.equals("android.intent.action.PACKAGE_REMOVED")) {
                        return;
                    }
                    break;
                case 1019184907:
                    if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                        C7752u92 c7752u92 = C7752u92.a;
                        Context applicationContext = context.getApplicationContext();
                        if (C7752u92.d.compareAndSet(false, true)) {
                            KX2.d(C7752u92.f, null, 0, new C5753m92(applicationContext, null), 3);
                        }
                        hx.d(new EX(EnumC6735q50.T, (String) null, hx.b(), 10));
                        return;
                    }
                    return;
                case 1544582882:
                    if (!action.equals("android.intent.action.PACKAGE_ADDED")) {
                        return;
                    }
                    break;
                case 1779291251:
                    if (action.equals("android.os.action.POWER_SAVE_MODE_CHANGED")) {
                        Object systemService = context.getSystemService("power");
                        PowerManager powerManager = systemService instanceof PowerManager ? (PowerManager) systemService : null;
                        hx.d(new EX(powerManager != null && powerManager.isPowerSaveMode() ? EnumC6735q50.Y : EnumC6735q50.Z, (String) null, 0, 14));
                        return;
                    }
                    return;
                case 1821585647:
                    if (action.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                        hx.d(new EX(EnumC6735q50.d0, hx.c(intent), 0, 12));
                        return;
                    }
                    return;
                case 2070024785:
                    if (action.equals("android.media.RINGER_MODE_CHANGED")) {
                        hx.d(new EX(intent.getIntExtra("android.media.EXTRA_RINGER_MODE", 2) == 2 ? EnumC6735q50.j0 : EnumC6735q50.i0, (String) null, 0, 14));
                        return;
                    }
                    return;
                default:
                    return;
            }
            if (intent.getBooleanExtra("android.intent.extra.REPLACING", false)) {
                return;
            }
            try {
                C2876ag.i.q(context).c();
            } catch (Throwable unused) {
            }
            Uri data = intent.getData();
            String schemeSpecificPart = data != null ? data.getSchemeSpecificPart() : null;
            if (schemeSpecificPart == null) {
                schemeSpecificPart = "";
            }
            if (schemeSpecificPart.length() == 0 || schemeSpecificPart.equals(context.getPackageName())) {
                return;
            }
            EnumC6735q50 enumC6735q50 = TX2.b(intent.getAction(), "android.intent.action.PACKAGE_ADDED") ? EnumC6735q50.k0 : EnumC6735q50.l0;
            PackageManager packageManager = context.getPackageManager();
            try {
                j0 = packageManager.getApplicationInfo(schemeSpecificPart, 0).loadLabel(packageManager).toString();
            } catch (Exception unused2) {
                j0 = AbstractC1564Pa2.j0(schemeSpecificPart, '.', schemeSpecificPart);
                if (j0.length() > 0) {
                    j0 = ((Object) String.valueOf(j0.charAt(0)).toUpperCase(Locale.ROOT)) + j0.substring(1);
                }
            }
            hx.d(new EX(enumC6735q50, j0, 0, 12));
        }
    }

    public final int b() {
        int i = this.h;
        if (i >= 0 && i < 101) {
            return i;
        }
        try {
            return ((BatteryManager) this.a.getSystemService("batterymanager")).getIntProperty(4);
        } catch (Exception unused) {
            return -1;
        }
    }

    public final String c(Intent intent) {
        BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
        if (bluetoothDevice == null) {
            return "";
        }
        if (Build.VERSION.SDK_INT >= 31 && RQ2.b(this.a, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return "";
        }
        try {
            String name = bluetoothDevice.getName();
            return name == null ? "" : name;
        } catch (SecurityException unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(EX ex) {
        Object f50;
        EnumC6735q50 enumC6735q50;
        Long l;
        F50 f502;
        Long l2;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f < 3000) {
            return;
        }
        H50 h50 = this.e;
        EX a = EX.a(ex, null, currentTimeMillis, 7);
        h50.getClass();
        int[] iArr = G50.a;
        EnumC6735q50 enumC6735q502 = a.a;
        boolean z = true;
        if (iArr[enumC6735q502.ordinal()] == 1) {
            h50.a = false;
            h50.b = false;
            int i = a.c;
            if (95 > i || i >= 101) {
                h50.c = false;
            }
        }
        EnumC6735q50 enumC6735q503 = EnumC6735q50.T;
        E50 e50 = E50.c;
        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) h50.d;
        HashMap hashMap = (HashMap) h50.e;
        if (enumC6735q502 == enumC6735q503 || enumC6735q502 == EnumC6735q50.U) {
            if (((EnumC6735q50) h50.f) == enumC6735q502) {
                f50 = new F50(AbstractC5894mj.s("already told ", enumC6735q502.N));
            } else {
                h50.f = enumC6735q502;
                if (((Boolean) interfaceC0543Ff0.l(enumC6735q502)).booleanValue()) {
                    hashMap.put(enumC6735q502, Long.valueOf(currentTimeMillis));
                    f50 = e50;
                } else {
                    f50 = new F50("off");
                }
            }
        } else if (((Boolean) interfaceC0543Ff0.l(enumC6735q502)).booleanValue()) {
            int ordinal = enumC6735q502.ordinal();
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (ordinal == 4) {
                        if (h50.b) {
                            f50 = new F50("already warned this cycle");
                        } else {
                            h50.b = true;
                        }
                    }
                    int ordinal2 = enumC6735q502.ordinal();
                    enumC6735q50 = ordinal2 != 7 ? ordinal2 != 8 ? null : EnumC6735q50.a0 : EnumC6735q50.b0;
                    if (enumC6735q50 != null || (l2 = (Long) hashMap.get(enumC6735q50)) == null || currentTimeMillis - l2.longValue() >= 3000) {
                        l = (Long) hashMap.get(enumC6735q502);
                        if (l != null || currentTimeMillis - l.longValue() >= 60000) {
                            hashMap.put(enumC6735q502, Long.valueOf(currentTimeMillis));
                            f50 = e50;
                        } else {
                            f502 = new F50(AbstractC1815Rl1.f(currentTimeMillis - l.longValue(), "repeat (", "ms ago)"));
                        }
                    } else {
                        f502 = new F50("flapping (" + enumC6735q50.N + " " + (currentTimeMillis - l2.longValue()) + "ms ago)");
                    }
                    f50 = f502;
                } else if (h50.a) {
                    f50 = new F50("already warned this cycle");
                } else {
                    h50.a = true;
                    int ordinal22 = enumC6735q502.ordinal();
                    if (ordinal22 != 7) {
                    }
                    if (enumC6735q50 != null) {
                    }
                    l = (Long) hashMap.get(enumC6735q502);
                    if (l != null) {
                    }
                    hashMap.put(enumC6735q502, Long.valueOf(currentTimeMillis));
                    f50 = e50;
                }
            } else if (h50.c) {
                f50 = new F50("already said full");
            } else {
                h50.c = true;
                int ordinal222 = enumC6735q502.ordinal();
                if (ordinal222 != 7) {
                }
                if (enumC6735q50 != null) {
                }
                l = (Long) hashMap.get(enumC6735q502);
                if (l != null) {
                }
                hashMap.put(enumC6735q502, Long.valueOf(currentTimeMillis));
                f50 = e50;
            }
        } else {
            f50 = new F50("off");
        }
        if (f50 instanceof F50) {
            F50 f503 = (F50) f50;
            if (m.contains(f503.c) || AbstractC2396Xa2.u(f503.c, "repeat (", false)) {
                return;
            }
            File file = W5.a;
            IB0.l("EVENT ", ex.a.N, " skipped — ", f503.c);
            return;
        }
        if (f50.equals(e50)) {
            File file2 = W5.a;
            String str = ex.a.N;
            String str2 = ex.b;
            int i2 = ex.c;
            StringBuilder o = AbstractC8195vw.o("EVENT ", str, " announce detail='", str2, "' pct=");
            o.append(i2);
            W5.c(o.toString());
            synchronized (this.i) {
                List e = AbstractC3312cP2.e(this.i, EX.a(ex, null, currentTimeMillis, 7));
                if (e.size() >= this.i.size()) {
                    z = false;
                }
                this.i.clear();
                this.i.addAll(e);
            }
            if (z) {
                AbstractC8195vw.v("EVENT ", ex.a.N, " cancels the charger line still waiting: nothing said");
            }
            F82 f82 = this.j;
            if (f82 != null) {
                f82.g(null);
            }
            this.j = KX2.d(this.c, null, 0, new GX(this, null), 3);
        }
    }

    public final void e() {
        if (this.g) {
            try {
                this.a.unregisterReceiver(this.k);
            } catch (Throwable unused) {
            }
            FX fx = this.l;
            if (fx != null) {
                try {
                    ((ConnectivityManager) this.a.getSystemService("connectivity")).unregisterNetworkCallback(fx);
                } catch (Throwable unused2) {
                }
            }
            this.l = null;
            F82 f82 = this.j;
            if (f82 != null) {
                f82.g(null);
            }
            this.j = null;
            synchronized (this.i) {
                this.i.clear();
            }
            this.g = false;
        }
    }
}
