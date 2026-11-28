package defpackage;

import android.content.Context;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.io.File;
import java.util.List;

/* loaded from: classes.dex */
public final class S82 {
    public final Context a;
    public volatile InterfaceC8166vo2 b;
    public volatile int d;
    public volatile String e;
    public volatile boolean f;
    public volatile boolean g;
    public volatile long h;
    public volatile List c = H30.N;
    public volatile InterfaceC0439Ef0 i = FL1.s0;
    public final C4625he1 j = SN2.a();
    public final C4181ft k = AbstractC5607lZ2.a(Reader.READ_DONE, 0, 6);
    public final N82 l = new N82(this, 0);

    public S82(Context context) {
        this.a = context;
    }

    public static Object c(S82 s82, long j, InterfaceC0959Jf0 interfaceC0959Jf0, CS cs) {
        return KX2.h(AbstractC7349sY.b, new Q82(s82, FL1.r0, j, interfaceC0959Jf0, null), cs);
    }

    public final void a() {
        synchronized (this) {
            this.g = true;
            b();
        }
        this.k.b(null);
    }

    public final void b() {
        try {
            InterfaceC8166vo2 interfaceC8166vo2 = this.b;
            if (interfaceC8166vo2 != null) {
                interfaceC8166vo2.close();
            }
        } catch (Throwable unused) {
        }
        this.b = null;
    }

    public final boolean d() {
        Object rk1;
        synchronized (this) {
            try {
                if (this.g) {
                    return false;
                }
                InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) SK.N(this.d, this.c);
                if (interfaceC0439Ef0 == null) {
                    return false;
                }
                InterfaceC8166vo2 interfaceC8166vo2 = (InterfaceC8166vo2) interfaceC0439Ef0.a();
                this.b = interfaceC8166vo2;
                try {
                    interfaceC8166vo2.c();
                    rk1 = C0589Fq2.a;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Throwable a = SK1.a(rk1);
                if (a != null) {
                    File file = W5.a;
                    W5.c("STANDBY ears start threw " + a.getClass().getSimpleName() + " - next provider");
                }
                if (!(rk1 instanceof RK1)) {
                    return true;
                }
                this.d++;
                b();
                return d();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
