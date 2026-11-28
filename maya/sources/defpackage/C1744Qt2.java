package defpackage;

/* renamed from: Qt2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1744Qt2 {
    public final String a;

    public C1744Qt2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1744Qt2) {
            return TX2.b(this.a, ((C1744Qt2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AT0.j(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.a, ')');
    }
}
