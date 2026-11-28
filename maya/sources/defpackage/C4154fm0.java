package defpackage;

import java.util.List;
import org.json.JSONObject;

/* renamed from: fm0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4154fm0 implements InterfaceC3694dw2 {
    public InterfaceC3945ew2 a;
    public final /* synthetic */ C4906im0 b;

    public C4154fm0(C4906im0 c4906im0) {
        this.b = c4906im0;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.InterfaceC3694dw2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        InterfaceC3945ew2 l;
        int C = AbstractC8195vw.C(p());
        if (C == 0) {
            this.b.a.a();
            return;
        }
        if (C != 1) {
            if (C != 2) {
                return;
            }
            InterfaceC3945ew2 interfaceC3945ew2 = this.a;
            (interfaceC3945ew2 != null ? interfaceC3945ew2 : null).close();
            return;
        }
        C4906im0 c4906im0 = this.b;
        synchronized (c4906im0.d) {
            try {
                if (this != c4906im0.g) {
                    return;
                }
                WW ww = c4906im0.h;
                if (ww == null) {
                    return;
                }
                C5407km0 c5407km0 = c4906im0.e;
                C5156jm0 c5156jm0 = (C5156jm0) ww.O;
                if (!c5407km0.b && c5407km0.c.isEmpty()) {
                    if (c5156jm0.b == c5407km0.g) {
                        l = c4906im0.f.a;
                        if (l == null) {
                            l = null;
                        }
                        c4906im0.f = this;
                        InterfaceC3945ew2 interfaceC3945ew22 = this.a;
                        if (interfaceC3945ew22 == null) {
                            interfaceC3945ew22 = null;
                        }
                        c4906im0.k = interfaceC3945ew22;
                        c4906im0.g = null;
                        c4906im0.h = null;
                        C5407km0 c5407km02 = c4906im0.e;
                        c5407km02.d = null;
                        c5407km02.e = 0;
                        ((NL) ww.P).h0(C6657pm0.a);
                        if (l == null) {
                            l.close();
                            return;
                        }
                        return;
                    }
                }
                ((NL) ww.P).h0(C6407om0.a);
                l = c4906im0.l();
                if (l == null) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void b(String str, String str2, JSONObject jSONObject) {
        C4906im0 c4906im0 = this.b;
        synchronized (c4906im0.d) {
            if (q() != 1) {
                return;
            }
            C5407km0 c5407km0 = c4906im0.e;
            c5407km0.c.add(str2);
            c5407km0.b();
            this.b.a.b(str, str2, jSONObject);
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void c(byte[] bArr) {
        C4906im0 c4906im0 = this.b;
        synchronized (c4906im0.d) {
            if (q() != 1) {
                return;
            }
            c4906im0.e.b();
            this.b.a.c(bArr);
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void d(long j) {
        if (p() == 1) {
            this.b.a.d(j);
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void e(long j, long j2) {
        if (p() == 1) {
            this.b.a.e(j, j2);
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void f(String str) {
        if (p() != 1) {
            return;
        }
        C4906im0 c4906im0 = this.b;
        synchronized (c4906im0.d) {
            C5407km0 c5407km0 = c4906im0.e;
            c5407km0.getClass();
            if (str.length() != 0) {
                c5407km0.a();
                c5407km0.d = str;
                c5407km0.f = ((Number) c5407km0.a.a()).longValue();
                if (!c5407km0.b) {
                    c5407km0.e++;
                }
            }
        }
        this.b.a.f(str);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void g(long j) {
        if (p() == 1) {
            this.b.a.g(j);
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void h() {
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void i(String str) {
        C4906im0 c4906im0 = this.b;
        synchronized (c4906im0.d) {
            if (q() != 1) {
                return;
            }
            c4906im0.e.b();
            this.b.a.i(str);
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void j() {
        C4906im0 c4906im0 = this.b;
        synchronized (c4906im0.d) {
            if (q() != 1) {
                return;
            }
            c4906im0.e.b();
            this.b.a.j();
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void k() {
        C4906im0 c4906im0 = this.b;
        synchronized (c4906im0.d) {
            if (q() != 1) {
                return;
            }
            C5407km0 c5407km0 = c4906im0.e;
            c5407km0.b = false;
            c5407km0.e = 0;
            this.b.a.k();
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void l(String str, List list, boolean z) {
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void m(String str) {
        o(str);
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void n(int i, long j, String str, boolean z) {
        boolean z2;
        InterfaceC3945ew2 l;
        NL nl;
        NL nl2;
        C4906im0 c4906im0 = this.b;
        synchronized (c4906im0.d) {
            try {
                int C = AbstractC8195vw.C(q());
                z2 = true;
                if (C != 0) {
                    l = null;
                    if (C == 1) {
                        WW ww = c4906im0.h;
                        c4906im0.l();
                        if (ww != null && (nl2 = (NL) ww.P) != null) {
                            nl2.h0(i == 0 ? C7156rm0.a : new C6157nm0(i, AbstractC1564Pa2.p0(160, str)));
                        }
                    } else if (C != 2) {
                        throw new RuntimeException();
                    }
                    z2 = false;
                } else {
                    c4906im0.j = true;
                    WW ww2 = c4906im0.h;
                    l = c4906im0.l();
                    if (ww2 != null && (nl = (NL) ww2.P) != null) {
                        nl.h0(C5657lm0.a);
                    }
                }
            } finally {
            }
        }
        if (l != null) {
            l.close();
        }
        if (z2) {
            this.b.a.n(i, j, str, z);
        }
    }

    @Override // defpackage.InterfaceC3694dw2
    public final void o(String str) {
        C4906im0 c4906im0 = this.b;
        synchronized (c4906im0.d) {
            if (q() != 1) {
                return;
            }
            c4906im0.e.b();
            this.b.a.o(str);
        }
    }

    public final int p() {
        int q;
        synchronized (this.b.d) {
            q = q();
        }
        return q;
    }

    public final int q() {
        C4906im0 c4906im0 = this.b;
        if (c4906im0.i) {
            return 3;
        }
        if (this == c4906im0.f) {
            return 1;
        }
        return this == c4906im0.g ? 2 : 3;
    }
}
