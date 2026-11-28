package defpackage;

/* renamed from: a82, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2743a82 {
    public final float a;
    public final float b;
    public final boolean c;

    public C2743a82(float f, float f2, boolean z) {
        this.a = f;
        this.b = f2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2743a82)) {
            return false;
        }
        C2743a82 c2743a82 = (C2743a82) obj;
        return Float.compare(this.a, c2743a82.a) == 0 && Float.compare(this.b, c2743a82.b) == 0 && this.c == c2743a82.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Verdict(voicedSeconds=");
        sb.append(this.a);
        sb.append(", voicedFraction=");
        sb.append(this.b);
        sb.append(", modelUsed=");
        return YK1.c(sb, this.c, ")");
    }
}
