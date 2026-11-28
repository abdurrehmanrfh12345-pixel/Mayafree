package defpackage;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;

/* renamed from: Mh1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1279Mh1 {
    public final NsdManager a;
    public final Handler b = new Handler(Looper.getMainLooper());
    public final Object c = new Object();
    public final C3886ei d = new C3886ei();
    public final HashMap e = new HashMap();
    public boolean f;
    public C1176Lh1 g;
    public volatile boolean h;
    public InterfaceC0543Ff0 i;
    public InterfaceC0439Ef0 j;

    public C1279Mh1(Context context) {
        this.a = (NsdManager) context.getApplicationContext().getSystemService("servicediscovery");
    }

    public final void a() {
        synchronized (this.c) {
            this.f = false;
        }
        c();
    }

    public final void b() {
        synchronized (this.c) {
            if (!this.h) {
                this.j = null;
                return;
            }
            this.h = false;
            this.g = null;
            this.d.clear();
            InterfaceC0439Ef0 interfaceC0439Ef0 = this.j;
            this.j = null;
            this.i = null;
            if (interfaceC0439Ef0 != null) {
                this.b.post(new RunnableC3604da(interfaceC0439Ef0, 4));
            }
        }
    }

    public final void c() {
        synchronized (this.c) {
            if (this.h && !this.f && !this.d.isEmpty()) {
                this.f = true;
                try {
                    this.a.resolveService((NsdServiceInfo) this.d.o(), new C1072Kh1(this));
                } catch (Exception e) {
                    e.getMessage();
                    a();
                }
            }
        }
    }

    public final void d(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        synchronized (this.c) {
            if (this.h) {
                return;
            }
            this.h = true;
            this.i = interfaceC0543Ff0;
            this.j = interfaceC0439Ef0;
            this.d.clear();
            this.e.clear();
            this.f = false;
            C1176Lh1 c1176Lh1 = new C1176Lh1(this);
            this.g = c1176Lh1;
            try {
                this.a.discoverServices("_maya._tcp.", 1, c1176Lh1);
            } catch (Exception unused) {
                b();
            }
        }
    }

    public final void e() {
        C1176Lh1 c1176Lh1;
        synchronized (this.c) {
            c1176Lh1 = this.g;
        }
        if (c1176Lh1 == null) {
            b();
            return;
        }
        try {
            this.a.stopServiceDiscovery(c1176Lh1);
            this.b.postDelayed(new Q9(this, 28), 1500L);
        } catch (Exception e) {
            e.getMessage();
            b();
        }
    }
}
