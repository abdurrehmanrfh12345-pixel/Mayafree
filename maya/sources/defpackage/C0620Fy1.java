package defpackage;

/* renamed from: Fy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0620Fy1 extends MS2 {
    public final String b;

    public C0620Fy1(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0620Fy1) && TX2.b(this.b, ((C0620Fy1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("FriendRemoved(id="), this.b, ")");
    }
}
