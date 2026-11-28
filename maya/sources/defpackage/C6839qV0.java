package defpackage;

/* renamed from: qV0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6839qV0 extends AbstractC7338sV0 {
    public final String a;

    public C6839qV0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6839qV0) && TX2.b(this.a, ((C6839qV0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Confirm(button="), this.a, ")");
    }
}
