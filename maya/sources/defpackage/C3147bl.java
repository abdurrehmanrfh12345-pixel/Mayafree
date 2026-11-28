package defpackage;

/* renamed from: bl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3147bl {
    public final int a;
    public final int b;
    public final C2165Uv c;

    public C3147bl(int i, int i2, C2165Uv c2165Uv) {
        this.a = i;
        this.b = i2;
        this.c = c2165Uv;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3147bl)) {
            return false;
        }
        C3147bl c3147bl = (C3147bl) obj;
        return this.a == c3147bl.a && this.b == c3147bl.b && this.c.equals(c3147bl.c);
    }

    public final int hashCode() {
        return ((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode();
    }

    public final String toString() {
        return "PendingSnapshot{jpegQuality=" + this.a + ", rotationDegrees=" + this.b + ", completer=" + this.c + "}";
    }
}
