package defpackage;

import android.util.Log;
import android.util.Size;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: iW, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4842iW {
    public static final Size k = new Size(0, 0);
    public static final AtomicInteger l = new AtomicInteger(0);
    public static final AtomicInteger m = new AtomicInteger(0);
    public final Object a = new Object();
    public int b = 0;
    public boolean c = false;
    public C2165Uv d;
    public final C2477Xv e;
    public C2165Uv f;
    public final C2477Xv g;
    public final Size h;
    public final int i;
    public Class j;

    public AbstractC4842iW(Size size, int i) {
        this.h = size;
        this.i = i;
        final int i2 = 0;
        C2477Xv b = AbstractC4853iY2.b(new InterfaceC2269Vv(this) { // from class: fW
            public final /* synthetic */ AbstractC4842iW O;

            {
                this.O = this;
            }

            @Override // defpackage.InterfaceC2269Vv
            public final Object p(C2165Uv c2165Uv) {
                switch (i2) {
                    case 0:
                        AbstractC4842iW abstractC4842iW = this.O;
                        synchronized (abstractC4842iW.a) {
                            abstractC4842iW.d = c2165Uv;
                        }
                        return "DeferrableSurface-termination(" + abstractC4842iW + ")";
                    default:
                        AbstractC4842iW abstractC4842iW2 = this.O;
                        synchronized (abstractC4842iW2.a) {
                            abstractC4842iW2.f = c2165Uv;
                        }
                        return "DeferrableSurface-close(" + abstractC4842iW2 + ")";
                }
            }
        });
        this.e = b;
        final int i3 = 1;
        this.g = AbstractC4853iY2.b(new InterfaceC2269Vv(this) { // from class: fW
            public final /* synthetic */ AbstractC4842iW O;

            {
                this.O = this;
            }

            @Override // defpackage.InterfaceC2269Vv
            public final Object p(C2165Uv c2165Uv) {
                switch (i3) {
                    case 0:
                        AbstractC4842iW abstractC4842iW = this.O;
                        synchronized (abstractC4842iW.a) {
                            abstractC4842iW.d = c2165Uv;
                        }
                        return "DeferrableSurface-termination(" + abstractC4842iW + ")";
                    default:
                        AbstractC4842iW abstractC4842iW2 = this.O;
                        synchronized (abstractC4842iW2.a) {
                            abstractC4842iW2.f = c2165Uv;
                        }
                        return "DeferrableSurface-close(" + abstractC4842iW2 + ")";
                }
            }
        });
        if (YZ2.a(3, "DeferrableSurface")) {
            m.incrementAndGet();
            l.get();
            toString();
            b.O.a(new RunnableC4340gW(this, Log.getStackTraceString(new Exception())), AbstractC7102rY2.k());
        }
    }

    public final void a() {
        C2165Uv c2165Uv;
        synchronized (this.a) {
            try {
                if (this.c) {
                    c2165Uv = null;
                } else {
                    this.c = true;
                    this.f.b(null);
                    if (this.b == 0) {
                        c2165Uv = this.d;
                        this.d = null;
                    } else {
                        c2165Uv = null;
                    }
                    if (YZ2.a(3, "DeferrableSurface")) {
                        toString();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c2165Uv != null) {
            c2165Uv.b(null);
        }
    }

    public final void b() {
        C2165Uv c2165Uv;
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i2 = i - 1;
                this.b = i2;
                if (i2 == 0 && this.c) {
                    c2165Uv = this.d;
                    this.d = null;
                } else {
                    c2165Uv = null;
                }
                if (YZ2.a(3, "DeferrableSurface")) {
                    toString();
                    if (this.b == 0) {
                        m.get();
                        l.decrementAndGet();
                        toString();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c2165Uv != null) {
            c2165Uv.b(null);
        }
    }

    public final InterfaceFutureC8790yJ0 c() {
        synchronized (this.a) {
            try {
                if (this.c) {
                    return new C5196jw0(new C4591hW(this, "DeferrableSurface already closed."), 1);
                }
                return e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.a) {
            try {
                int i = this.b;
                if (i == 0 && this.c) {
                    throw new C4591hW(this, "Cannot begin use on a closed surface.");
                }
                this.b = i + 1;
                if (YZ2.a(3, "DeferrableSurface")) {
                    if (this.b == 1) {
                        m.get();
                        l.incrementAndGet();
                        toString();
                    }
                    toString();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract InterfaceFutureC8790yJ0 e();
}
