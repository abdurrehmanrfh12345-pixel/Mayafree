package defpackage;

/* renamed from: pz, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C6708pz implements InterfaceC2269Vv {
    public final /* synthetic */ C7707tz N;

    public /* synthetic */ C6708pz(C7707tz c7707tz) {
        this.N = c7707tz;
    }

    public void a() {
        C7707tz c7707tz = this.N;
        synchronized (c7707tz.a) {
            try {
                if (c7707tz.l == 5) {
                    c7707tz.g(c7707tz.g);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC2269Vv
    public Object p(C2165Uv c2165Uv) {
        String str;
        C7707tz c7707tz = this.N;
        synchronized (c7707tz.a) {
            AbstractC9082zT2.h("Release completer expected to be null", c7707tz.n == null);
            c7707tz.n = c2165Uv;
            str = "Release[session=" + c7707tz + "]";
        }
        return str;
    }
}
