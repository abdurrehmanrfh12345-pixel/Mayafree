package defpackage;

/* renamed from: df2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3627df2 {
    public final float a;
    public final float b;
    public final float c;

    public C3627df2(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3627df2)) {
            return false;
        }
        C3627df2 c3627df2 = (C3627df2) obj;
        return LZ.a(this.a, c3627df2.a) && LZ.a(this.b, c3627df2.b) && LZ.a(this.c, c3627df2.c);
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TabPosition(left=");
        float f = this.a;
        sb.append((Object) LZ.b(f));
        sb.append(", right=");
        float f2 = this.b;
        sb.append((Object) LZ.b(f + f2));
        sb.append(", width=");
        sb.append((Object) LZ.b(f2));
        sb.append(", contentWidth=");
        sb.append((Object) LZ.b(this.c));
        sb.append(')');
        return sb.toString();
    }
}
