package defpackage;

/* renamed from: Td2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1992Td2 extends AbstractC2871ae2 {
    public final boolean a;

    public C1992Td2(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1992Td2) && this.a == ((C1992Td2) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return YK1.c(new StringBuilder("Already(fromScreen="), this.a, ")");
    }
}
