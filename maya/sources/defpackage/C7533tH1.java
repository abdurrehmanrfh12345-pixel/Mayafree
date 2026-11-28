package defpackage;

/* renamed from: tH1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7533tH1 {
    public final String a;
    public final long b;

    public C7533tH1(long j, String str) {
        this.a = str;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7533tH1)) {
            return false;
        }
        C7533tH1 c7533tH1 = (C7533tH1) obj;
        return TX2.b(this.a, c7533tH1.a) && this.b == c7533tH1.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Stamped(text=");
        sb.append(this.a);
        sb.append(", eventAt=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
