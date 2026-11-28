package defpackage;

/* renamed from: zG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9030zG2 extends AG2 {
    public final String a;

    public C9030zG2(String str) {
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
        if (obj instanceof C9030zG2) {
            return TX2.b(this.a, ((C9030zG2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        return W61.N.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "Playing(title=" + this.a + ", ad=" + W61.N + ")";
    }
}
