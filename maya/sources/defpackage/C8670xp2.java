package defpackage;

/* renamed from: xp2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8670xp2 {
    public final boolean a;
    public final String b;

    public C8670xp2(boolean z, String str) {
        this.a = z;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8670xp2)) {
            return false;
        }
        C8670xp2 c8670xp2 = (C8670xp2) obj;
        return this.a == c8670xp2.a && TX2.b(this.b, c8670xp2.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Turn(fromMaya=" + this.a + ", text=" + this.b + ")";
    }
}
