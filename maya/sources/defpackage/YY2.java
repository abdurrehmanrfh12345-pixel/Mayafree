package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class YY2 {
    public static final Object h = new Object();
    public static YY2 i;
    public static HandlerThread j;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile ZH2 c;
    public final CP d;
    public final long e;
    public final long f;
    public volatile Executor g;

    /* JADX WARN: Type inference failed for: r2v2, types: [ZH2, android.os.Handler] */
    public YY2(Context context, Looper looper) {
        C9102zY2 c9102zY2 = new C9102zY2(this);
        this.b = context.getApplicationContext();
        ?? handler = new Handler(looper, c9102zY2);
        Looper.getMainLooper();
        this.c = handler;
        if (CP.Q == null) {
            synchronized (CP.P) {
                try {
                    if (CP.Q == null) {
                        CP.Q = new CP(0);
                    }
                } finally {
                }
            }
        }
        CP cp = CP.Q;
        AbstractC8082vT2.k(cp);
        this.d = cp;
        this.e = 5000L;
        this.f = 300000L;
        this.g = null;
    }

    public final void a(String str, ServiceConnection serviceConnection, boolean z) {
        TW2 tw2 = new TW2(str, z);
        AbstractC8082vT2.l(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.a) {
            try {
                ServiceConnectionC8598xX2 serviceConnectionC8598xX2 = (ServiceConnectionC8598xX2) this.a.get(tw2);
                if (serviceConnectionC8598xX2 == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: ".concat(tw2.toString()));
                }
                if (!serviceConnectionC8598xX2.a.containsKey(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=".concat(tw2.toString()));
                }
                serviceConnectionC8598xX2.a.remove(serviceConnection);
                if (serviceConnectionC8598xX2.a.isEmpty()) {
                    this.c.sendMessageDelayed(this.c.obtainMessage(0, tw2), this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(TW2 tw2, ServiceConnectionC8054vM2 serviceConnectionC8054vM2, String str) {
        boolean z;
        synchronized (this.a) {
            try {
                ServiceConnectionC8598xX2 serviceConnectionC8598xX2 = (ServiceConnectionC8598xX2) this.a.get(tw2);
                Executor executor = this.g;
                if (serviceConnectionC8598xX2 == null) {
                    serviceConnectionC8598xX2 = new ServiceConnectionC8598xX2(this, tw2);
                    serviceConnectionC8598xX2.a.put(serviceConnectionC8054vM2, serviceConnectionC8054vM2);
                    serviceConnectionC8598xX2.a(str, executor);
                    this.a.put(tw2, serviceConnectionC8598xX2);
                } else {
                    this.c.removeMessages(0, tw2);
                    if (serviceConnectionC8598xX2.a.containsKey(serviceConnectionC8054vM2)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=".concat(tw2.toString()));
                    }
                    serviceConnectionC8598xX2.a.put(serviceConnectionC8054vM2, serviceConnectionC8054vM2);
                    int i2 = serviceConnectionC8598xX2.b;
                    if (i2 == 1) {
                        serviceConnectionC8054vM2.onServiceConnected(serviceConnectionC8598xX2.f, serviceConnectionC8598xX2.d);
                    } else if (i2 == 2) {
                        serviceConnectionC8598xX2.a(str, executor);
                    }
                }
                z = serviceConnectionC8598xX2.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
