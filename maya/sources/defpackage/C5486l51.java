package defpackage;

/* renamed from: l51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5486l51 extends X03 {
    public final boolean a;

    public C5486l51(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5486l51) && this.a == ((C5486l51) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return YK1.c(new StringBuilder("Gender(feminine="), this.a, ")");
    }
}
