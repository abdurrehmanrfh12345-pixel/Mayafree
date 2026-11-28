package defpackage;

/* renamed from: gC0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4261gC0 extends AbstractC4763iC0 {
    public final String a;

    public C4261gC0(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4261gC0) && TX2.b(this.a, ((C4261gC0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Ok(key="), this.a, ")");
    }
}
