package defpackage;

/* renamed from: hg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4631hg extends AbstractC5632lg {
    public final String a;

    public C4631hg(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4631hg) && TX2.b(this.a, ((C4631hg) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Arrived(via="), this.a, ")");
    }
}
