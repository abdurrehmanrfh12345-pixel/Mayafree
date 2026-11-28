package defpackage;

/* renamed from: Ri2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1804Ri2 extends AbstractC2220Vi2 {
    public final String a;

    public C1804Ri2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1804Ri2) && TX2.b(this.a, ((C1804Ri2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("StartFailed(why="), this.a, ")");
    }
}
