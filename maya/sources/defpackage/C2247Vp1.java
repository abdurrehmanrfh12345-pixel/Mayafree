package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* renamed from: Vp1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2247Vp1 {
    public String a;
    public C6655pl2 b;
    public InterfaceC0119Bd0 c;
    public int d;
    public boolean e;
    public int f;
    public int g;
    public PW i;
    public C0006Ab j;
    public boolean k;
    public W91 m;
    public InterfaceC2143Up1 n;
    public HD0 o;
    public long h = AbstractC4700hx0.a;
    public long l = OX2.a(0, 0);
    public long p = I03.j(0, 0, 0, 0);
    public int q = -1;
    public int r = -1;

    public C2247Vp1(String str, C6655pl2 c6655pl2, InterfaceC0119Bd0 interfaceC0119Bd0, int i, boolean z, int i2, int i3) {
        this.a = str;
        this.b = c6655pl2;
        this.c = interfaceC0119Bd0;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = i3;
    }

    public final int a(int i, HD0 hd0) {
        int i2 = this.q;
        int i3 = this.r;
        if (i == i2 && i2 != -1) {
            return i3;
        }
        int a = AbstractC5297kK2.a(b(I03.a(0, i, 0, Reader.READ_DONE), hd0).b());
        this.q = i;
        this.r = a;
        return a;
    }

    public final C0006Ab b(long j, HD0 hd0) {
        int i;
        InterfaceC2143Up1 d = d(hd0);
        long c = SY2.c(d.c(), this.d, j, this.e);
        boolean z = this.e;
        int i2 = this.d;
        int i3 = this.f;
        if (z || !EO2.a(i2, 2)) {
            if (i3 < 1) {
                i3 = 1;
            }
            i = i3;
        } else {
            i = 1;
        }
        return new C0006Ab((C0422Eb) d, i, EO2.a(this.d, 2), c);
    }

    public final void c(PW pw) {
        long j;
        PW pw2 = this.i;
        if (pw != null) {
            int i = AbstractC4700hx0.b;
            j = AbstractC4700hx0.a(pw.a(), pw.n());
        } else {
            j = AbstractC4700hx0.a;
        }
        if (pw2 == null) {
            this.i = pw;
            this.h = j;
            return;
        }
        if (pw == null || this.h != j) {
            this.i = pw;
            this.h = j;
            this.j = null;
            this.n = null;
            this.o = null;
            this.q = -1;
            this.r = -1;
            this.p = I03.j(0, 0, 0, 0);
            this.l = OX2.a(0, 0);
            this.k = false;
        }
    }

    public final InterfaceC2143Up1 d(HD0 hd0) {
        InterfaceC2143Up1 interfaceC2143Up1 = this.n;
        if (interfaceC2143Up1 == null || hd0 != this.o || interfaceC2143Up1.b()) {
            this.o = hd0;
            String str = this.a;
            C6655pl2 i = SO2.i(this.b, hd0);
            PW pw = this.i;
            InterfaceC0119Bd0 interfaceC0119Bd0 = this.c;
            H30 h30 = H30.N;
            interfaceC2143Up1 = new C0422Eb(str, i, h30, h30, interfaceC0119Bd0, pw);
        }
        this.n = interfaceC2143Up1;
        return interfaceC2143Up1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphLayoutCache(paragraph=");
        sb.append(this.j != null ? "<paragraph>" : "null");
        sb.append(", lastDensity=");
        long j = this.h;
        int i = AbstractC4700hx0.b;
        sb.append((Object) ("InlineDensity(density=" + Float.intBitsToFloat((int) (j >> 32)) + ", fontScale=" + Float.intBitsToFloat((int) (j & 4294967295L)) + ')'));
        sb.append(')');
        return sb.toString();
    }
}
