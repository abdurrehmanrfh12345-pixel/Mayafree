package defpackage;

/* renamed from: yV2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8840yV2 {
    public final String a = "vision-common";
    public final boolean b = true;
    public final int c = 1;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C8840yV2) {
            C8840yV2 c8840yV2 = (C8840yV2) obj;
            if (this.a.equals(c8840yV2.a) && this.b == c8840yV2.b && this.c == c8840yV2.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ (true != this.b ? 1237 : 1231)) * 1000003) ^ this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MLKitLoggingOptions{libraryName=");
        sb.append(this.a);
        sb.append(", enableFirelog=");
        sb.append(this.b);
        sb.append(", firelogEventType=");
        return AbstractC5894mj.m(sb, this.c, "}");
    }
}
