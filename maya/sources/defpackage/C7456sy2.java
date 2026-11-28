package defpackage;

/* renamed from: sy2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7456sy2 {
    public final boolean a;
    public final boolean b;

    public C7456sy2(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7456sy2)) {
            return false;
        }
        C7456sy2 c7456sy2 = (C7456sy2) obj;
        return this.a == c7456sy2.a && this.b == c7456sy2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Change(voice=" + this.a + ", sight=" + this.b + ")";
    }
}
