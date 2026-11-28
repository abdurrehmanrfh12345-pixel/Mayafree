package defpackage;

/* loaded from: classes.dex */
public final class FL {
    public final boolean a;
    public final long b = 1500;
    public final long c = 4000;
    public final boolean d = false;
    public long e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;

    public FL(boolean z) {
        this.a = z;
    }

    public final C8909yn a(int i, boolean z, String str, long j, C6414oo c6414oo) {
        int i2;
        boolean z2 = this.g;
        boolean z3 = this.d;
        if (z2 && !this.j && this.a && i == this.f && i != 0) {
            this.j = true;
            i2 = (z || z3) ? 2 : 3;
        } else {
            i2 = 1;
        }
        if (i2 == 1) {
            return new C8909yn(i2, (C9159zn) null, false, "");
        }
        if (!z && z3 && c6414oo.c == 0) {
            float f = c6414oo.b;
            if (!Float.isNaN(f) && f <= 0.05f && c6414oo.a >= 900) {
                return new C8909yn(3, (C9159zn) null, false, "noise");
            }
        }
        if (!z) {
            return new C8909yn(i2, (C9159zn) null, false, i2 == 2 ? "words_unclear" : "no_words");
        }
        C9159zn a = AbstractC0054An.a(str);
        int i3 = a.a;
        return (i3 != 5 || z3) ? (i3 != 1 || j < 1500) ? new C8909yn(2, a, false, "words") : new C8909yn(3, a, true, "backchannel") : new C8909yn(3, a, false, "no_words");
    }
}
