package defpackage;

/* renamed from: Ri0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1802Ri0 extends HS2 {
    public final String a;

    public C1802Ri0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1802Ri0) && TX2.b(this.a, ((C1802Ri0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("At(sha="), this.a, ")");
    }
}
