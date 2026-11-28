package defpackage;

import android.app.NotificationManager;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.net.wifi.WifiManager;
import android.provider.Settings;

/* renamed from: fe2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4124fe2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ HX1 T;
    public final /* synthetic */ boolean U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4124fe2(Context context, HX1 hx1, boolean z, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = hx1;
        this.U = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4124fe2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4124fe2 c4124fe2 = new C4124fe2(this.S, this.T, this.U, cs);
        c4124fe2.R = obj;
        return c4124fe2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
    
        if (r1 != null) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        int ordinal;
        boolean z;
        boolean z2;
        Object rk12;
        Object obj2;
        LX2.c(obj);
        Context applicationContext = this.S.getApplicationContext();
        try {
            ordinal = this.T.ordinal();
            obj2 = null;
            z = false;
            z2 = this.U;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (ordinal == 0) {
            Object systemService = applicationContext.getSystemService("wifi");
            WifiManager wifiManager = systemService instanceof WifiManager ? (WifiManager) systemService : null;
            if (wifiManager != null && wifiManager.setWifiEnabled(z2)) {
                z = true;
            }
            rk1 = Boolean.valueOf(z);
            if (!(rk1 instanceof RK1)) {
            }
        } else {
            if (ordinal != 1) {
                if (ordinal == 8) {
                    z = Settings.System.putInt(applicationContext.getContentResolver(), "accelerometer_rotation", z2 ? 1 : 0);
                } else if (ordinal == 10) {
                    Object systemService2 = applicationContext.getSystemService("notification");
                    NotificationManager notificationManager = systemService2 instanceof NotificationManager ? (NotificationManager) systemService2 : null;
                    if (notificationManager != null) {
                        notificationManager.setInterruptionFilter(z2 ? 2 : 1);
                    }
                }
                rk1 = Boolean.valueOf(z);
                return !(rk1 instanceof RK1) ? Boolean.FALSE : rk1;
            }
            try {
                Object systemService3 = applicationContext.getSystemService("bluetooth");
                BluetoothManager bluetoothManager = systemService3 instanceof BluetoothManager ? (BluetoothManager) systemService3 : null;
                rk12 = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            if (!(rk12 instanceof RK1)) {
                obj2 = rk12;
            }
            BluetoothAdapter bluetoothAdapter = (BluetoothAdapter) obj2;
            if (bluetoothAdapter != null) {
                if (z2 ? bluetoothAdapter.enable() : bluetoothAdapter.disable()) {
                    z = true;
                }
            }
            rk1 = Boolean.valueOf(z);
            if (!(rk1 instanceof RK1)) {
            }
        }
        rk1 = new RK1(th);
        if (!(rk1 instanceof RK1)) {
        }
    }
}
