package defpackage;

/* loaded from: classes.dex */
public final class WI0 extends XI0 {
    public final String a;
    public final C3400cl2 b;

    public WI0(String str, C3400cl2 c3400cl2) {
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
        if (!(obj instanceof WI0)) {
            return false;
        }
        WI0 wi0 = (WI0) obj;
        if (!TX2.b(this.a, wi0.a)) {
            return false;
        }
        if (!TX2.b(this.b, wi0.b)) {
            return false;
        }
        wi0.getClass();
        return TX2.b(null, null);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        C3400cl2 c3400cl2 = this.b;
        return (hashCode + (c3400cl2 != null ? c3400cl2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return AT0.j(new StringBuilder("LinkAnnotation.Url(url="), this.a, ')');
    }
}
