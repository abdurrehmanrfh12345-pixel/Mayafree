package defpackage;

/* renamed from: Xv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2478Xv0 {
    public static final C2478Xv0 g = new C2478Xv0(false, 0, true, 1, 1, C8298wL0.P);
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;
    public final C8298wL0 f;

    public C2478Xv0(boolean z, int i, boolean z2, int i2, int i3, C8298wL0 c8298wL0) {
        this.a = z;
        this.b = i;
        this.c = z2;
        this.d = i2;
        this.e = i3;
        this.f = c8298wL0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2478Xv0)) {
            return false;
        }
        C2478Xv0 c2478Xv0 = (C2478Xv0) obj;
        if (this.a != c2478Xv0.a || !C5763mC0.a(this.b, c2478Xv0.b) || this.c != c2478Xv0.c || !C6263oC0.a(this.d, c2478Xv0.d) || !C2374Wv0.a(this.e, c2478Xv0.e)) {
            return false;
        }
        c2478Xv0.getClass();
        return TX2.b(null, null) && TX2.b(this.f, c2478Xv0.f);
    }

    public final int hashCode() {
        return this.f.N.hashCode() + IB0.d(this.e, IB0.d(this.d, AbstractC2628Zg2.h(IB0.d(this.b, Boolean.hashCode(this.a) * 31, 31), 31, this.c), 31), 961);
    }

    public final String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + ((Object) C5763mC0.b(this.b)) + ", autoCorrect=" + this.c + ", keyboardType=" + ((Object) C6263oC0.b(this.d)) + ", imeAction=" + ((Object) C2374Wv0.b(this.e)) + ", platformImeOptions=null, hintLocales=" + this.f + ')';
    }
}
