package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.List;

/* renamed from: Wc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2299Wc1 {
    public C9119zd a;
    public C6655pl2 b;
    public InterfaceC0119Bd0 c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public List h;
    public W91 i;
    public PW k;
    public C6484p5 l;
    public HD0 m;
    public C2332Wk2 n;
    public long j = AbstractC4700hx0.a;
    public int o = -1;
    public int p = -1;

    public C2299Wc1(C9119zd c9119zd, C6655pl2 c6655pl2, InterfaceC0119Bd0 interfaceC0119Bd0, int i, boolean z, int i2, int i3, List list) {
        this.a = c9119zd;
        this.b = c6655pl2;
        this.c = interfaceC0119Bd0;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
        this.h = list;
    }

    public final int a(int i, HD0 hd0) {
        int i2 = this.o;
        int i3 = this.p;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        int a = AbstractC5297kK2.a(b(I03.a(0, i, 0, Reader.READ_DONE), hd0).e);
        this.o = i;
        this.p = a;
        return a;
    }

    public final C2091Uc1 b(long j, HD0 hd0) {
        C6484p5 d = d(hd0);
        long c = SY2.c(d.c(), this.d, j, this.e);
        boolean z = this.e;
        int i = this.d;
        int i2 = this.f;
        int i3 = 1;
        if (z || !EO2.a(i, 2)) {
            if (i2 < 1) {
                i2 = 1;
            }
            i3 = i2;
        }
        return new C2091Uc1(d, c, i3, EO2.a(this.d, 2));
    }

    public final void c(PW pw) {
        long j;
        PW pw2 = this.k;
        if (pw != null) {
            int i = AbstractC4700hx0.b;
            j = AbstractC4700hx0.a(pw.a(), pw.n());
        } else {
            j = AbstractC4700hx0.a;
        }
        if (pw2 == null) {
            this.k = pw;
            this.j = j;
        } else if (pw == null || this.j != j) {
            this.k = pw;
            this.j = j;
            this.l = null;
            this.n = null;
            this.p = -1;
            this.o = -1;
        }
    }

    public final C6484p5 d(HD0 hd0) {
        C6484p5 c6484p5 = this.l;
        if (c6484p5 == null || hd0 != this.m || c6484p5.b()) {
            this.m = hd0;
            C9119zd c9119zd = this.a;
            C6655pl2 i = SO2.i(this.b, hd0);
            PW pw = this.k;
            InterfaceC0119Bd0 interfaceC0119Bd0 = this.c;
            List list = this.h;
            if (list == null) {
                list = H30.N;
            }
            c6484p5 = new C6484p5(c9119zd, i, list, pw, interfaceC0119Bd0);
        }
        this.l = c6484p5;
        return c6484p5;
    }

    public final C2332Wk2 e(HD0 hd0, long j, C2091Uc1 c2091Uc1) {
        float min = Math.min(c2091Uc1.a.c(), c2091Uc1.d);
        C9119zd c9119zd = this.a;
        C6655pl2 c6655pl2 = this.b;
        List list = this.h;
        if (list == null) {
            list = H30.N;
        }
        return new C2332Wk2(new C2228Vk2(c9119zd, c6655pl2, list, this.f, this.e, this.d, this.k, hd0, this.c, j), c2091Uc1, I03.f(j, OX2.a(AbstractC5297kK2.a(min), AbstractC5297kK2.a(c2091Uc1.e))));
    }
}
