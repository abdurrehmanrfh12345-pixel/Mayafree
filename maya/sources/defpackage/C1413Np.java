package defpackage;

import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.os.ParcelUuid;
import java.util.Iterator;
import java.util.List;

/* renamed from: Np, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1413Np extends ScanCallback {
    public final /* synthetic */ QG1 a;
    public final /* synthetic */ InterfaceC0543Ff0 b;

    public C1413Np(QG1 qg1, I i) {
        this.a = qg1;
        this.b = i;
    }

    public final void a(ScanResult scanResult) {
        Object rk1;
        String str;
        String a;
        List<ParcelUuid> serviceUuids;
        try {
            ScanRecord scanRecord = scanResult.getScanRecord();
            if (scanRecord == null || (str = scanRecord.getDeviceName()) == null) {
                try {
                    rk1 = scanResult.getDevice().getName();
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                if (rk1 instanceof RK1) {
                    rk1 = null;
                }
                str = (String) rk1;
                if (str == null) {
                    str = "";
                }
            }
            if (scanRecord != null && (serviceUuids = scanRecord.getServiceUuids()) != null && !serviceUuids.isEmpty()) {
                Iterator<T> it = serviceUuids.iterator();
                while (it.hasNext()) {
                    if (TX2.b(((ParcelUuid) it.next()).getUuid(), C6089nV0.b)) {
                        break;
                    }
                }
            }
            if (!AbstractC2396Xa2.u(str, "MAYA-", false)) {
                return;
            }
            C6089nV0 c6089nV0 = C6089nV0.a;
            String address = scanResult.getDevice().getAddress();
            if (address == null || (a = C6089nV0.a(address)) == null) {
                return;
            }
            this.b.l(new C6668pp(a, scanResult.getRssi(), str));
        } catch (Exception e) {
            e.getMessage();
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onBatchScanResults(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a((ScanResult) it.next());
        }
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i) {
        this.a.N = true;
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i, ScanResult scanResult) {
        a(scanResult);
    }
}
