package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.common.internal.a;

/* renamed from: vM2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ServiceConnectionC8054vM2 implements ServiceConnection {
    public final int a;
    public final /* synthetic */ a b;

    public ServiceConnectionC8054vM2(a aVar, int i) {
        this.b = aVar;
        this.a = i;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        int i;
        int i2;
        a aVar = this.b;
        if (iBinder == null) {
            synchronized (aVar.f) {
                i = aVar.m;
            }
            if (i == 3) {
                aVar.t = true;
                i2 = 5;
            } else {
                i2 = 4;
            }
            AJ2 aj2 = aVar.e;
            aj2.sendMessage(aj2.obtainMessage(i2, aVar.v.get(), 16));
            return;
        }
        synchronized (aVar.g) {
            try {
                a aVar2 = this.b;
                IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                aVar2.h = (queryLocalInterface == null || !(queryLocalInterface instanceof C7038rI2)) ? new C7038rI2(iBinder) : (C7038rI2) queryLocalInterface;
            } catch (Throwable th) {
                throw th;
            }
        }
        a aVar3 = this.b;
        int i3 = this.a;
        aVar3.getClass();
        C7312sO2 c7312sO2 = new C7312sO2(aVar3, 0);
        AJ2 aj22 = aVar3.e;
        aj22.sendMessage(aj22.obtainMessage(7, i3, -1, c7312sO2));
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        a aVar;
        synchronized (this.b.g) {
            aVar = this.b;
            aVar.h = null;
        }
        int i = this.a;
        AJ2 aj2 = aVar.e;
        aj2.sendMessage(aj2.obtainMessage(6, i, 1));
    }
}
