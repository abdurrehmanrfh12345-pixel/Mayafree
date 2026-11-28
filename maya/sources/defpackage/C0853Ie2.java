package defpackage;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: Ie2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0853Ie2 implements InterfaceC6396oj1, T50 {
    public static final /* synthetic */ int W = 0;
    public final C3022bF2 N;
    public final C3773eF2 O;
    public final Object P = new Object();
    public SE2 Q;
    public final LinkedHashMap R;
    public final HashMap S;
    public final HashMap T;
    public final C9126ze2 U;
    public InterfaceC0749He2 V;

    static {
        C7363sb1.t("SystemFgDispatcher");
    }

    public C0853Ie2(Context context) {
        C3022bF2 l = C3022bF2.l(context);
        this.N = l;
        this.O = l.l;
        this.Q = null;
        this.R = new LinkedHashMap();
        this.T = new HashMap();
        this.S = new HashMap();
        this.U = new C9126ze2(l.r);
        l.n.a(this);
    }

    public static Intent a(Context context, SE2 se2, C5124je0 c5124je0) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", c5124je0.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c5124je0.b);
        intent.putExtra("KEY_NOTIFICATION", c5124je0.c);
        intent.putExtra("KEY_WORKSPEC_ID", se2.a);
        intent.putExtra("KEY_GENERATION", se2.b);
        return intent;
    }

    public static Intent c(Context context, SE2 se2, C5124je0 c5124je0) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", se2.a);
        intent.putExtra("KEY_GENERATION", se2.b);
        intent.putExtra("KEY_NOTIFICATION_ID", c5124je0.a);
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", c5124je0.b);
        intent.putExtra("KEY_NOTIFICATION", c5124je0.c);
        return intent;
    }

    @Override // defpackage.InterfaceC6396oj1
    public final void b(C5777mF2 c5777mF2, NQ nq) {
        if (nq instanceof MQ) {
            String str = c5777mF2.a;
            C7363sb1.m().getClass();
            SE2 d = AbstractC9086zU2.d(c5777mF2);
            C3022bF2 c3022bF2 = this.N;
            c3022bF2.getClass();
            c3022bF2.l.a(new RunnableC5861ma2(c3022bF2.n, new C92(d), true, -512));
        }
    }

    @Override // defpackage.T50
    public final void d(SE2 se2, boolean z) {
        Map.Entry entry;
        synchronized (this.P) {
            try {
                InterfaceC1974Sz0 interfaceC1974Sz0 = ((C5777mF2) this.S.remove(se2)) != null ? (InterfaceC1974Sz0) this.T.remove(se2) : null;
                if (interfaceC1974Sz0 != null) {
                    interfaceC1974Sz0.g(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C5124je0 c5124je0 = (C5124je0) this.R.remove(se2);
        if (se2.equals(this.Q)) {
            if (this.R.size() > 0) {
                Iterator it = this.R.entrySet().iterator();
                Object next = it.next();
                while (true) {
                    entry = (Map.Entry) next;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                }
                this.Q = (SE2) entry.getKey();
                if (this.V != null) {
                    C5124je0 c5124je02 = (C5124je0) entry.getValue();
                    InterfaceC0749He2 interfaceC0749He2 = this.V;
                    SystemForegroundService systemForegroundService = (SystemForegroundService) interfaceC0749He2;
                    systemForegroundService.O.post(new RunnableC0957Je2(systemForegroundService, c5124je02.a, c5124je02.c, c5124je02.b));
                    SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.V;
                    systemForegroundService2.O.post(new RunnableC2581Yv(systemForegroundService2, c5124je02.a, 2));
                }
            } else {
                this.Q = null;
            }
        }
        InterfaceC0749He2 interfaceC0749He22 = this.V;
        if (c5124je0 == null || interfaceC0749He22 == null) {
            return;
        }
        C7363sb1 m = C7363sb1.m();
        se2.toString();
        m.getClass();
        SystemForegroundService systemForegroundService3 = (SystemForegroundService) interfaceC0749He22;
        systemForegroundService3.O.post(new RunnableC2581Yv(systemForegroundService3, c5124je0.a, 2));
    }

    public final void e(Intent intent) {
        int i = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        SE2 se2 = new SE2(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_GENERATION", 0));
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        C7363sb1.m().getClass();
        if (notification == null || this.V == null) {
            return;
        }
        C5124je0 c5124je0 = new C5124je0(intExtra, notification, intExtra2);
        LinkedHashMap linkedHashMap = this.R;
        linkedHashMap.put(se2, c5124je0);
        if (this.Q == null) {
            this.Q = se2;
            SystemForegroundService systemForegroundService = (SystemForegroundService) this.V;
            systemForegroundService.O.post(new RunnableC0957Je2(systemForegroundService, intExtra, notification, intExtra2));
            return;
        }
        SystemForegroundService systemForegroundService2 = (SystemForegroundService) this.V;
        systemForegroundService2.O.post(new RunnableC5127jf(systemForegroundService2, intExtra, notification, 3));
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            i |= ((C5124je0) ((Map.Entry) it.next()).getValue()).b;
        }
        C5124je0 c5124je02 = (C5124je0) linkedHashMap.get(this.Q);
        if (c5124je02 != null) {
            SystemForegroundService systemForegroundService3 = (SystemForegroundService) this.V;
            systemForegroundService3.O.post(new RunnableC0957Je2(systemForegroundService3, c5124je02.a, c5124je02.c, i));
        }
    }

    public final void f() {
        this.V = null;
        synchronized (this.P) {
            try {
                Iterator it = this.T.values().iterator();
                while (it.hasNext()) {
                    ((InterfaceC1974Sz0) it.next()).g(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.N.n.f(this);
    }
}
