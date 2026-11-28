package defpackage;

/* renamed from: lM1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5554lM1 {
    public final float a;
    public final float b;
    public final long c;
    public final int d;

    public C5554lM1(float f, float f2, int i, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5554lM1) {
            C5554lM1 c5554lM1 = (C5554lM1) obj;
            if (c5554lM1.a == this.a && c5554lM1.b == this.b && c5554lM1.c == this.c && c5554lM1.d == this.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + YK1.b(this.c, AbstractC3830eU.g(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RotaryScrollEvent(verticalScrollPixels=");
        sb.append(this.a);
        sb.append(",horizontalScrollPixels=");
        sb.append(this.b);
        sb.append(",uptimeMillis=");
        sb.append(this.c);
        sb.append(",deviceId=");
        return AbstractC5894mj.l(sb, this.d, ')');
    }
}
