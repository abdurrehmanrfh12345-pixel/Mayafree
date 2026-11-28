package defpackage;

/* loaded from: classes.dex */
public final class T70 {
    public final String a;

    public T70(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof T70) && TX2.b(this.a, ((T70) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Delete(personId="), this.a, ")");
    }
}
