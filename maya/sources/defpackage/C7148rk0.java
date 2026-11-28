package defpackage;

/* renamed from: rk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7148rk0 extends AbstractC7648tk0 {
    public final String a;

    public C7148rk0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7148rk0) && TX2.b(this.a, ((C7148rk0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Error(message="), this.a, ")");
    }
}
