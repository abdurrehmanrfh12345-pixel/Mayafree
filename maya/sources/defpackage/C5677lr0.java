package defpackage;

/* renamed from: lr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5677lr0 {
    public final String a;
    public final float b;
    public final int c;
    public final boolean d;
    public final int e;

    public /* synthetic */ C5677lr0(String str, float f, int i, int i2) {
        this(str, f, (i2 & 4) != 0 ? 0 : i, false, null, 0);
    }

    public static C5677lr0 a(C5677lr0 c5677lr0, String str, boolean z, AbstractC6588pV abstractC6588pV, int i, int i2) {
        if ((i2 & 1) != 0) {
            str = c5677lr0.a;
        }
        String str2 = str;
        if ((i2 & 8) != 0) {
            z = c5677lr0.d;
        }
        boolean z2 = z;
        if ((i2 & 16) != 0) {
            abstractC6588pV = null;
            c5677lr0.getClass();
        }
        AbstractC6588pV abstractC6588pV2 = abstractC6588pV;
        if ((i2 & 32) != 0) {
            i = c5677lr0.e;
        }
        return new C5677lr0(str2, c5677lr0.b, c5677lr0.c, z2, abstractC6588pV2, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5677lr0)) {
            return false;
        }
        C5677lr0 c5677lr0 = (C5677lr0) obj;
        if (!TX2.b(this.a, c5677lr0.a) || Float.compare(this.b, c5677lr0.b) != 0 || this.c != c5677lr0.c || this.d != c5677lr0.d) {
            return false;
        }
        c5677lr0.getClass();
        return TX2.b(null, null) && this.e == c5677lr0.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ((AbstractC2628Zg2.h(IB0.d(this.c, AbstractC3830eU.g(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d) + 0) * 31);
    }

    public final String toString() {
        return "Decoded(text=" + this.a + ", conf=" + this.b + ", respelled=" + this.c + ", bangla=" + this.d + ", detail=" + ((Object) null) + ", repaired=" + this.e + ")";
    }

    public C5677lr0(String str, float f, int i, boolean z, AbstractC6588pV abstractC6588pV, int i2) {
        this.a = str;
        this.b = f;
        this.c = i;
        this.d = z;
        this.e = i2;
    }
}
