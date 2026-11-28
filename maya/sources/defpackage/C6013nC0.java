package defpackage;

/* renamed from: nC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6013nC0 {
    public static final C6013nC0 g = new C6013nC0(0, null, 0, 0, 127);
    public final int a;
    public final Boolean b;
    public final int c;
    public final int d;
    public final Boolean e;
    public final C8298wL0 f;

    public C6013nC0(int i, Boolean bool, int i2, int i3, int i4) {
        i = (i4 & 1) != 0 ? -1 : i;
        bool = (i4 & 2) != 0 ? null : bool;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        i3 = (i4 & 8) != 0 ? -1 : i3;
        this.a = i;
        this.b = bool;
        this.c = i2;
        this.d = i3;
        this.e = null;
        this.f = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6013nC0)) {
            return false;
        }
        C6013nC0 c6013nC0 = (C6013nC0) obj;
        if (!C5763mC0.a(this.a, c6013nC0.a) || !TX2.b(this.b, c6013nC0.b) || !C6263oC0.a(this.c, c6013nC0.c) || !C2374Wv0.a(this.d, c6013nC0.d)) {
            return false;
        }
        c6013nC0.getClass();
        return TX2.b(null, null) && TX2.b(this.e, c6013nC0.e) && TX2.b(this.f, c6013nC0.f);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        Boolean bool = this.b;
        int d = IB0.d(this.d, IB0.d(this.c, (hashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 961);
        Boolean bool2 = this.e;
        int hashCode2 = (d + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        C8298wL0 c8298wL0 = this.f;
        return hashCode2 + (c8298wL0 != null ? c8298wL0.N.hashCode() : 0);
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) C5763mC0.b(this.a)) + ", autoCorrectEnabled=" + this.b + ", keyboardType=" + ((Object) C6263oC0.b(this.c)) + ", imeAction=" + ((Object) C2374Wv0.b(this.d)) + ", platformImeOptions=nullshowKeyboardOnFocus=" + this.e + ", hintLocales=" + this.f + ')';
    }
}
