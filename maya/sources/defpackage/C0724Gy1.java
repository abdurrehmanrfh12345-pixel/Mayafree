package defpackage;

/* renamed from: Gy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0724Gy1 extends MS2 {
    public final C5756mA1 b;

    public C0724Gy1(C5756mA1 c5756mA1) {
        this.b = c5756mA1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0724Gy1) && TX2.b(this.b, ((C0724Gy1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "FriendRequestIn(from=" + this.b + ")";
    }
}
