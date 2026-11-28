package defpackage;

import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class C20 {
    public final /* synthetic */ int a = 1;
    public int b;
    public int c;
    public int d;
    public int e;
    public final Object f;

    public C20(C9119zd c9119zd, long j) {
        String str = c9119zd.N;
        C7866uc0 c7866uc0 = new C7866uc0(1);
        c7866uc0.d = str;
        c7866uc0.b = -1;
        c7866uc0.c = -1;
        this.f = c7866uc0;
        this.b = C4904il2.e(j);
        this.c = C4904il2.d(j);
        this.d = -1;
        this.e = -1;
        int e = C4904il2.e(j);
        int d = C4904il2.d(j);
        String str2 = c9119zd.N;
        if (e >= 0 && e <= str2.length()) {
            if (d < 0 || d > str2.length()) {
                StringBuilder h = AbstractC1815Rl1.h("end (", d, ") offset is outside of text region ");
                h.append(str2.length());
                throw new IndexOutOfBoundsException(h.toString());
            }
            if (e > d) {
                throw new IllegalArgumentException(AbstractC3637di0.k(e, d, "Do not set reversed range: ", " > "));
            }
            return;
        }
        StringBuilder h2 = AbstractC1815Rl1.h("start (", e, ") offset is outside of text region ");
        h2.append(str2.length());
        throw new IndexOutOfBoundsException(h2.toString());
    }

    public void a(int i, int i2) {
        long a = JO2.a(i, i2);
        ((C7866uc0) this.f).l(i, "", i2);
        long c = SN2.c(JO2.a(this.b, this.c), a);
        h(C4904il2.e(c));
        g(C4904il2.d(c));
        int i3 = this.d;
        if (i3 != -1) {
            long c2 = SN2.c(JO2.a(i3, this.e), a);
            if (C4904il2.b(c2)) {
                this.d = -1;
                this.e = -1;
            } else {
                this.d = C4904il2.e(c2);
                this.e = C4904il2.d(c2);
            }
        }
    }

    public char b(int i) {
        C7866uc0 c7866uc0 = (C7866uc0) this.f;
        NK nk = (NK) c7866uc0.e;
        if (nk != null && i >= c7866uc0.b) {
            int a = nk.b - nk.a();
            int i2 = c7866uc0.b;
            if (i >= a + i2) {
                return ((String) c7866uc0.d).charAt(i - ((a - c7866uc0.c) + i2));
            }
            int i3 = i - i2;
            int i4 = nk.c;
            return i3 < i4 ? ((char[]) nk.e)[i3] : ((char[]) nk.e)[(i3 - i4) + nk.d];
        }
        return ((String) c7866uc0.d).charAt(i);
    }

    public C4904il2 c() {
        int i = this.d;
        if (i != -1) {
            return new C4904il2(JO2.a(i, this.e));
        }
        return null;
    }

    public void d(int i, String str, int i2) {
        C7866uc0 c7866uc0 = (C7866uc0) this.f;
        if (i < 0 || i > c7866uc0.e()) {
            StringBuilder h = AbstractC1815Rl1.h("start (", i, ") offset is outside of text region ");
            h.append(c7866uc0.e());
            throw new IndexOutOfBoundsException(h.toString());
        }
        if (i2 < 0 || i2 > c7866uc0.e()) {
            StringBuilder h2 = AbstractC1815Rl1.h("end (", i2, ") offset is outside of text region ");
            h2.append(c7866uc0.e());
            throw new IndexOutOfBoundsException(h2.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC3637di0.k(i, i2, "Do not set reversed range: ", " > "));
        }
        c7866uc0.l(i, str, i2);
        h(str.length() + i);
        g(str.length() + i);
        this.d = -1;
        this.e = -1;
    }

    public void e(int i, int i2) {
        C7866uc0 c7866uc0 = (C7866uc0) this.f;
        if (i < 0 || i > c7866uc0.e()) {
            StringBuilder h = AbstractC1815Rl1.h("start (", i, ") offset is outside of text region ");
            h.append(c7866uc0.e());
            throw new IndexOutOfBoundsException(h.toString());
        }
        if (i2 < 0 || i2 > c7866uc0.e()) {
            StringBuilder h2 = AbstractC1815Rl1.h("end (", i2, ") offset is outside of text region ");
            h2.append(c7866uc0.e());
            throw new IndexOutOfBoundsException(h2.toString());
        }
        if (i >= i2) {
            throw new IllegalArgumentException(AbstractC3637di0.k(i, i2, "Do not set reversed or empty range: ", " > "));
        }
        this.d = i;
        this.e = i2;
    }

    public void f(int i, int i2) {
        C7866uc0 c7866uc0 = (C7866uc0) this.f;
        if (i < 0 || i > c7866uc0.e()) {
            StringBuilder h = AbstractC1815Rl1.h("start (", i, ") offset is outside of text region ");
            h.append(c7866uc0.e());
            throw new IndexOutOfBoundsException(h.toString());
        }
        if (i2 < 0 || i2 > c7866uc0.e()) {
            StringBuilder h2 = AbstractC1815Rl1.h("end (", i2, ") offset is outside of text region ");
            h2.append(c7866uc0.e());
            throw new IndexOutOfBoundsException(h2.toString());
        }
        if (i > i2) {
            throw new IllegalArgumentException(AbstractC3637di0.k(i, i2, "Do not set reversed range: ", " > "));
        }
        h(i);
        g(i2);
    }

    public void g(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("Cannot set selectionEnd to a negative value: ", i).toString());
        }
        this.c = i;
    }

    public void h(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(AbstractC4244g8.j("Cannot set selectionStart to a negative value: ", i).toString());
        }
        this.b = i;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return ((C7866uc0) this.f).toString();
            default:
                return super.toString();
        }
    }

    public C20(LinkedHashSet linkedHashSet, int i, int i2, int i3, int i4) {
        this.f = linkedHashSet;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }
}
