package defpackage;

/* renamed from: lK0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5545lK0 extends AbstractC6545pK0 {
    public final String a;

    public C5545lK0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5545lK0) && TX2.b(this.a, ((C5545lK0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Blocked(why="), this.a, ")");
    }
}
