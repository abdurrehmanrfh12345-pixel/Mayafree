package defpackage;

/* renamed from: jL, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC5047jL {
    public final String a;
    public final long b;
    public final int c;

    public AbstractC5047jL(long j, int i, String str) {
        this.a = str;
        this.b = j;
        this.c = i;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i < -1 || i > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float a(int i);

    public abstract float b(int i);

    public boolean c() {
        return false;
    }

    public abstract long d(float f, float f2, float f3);

    public abstract float e(float f, float f2, float f3);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC5047jL abstractC5047jL = (AbstractC5047jL) obj;
        if (this.c == abstractC5047jL.c && TX2.b(this.a, abstractC5047jL.a)) {
            return AbstractC4045fL.a(this.b, abstractC5047jL.b);
        }
        return false;
    }

    public abstract long f(float f, float f2, float f3, float f4, AbstractC5047jL abstractC5047jL);

    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        int i = AbstractC4045fL.e;
        return YK1.b(this.b, hashCode, 31) + this.c;
    }

    public final String toString() {
        return this.a + " (id=" + this.c + ", model=" + ((Object) AbstractC4045fL.b(this.b)) + ')';
    }
}
