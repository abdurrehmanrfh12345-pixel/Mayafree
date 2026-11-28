package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class DQ implements Runnable {
    public final /* synthetic */ int N;
    public Object O;
    public Object P;
    public Object Q;

    public /* synthetic */ DQ() {
        this.N = 1;
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, in1] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, in1] */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj = null;
        switch (this.N) {
            case 0:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.Q;
                Context context = (Context) this.P;
                Intent intent = (Intent) this.O;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    C7363sb1 m = C7363sb1.m();
                    int i = ConstraintProxyUpdateReceiver.a;
                    m.getClass();
                    AbstractC7919up1.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    AbstractC7919up1.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    AbstractC7919up1.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    AbstractC7919up1.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 1:
                try {
                    obj = ((Callable) this.O).call();
                } catch (Exception unused) {
                }
                ((Handler) this.Q).post(new RunnableC2622Zf0(10, (C7222s20) ((PQ) this.P), obj));
                return;
            case 2:
                ((PC1) this.O).h((C92) this.P, (WW) this.Q);
                return;
            default:
                C5221k13 c5221k13 = (C5221k13) this.O;
                HashMap hashMap = c5221k13.j;
                CY2 cy2 = (CY2) this.P;
                C8046vK2 c8046vK2 = (C8046vK2) hashMap.get(cy2);
                if (c8046vK2 != null) {
                    Iterator it = ((XJ2) c8046vK2.b()).iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Object obj2 = (Collection) c8046vK2.P.get(next);
                        if (obj2 == null) {
                            obj2 = new ArrayList(3);
                        }
                        List list = (List) obj2;
                        ArrayList arrayList = new ArrayList(list instanceof RandomAccess ? new C5046jK2(c8046vK2, next, list, null) : new C5046jK2(c8046vK2, next, list, null));
                        Collections.sort(arrayList);
                        ?? obj3 = new Object();
                        Iterator it2 = arrayList.iterator();
                        long j = 0;
                        while (it2.hasNext()) {
                            j += ((Long) it2.next()).longValue();
                        }
                        obj3.c = Long.valueOf((j / arrayList.size()) & Long.MAX_VALUE);
                        obj3.a = Long.valueOf(C5221k13.a(arrayList, 100.0d) & Long.MAX_VALUE);
                        obj3.f = Long.valueOf(C5221k13.a(arrayList, 75.0d) & Long.MAX_VALUE);
                        obj3.e = Long.valueOf(C5221k13.a(arrayList, 50.0d) & Long.MAX_VALUE);
                        obj3.d = Long.valueOf(C5221k13.a(arrayList, 25.0d) & Long.MAX_VALUE);
                        obj3.b = Long.valueOf(C5221k13.a(arrayList, 0.0d) & Long.MAX_VALUE);
                        C3348cY2 c3348cY2 = new C3348cY2(obj3);
                        int size = arrayList.size();
                        C1121Kt2 c1121Kt2 = (C1121Kt2) this.Q;
                        c1121Kt2.getClass();
                        C3308cO2 c3308cO2 = (C3308cO2) next;
                        ?? obj4 = new Object();
                        obj4.c = ((C7836uU2) c1121Kt2.N).i ? AY2.TYPE_THICK : AY2.TYPE_THIN;
                        C0556Fi1 c0556Fi1 = new C0556Fi1(20, false);
                        c0556Fi1.P = Integer.valueOf(size & Reader.READ_DONE);
                        c0556Fi1.O = c3308cO2;
                        c0556Fi1.Q = c3348cY2;
                        obj4.f = new C4562hO2(c0556Fi1);
                        KP2.N.execute(new PB(c5221k13, new C3874ef((C4911in1) obj4, 0), cy2, c5221k13.c()));
                    }
                    hashMap.remove(cy2);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ DQ(Object obj, Object obj2, Object obj3, int i) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
        this.Q = obj3;
    }

    public /* synthetic */ DQ(C5221k13 c5221k13, C1121Kt2 c1121Kt2) {
        this.N = 3;
        CY2 cy2 = CY2.AGGREGATED_ON_DEVICE_BARCODE_DETECTION;
        this.O = c5221k13;
        this.P = cy2;
        this.Q = c1121Kt2;
    }
}
