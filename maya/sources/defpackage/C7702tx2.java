package defpackage;

/* renamed from: tx2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7702tx2 {
    public final long a;
    public final long b;

    public C7702tx2(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7702tx2)) {
            return false;
        }
        C7702tx2 c7702tx2 = (C7702tx2) obj;
        return this.a == c7702tx2.a && this.b == c7702tx2.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VoiceLag(ttsMs=");
        sb.append(this.a);
        sb.append(", fromTextMs=");
        return AbstractC5894mj.h(this.b, ")", sb);
    }
}
