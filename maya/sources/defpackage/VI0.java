package defpackage;

/* loaded from: classes.dex */
public final class VI0 extends XI0 {
    public final String a;
    public final C3400cl2 b;

    public VI0(String str, C3400cl2 c3400cl2) {
        this.a = str;
        this.b = c3400cl2;
    }

    @Override // defpackage.XI0
    public final C3400cl2 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VI0)) {
            return false;
        }
        VI0 vi0 = (VI0) obj;
        if (!TX2.b(this.a, vi0.a)) {
            return false;
        }
        if (!TX2.b(this.b, vi0.b)) {
            return false;
        }
        vi0.getClass();
        return TX2.b(null, null);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        C3400cl2 c3400cl2 = this.b;
        return (hashCode + (c3400cl2 != null ? c3400cl2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return AT0.j(new StringBuilder("LinkAnnotation.Clickable(tag="), this.a, ')');
    }
}
