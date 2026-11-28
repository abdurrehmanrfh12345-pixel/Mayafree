package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: rK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7044rK0 {
    public volatile boolean c;
    public boolean d;
    public String e;
    public final Object a = new Object();
    public final long b = System.currentTimeMillis();
    public List f = H30.N;

    public final void a(final InterfaceC0439Ef0 interfaceC0439Ef0) {
        final int i = 1;
        final int i2 = 0;
        synchronized (this.a) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((ScheduledFuture) it.next()).cancel(false);
            }
        }
        C0021Ae2 c0021Ae2 = C8544xK0.d;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) c0021Ae2.getValue();
        Runnable runnable = new Runnable(this) { // from class: qK0
            public final /* synthetic */ C7044rK0 O;

            {
                this.O = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                boolean z2;
                switch (i2) {
                    case 0:
                        C7044rK0 c7044rK0 = this.O;
                        InterfaceC0439Ef0 interfaceC0439Ef02 = interfaceC0439Ef0;
                        synchronized (c7044rK0.a) {
                            if (!c7044rK0.d && !c7044rK0.c && c7044rK0.e == null) {
                                c7044rK0.e = "first byte";
                                z = true;
                            }
                            z = false;
                        }
                        if (z) {
                            try {
                                interfaceC0439Ef02.a();
                                return;
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                        return;
                    default:
                        C7044rK0 c7044rK02 = this.O;
                        InterfaceC0439Ef0 interfaceC0439Ef03 = interfaceC0439Ef0;
                        synchronized (c7044rK02.a) {
                            if (!c7044rK02.d && c7044rK02.e == null) {
                                c7044rK02.e = "total";
                                z2 = true;
                            }
                            z2 = false;
                        }
                        if (z2) {
                            try {
                                interfaceC0439Ef03.a();
                                return;
                            } catch (Throwable unused2) {
                                return;
                            }
                        }
                        return;
                }
            }
        };
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ScheduledFuture<?> schedule = scheduledThreadPoolExecutor.schedule(runnable, 60000L, timeUnit);
        ScheduledFuture<?> schedule2 = ((ScheduledThreadPoolExecutor) c0021Ae2.getValue()).schedule(new Runnable(this) { // from class: qK0
            public final /* synthetic */ C7044rK0 O;

            {
                this.O = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean z;
                boolean z2;
                switch (i) {
                    case 0:
                        C7044rK0 c7044rK0 = this.O;
                        InterfaceC0439Ef0 interfaceC0439Ef02 = interfaceC0439Ef0;
                        synchronized (c7044rK0.a) {
                            if (!c7044rK0.d && !c7044rK0.c && c7044rK0.e == null) {
                                c7044rK0.e = "first byte";
                                z = true;
                            }
                            z = false;
                        }
                        if (z) {
                            try {
                                interfaceC0439Ef02.a();
                                return;
                            } catch (Throwable unused) {
                                return;
                            }
                        }
                        return;
                    default:
                        C7044rK0 c7044rK02 = this.O;
                        InterfaceC0439Ef0 interfaceC0439Ef03 = interfaceC0439Ef0;
                        synchronized (c7044rK02.a) {
                            if (!c7044rK02.d && c7044rK02.e == null) {
                                c7044rK02.e = "total";
                                z2 = true;
                            }
                            z2 = false;
                        }
                        if (z2) {
                            try {
                                interfaceC0439Ef03.a();
                                return;
                            } catch (Throwable unused2) {
                                return;
                            }
                        }
                        return;
                }
            }
        }, 300000L, timeUnit);
        synchronized (this.a) {
            this.f = TK.m(schedule, schedule2);
        }
    }

    public final void b() {
        synchronized (this.a) {
            this.d = true;
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((ScheduledFuture) it.next()).cancel(false);
            }
        }
    }
}
