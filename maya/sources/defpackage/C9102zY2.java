package defpackage;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;

/* renamed from: zY2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9102zY2 implements Handler.Callback {
    public final /* synthetic */ YY2 a;

    public /* synthetic */ C9102zY2(YY2 yy2) {
        this.a = yy2;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i == 0) {
            synchronized (this.a.a) {
                try {
                    TW2 tw2 = (TW2) message.obj;
                    ServiceConnectionC8598xX2 serviceConnectionC8598xX2 = (ServiceConnectionC8598xX2) this.a.a.get(tw2);
                    if (serviceConnectionC8598xX2 != null && serviceConnectionC8598xX2.a.isEmpty()) {
                        if (serviceConnectionC8598xX2.c) {
                            serviceConnectionC8598xX2.g.c.removeMessages(1, serviceConnectionC8598xX2.e);
                            YY2 yy2 = serviceConnectionC8598xX2.g;
                            yy2.d.H(yy2.b, serviceConnectionC8598xX2);
                            serviceConnectionC8598xX2.c = false;
                            serviceConnectionC8598xX2.b = 2;
                        }
                        this.a.a.remove(tw2);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        synchronized (this.a.a) {
            try {
                TW2 tw22 = (TW2) message.obj;
                ServiceConnectionC8598xX2 serviceConnectionC8598xX22 = (ServiceConnectionC8598xX2) this.a.a.get(tw22);
                if (serviceConnectionC8598xX22 != null && serviceConnectionC8598xX22.b == 3) {
                    String.valueOf(tw22);
                    new Exception();
                    ComponentName componentName = serviceConnectionC8598xX22.f;
                    if (componentName == null) {
                        tw22.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = tw22.b;
                        AbstractC8082vT2.k(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    serviceConnectionC8598xX22.onServiceDisconnected(componentName);
                }
            } finally {
            }
        }
        return true;
    }
}
