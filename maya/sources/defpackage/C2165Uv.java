package defpackage;

import java.util.concurrent.Executor;

/* renamed from: Uv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2165Uv {
    public Object a;
    public C2477Xv b;
    public C6296oK1 c;
    public boolean d;

    public final void a(Runnable runnable, Executor executor) {
        C6296oK1 c6296oK1 = this.c;
        if (c6296oK1 != null) {
            c6296oK1.a(runnable, executor);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(Object obj) {
        boolean z = true;
        this.d = true;
        C2477Xv c2477Xv = this.b;
        if (c2477Xv != null) {
            C2373Wv c2373Wv = c2477Xv.O;
            c2373Wv.getClass();
            if (obj == null) {
                obj = AbstractC7712u0.T;
            }
            if (AbstractC7712u0.S.b(c2373Wv, null, obj)) {
                AbstractC7712u0.c(c2373Wv);
                if (z) {
                    this.a = null;
                    this.b = null;
                    this.c = null;
                }
                return z;
            }
        }
        z = false;
        if (z) {
        }
        return z;
    }

    public final boolean c(Throwable th) {
        this.d = true;
        C2477Xv c2477Xv = this.b;
        boolean z = c2477Xv != null && c2477Xv.O.h(th);
        if (z) {
            this.a = null;
            this.b = null;
            this.c = null;
        }
        return z;
    }

    public final void finalize() {
        C6296oK1 c6296oK1;
        C2477Xv c2477Xv = this.b;
        if (c2477Xv != null) {
            C2373Wv c2373Wv = c2477Xv.O;
            if (!c2373Wv.isDone()) {
                c2373Wv.h(new S("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, 2));
            }
        }
        if (this.d || (c6296oK1 = this.c) == null) {
            return;
        }
        c6296oK1.i(null);
    }
}
