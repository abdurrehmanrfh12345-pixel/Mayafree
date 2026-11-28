package defpackage;

/* renamed from: jq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5172jq0 {
    public final String a;
    public final boolean b;

    public C5172jq0(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5172jq0)) {
            return false;
        }
        C5172jq0 c5172jq0 = (C5172jq0) obj;
        return TX2.b(this.a, c5172jq0.a) && this.b == c5172jq0.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Presence(id=" + this.a + ", online=" + this.b + ")";
    }
}
