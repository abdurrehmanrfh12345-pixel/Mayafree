package defpackage;

/* renamed from: qq, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6922qq extends AbstractC7171rq {
    public final String a;

    public C6922qq(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6922qq) && TX2.b(this.a, ((C6922qq) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Text(text="), this.a, ")");
    }
}
