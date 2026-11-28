package defpackage;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.nfc.NfcAdapter;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;

/* renamed from: ge2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4375ge2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ HX1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4375ge2(Context context, HX1 hx1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = hx1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4375ge2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C4375ge2 c4375ge2 = new C4375ge2(this.S, this.T, cs);
        c4375ge2.R = obj;
        return c4375ge2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Object rk1;
        int ordinal;
        Object rk12;
        LX2.c(obj);
        Context applicationContext = this.S.getApplicationContext();
        try {
            ordinal = this.T.ordinal();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (ordinal == 1) {
            try {
                Object systemService = applicationContext.getSystemService("bluetooth");
                BluetoothManager bluetoothManager = systemService instanceof BluetoothManager ? (BluetoothManager) systemService : null;
                rk12 = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
            } catch (Throwable th2) {
                rk12 = new RK1(th2);
            }
            if (rk12 instanceof RK1) {
                rk12 = null;
            }
            if (((BluetoothAdapter) rk12) == null) {
                rk1 = "is phone me Bluetooth nahi mila.";
                if (rk1 instanceof RK1) {
                }
            }
        } else if (ordinal == 2) {
            Object systemService2 = applicationContext.getSystemService("phone");
            TelephonyManager telephonyManager = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
            if (SubscriptionManager.getDefaultDataSubscriptionId() == -1 && telephonyManager != null && telephonyManager.getSimState() == 1) {
                rk1 = "phone me SIM nahi hai.";
                if (rk1 instanceof RK1) {
                }
            }
        } else if (ordinal == 5 && NfcAdapter.getDefaultAdapter(applicationContext) == null) {
            rk1 = "is phone me NFC nahi hai.";
            if (rk1 instanceof RK1) {
                return rk1;
            }
            return null;
        }
        rk1 = null;
        if (rk1 instanceof RK1) {
        }
    }
}
