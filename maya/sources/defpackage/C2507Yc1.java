package defpackage;

/* renamed from: Yc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2507Yc1 {
    public final long a;
    public final InterfaceC0439Ef0 b;
    public final InterfaceC0439Ef0 c;
    public C2332Wk2 d;
    public int e = -1;

    public C2507Yc1(long j, C3574dS1 c3574dS1, C3574dS1 c3574dS12) {
        this.a = j;
        this.b = c3574dS1;
        this.c = c3574dS12;
    }

    public final long a(WR1 wr1, boolean z) {
        C2332Wk2 c2332Wk2;
        VR1 vr1 = wr1.a;
        long j = this.a;
        if (!z || vr1.c == j) {
            VR1 vr12 = wr1.b;
            if ((!z && vr12.c != j) || c() == null || (c2332Wk2 = (C2332Wk2) this.c.a()) == null) {
                return 9205357640488583168L;
            }
            return MO2.a(c2332Wk2, BU2.l(z ? vr1.b : vr12.b, 0, b(c2332Wk2)), z, wr1.c);
        }
        return 9205357640488583168L;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized int b(C2332Wk2 c2332Wk2) {
        boolean z;
        int c;
        int i;
        try {
            if (this.d != c2332Wk2) {
                C2091Uc1 c2091Uc1 = c2332Wk2.b;
                boolean z2 = c2091Uc1.c;
                int i2 = 0;
                if (!z2 && ((int) (c2332Wk2.c & 4294967295L)) >= c2091Uc1.e) {
                    z = false;
                    if (z && !z2) {
                        c = c2091Uc1.c((int) (c2332Wk2.c & 4294967295L));
                        i = c2332Wk2.b.f - 1;
                        if (c > i) {
                            c = i;
                        }
                        while (c >= 0 && c2332Wk2.b.d(c) >= ((int) (c2332Wk2.c & 4294967295L))) {
                            c--;
                        }
                        if (c < 0) {
                            i2 = c;
                        }
                        this.e = c2332Wk2.e(i2, true);
                        this.d = c2332Wk2;
                    }
                    i2 = c2091Uc1.f - 1;
                    this.e = c2332Wk2.e(i2, true);
                    this.d = c2332Wk2;
                }
                z = true;
                if (z) {
                    c = c2091Uc1.c((int) (c2332Wk2.c & 4294967295L));
                    i = c2332Wk2.b.f - 1;
                    if (c > i) {
                    }
                    while (c >= 0) {
                        c--;
                    }
                    if (c < 0) {
                    }
                    this.e = c2332Wk2.e(i2, true);
                    this.d = c2332Wk2;
                }
                i2 = c2091Uc1.f - 1;
                this.e = c2332Wk2.e(i2, true);
                this.d = c2332Wk2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }

    public final GD0 c() {
        GD0 gd0 = (GD0) this.b.a();
        if (gd0 == null || !gd0.I()) {
            return null;
        }
        return gd0;
    }

    public final C9119zd d() {
        C2332Wk2 c2332Wk2 = (C2332Wk2) this.c.a();
        return c2332Wk2 == null ? new C9119zd(6, "", null) : c2332Wk2.a.a;
    }
}
