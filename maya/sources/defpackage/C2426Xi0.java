package defpackage;

/* renamed from: Xi0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2426Xi0 extends JS2 {
    public final String b;

    public C2426Xi0(String str) {
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2426Xi0) && TX2.b(this.b, ((C2426Xi0) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("UpToDate(sha="), this.b, ")");
    }
}
