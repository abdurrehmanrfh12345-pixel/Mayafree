package defpackage;

/* renamed from: xG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8530xG2 extends AG2 {
    public final String a;

    public C8530xG2(String str) {
        this.a = str;
    }

    @Override // defpackage.AG2
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8530xG2) && TX2.b(this.a, ((C8530xG2) obj).a);
    }

    public final int hashCode() {
        String str = this.a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("AdShowing(title="), this.a, ")");
    }
}
