package defpackage;

import java.util.concurrent.CancellationException;
import org.json.JSONObject;

/* renamed from: im0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4906im0 implements InterfaceC3945ew2 {
    public final InterfaceC3694dw2 a;
    public final InterfaceC0543Ff0 b;
    public final InterfaceC1063Kf0 c;
    public final Object d;
    public final C5407km0 e;
    public C4154fm0 f;
    public C4154fm0 g;
    public WW h;
    public boolean i;
    public boolean j;
    public volatile InterfaceC3945ew2 k;

    public C4906im0(C8731y41 c8731y41, String str, H41 h41) {
        P31 p31 = P31.W;
        C3903em0 c3903em0 = C3903em0.V;
        this.a = c8731y41;
        this.b = p31;
        this.c = h41;
        this.d = new Object();
        this.e = new C5407km0(c3903em0);
        C4154fm0 c4154fm0 = new C4154fm0(this);
        InterfaceC3945ew2 interfaceC3945ew2 = (InterfaceC3945ew2) h41.i(c4154fm0, str, Boolean.FALSE);
        c4154fm0.a = interfaceC3945ew2;
        this.f = c4154fm0;
        this.k = interfaceC3945ew2;
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void a(byte[] bArr) {
        this.k.a(bArr);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void b(byte[] bArr) {
        this.k.b(bArr);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void c() {
        this.k.c();
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void close() {
        InterfaceC3945ew2 l;
        InterfaceC3945ew2 interfaceC3945ew2;
        NL nl;
        synchronized (this.d) {
            try {
                this.i = true;
                WW ww = this.h;
                l = l();
                if (ww != null && (nl = (NL) ww.P) != null) {
                    nl.h0(C5657lm0.a);
                }
                interfaceC3945ew2 = this.k;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (l != null) {
            l.close();
        }
        interfaceC3945ew2.close();
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void d(String str, String str2, String str3, JSONObject jSONObject) {
        synchronized (this.d) {
            C5407km0 c5407km0 = this.e;
            c5407km0.c.remove(str);
            c5407km0.b();
        }
        this.k.d(str, str2, str3, jSONObject);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void e(byte[] bArr, boolean z) {
        this.k.e(bArr, z);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void f(String str) {
        n();
        this.k.f(str);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final boolean g(String str, byte[] bArr) {
        e(bArr, false);
        return true;
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void h(String str) {
        n();
        this.k.h(str);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void i() {
        this.k.i();
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void j(String str) {
        this.k.j(str);
    }

    @Override // defpackage.InterfaceC3945ew2
    public final void k(String str, byte[] bArr) {
        n();
        this.k.k(str, bArr);
    }

    public final InterfaceC3945ew2 l() {
        InterfaceC3945ew2 interfaceC3945ew2;
        C4154fm0 c4154fm0 = this.g;
        if (c4154fm0 == null || (interfaceC3945ew2 = c4154fm0.a) == null) {
            interfaceC3945ew2 = null;
        }
        this.g = null;
        this.h = null;
        return interfaceC3945ew2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0113 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0091 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {, blocks: (B:53:0x003e, B:55:0x0042, B:58:0x0048, B:60:0x004c, B:63:0x0053, B:67:0x0091, B:70:0x0095, B:73:0x00b0, B:85:0x005e, B:87:0x0062, B:90:0x006c, B:93:0x0073, B:95:0x0088, B:96:0x0127), top: B:52:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0095 A[Catch: all -> 0x0050, TRY_ENTER, TryCatch #0 {, blocks: (B:53:0x003e, B:55:0x0042, B:58:0x0048, B:60:0x004c, B:63:0x0053, B:67:0x0091, B:70:0x0095, B:73:0x00b0, B:85:0x005e, B:87:0x0062, B:90:0x006c, B:93:0x0073, B:95:0x0088, B:96:0x0127), top: B:52:0x003e }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m(long j, CS cs) {
        C4405gm0 c4405gm0;
        int i;
        int i2;
        C5156jm0 c5156jm0;
        C4906im0 c4906im0;
        WW ww;
        InterfaceC3945ew2 l;
        AbstractC7406sm0 abstractC7406sm0;
        if (cs instanceof C4405gm0) {
            c4405gm0 = (C4405gm0) cs;
            int i3 = c4405gm0.U;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c4405gm0.U = i3 - Integer.MIN_VALUE;
                Object obj = c4405gm0.S;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c4405gm0.U;
                if (i != 0) {
                    LX2.c(obj);
                    synchronized (this.d) {
                        if (!this.i && !this.j) {
                            if (this.h != null) {
                                return C5907mm0.a;
                            }
                            C5407km0 c5407km0 = this.e;
                            c5407km0.a();
                            String str = c5407km0.d;
                            if (str != null && !c5407km0.b && !(!c5407km0.c.isEmpty()) && ((i2 = c5407km0.e) >= 2 || (i2 >= 1 && ((Number) c5407km0.a.a()).longValue() - c5407km0.f >= 5000))) {
                                c5156jm0 = new C5156jm0(c5407km0.g, str);
                                if (c5156jm0 != null) {
                                    return C5907mm0.a;
                                }
                                C4154fm0 c4154fm0 = new C4154fm0(this);
                                InterfaceC3945ew2 interfaceC3945ew2 = (InterfaceC3945ew2) this.c.i(c4154fm0, c5156jm0.a, Boolean.TRUE);
                                c4154fm0.a = interfaceC3945ew2;
                                this.g = c4154fm0;
                                if (interfaceC3945ew2 == null) {
                                    interfaceC3945ew2 = null;
                                }
                                WW ww2 = new WW(c5156jm0, interfaceC3945ew2);
                                this.h = ww2;
                                this.b.l("LIVE handover open");
                                interfaceC3945ew2.c();
                                try {
                                    C4656hm0 c4656hm0 = new C4656hm0(ww2, null);
                                    c4405gm0.Q = this;
                                    c4405gm0.R = ww2;
                                    c4405gm0.U = 1;
                                    obj = AbstractC6067nP2.e(j, c4656hm0, c4405gm0);
                                    if (obj == enumC7579tT) {
                                        return enumC7579tT;
                                    }
                                    c4906im0 = this;
                                    ww = ww2;
                                } catch (CancellationException e) {
                                    e = e;
                                    c4906im0 = this;
                                    ww = ww2;
                                    synchronized (c4906im0.d) {
                                        l = c4906im0.h == ww ? c4906im0.l() : null;
                                    }
                                    if (l != null) {
                                        l.close();
                                    }
                                    throw e;
                                }
                            }
                            c5156jm0 = null;
                            if (c5156jm0 != null) {
                            }
                        }
                        return C5657lm0.a;
                    }
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ww = c4405gm0.R;
                c4906im0 = c4405gm0.Q;
                try {
                    LX2.c(obj);
                } catch (CancellationException e2) {
                    e = e2;
                    synchronized (c4906im0.d) {
                    }
                }
                abstractC7406sm0 = (AbstractC7406sm0) obj;
                if (abstractC7406sm0 == null) {
                    return abstractC7406sm0;
                }
                synchronized (c4906im0.d) {
                    if (((NL) ww.P).d0()) {
                        return ((NL) ww.P).O();
                    }
                    NL nl = (NL) ww.P;
                    C6907qm0 c6907qm0 = C6907qm0.a;
                    nl.h0(c6907qm0);
                    l = c4906im0.h == ww ? c4906im0.l() : null;
                    if (l != null) {
                        l.close();
                    }
                    return c6907qm0;
                }
            }
        }
        c4405gm0 = new C4405gm0(this, cs);
        Object obj2 = c4405gm0.S;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c4405gm0.U;
        if (i != 0) {
        }
        abstractC7406sm0 = (AbstractC7406sm0) obj2;
        if (abstractC7406sm0 == null) {
        }
    }

    public final void n() {
        synchronized (this.d) {
            this.e.b();
        }
    }
}
