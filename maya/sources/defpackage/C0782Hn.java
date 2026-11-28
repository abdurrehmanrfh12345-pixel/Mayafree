package defpackage;

/* renamed from: Hn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0782Hn extends AbstractC0886In {
    public final C0990Jn a;

    public C0782Hn(C0990Jn c0990Jn) {
        this.a = c0990Jn;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0782Hn) && TX2.b(this.a, ((C0782Hn) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(summary=" + this.a + ")";
    }
}
