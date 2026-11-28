package defpackage;

/* renamed from: a51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2730a51 extends U03 {
    public final boolean b;

    public C2730a51(boolean z) {
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2730a51) && this.b == ((C2730a51) obj).b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return YK1.c(new StringBuilder("StricterOnly(stricter="), this.b, ")");
    }
}
