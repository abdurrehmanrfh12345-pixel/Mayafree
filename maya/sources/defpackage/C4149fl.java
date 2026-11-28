package defpackage;

/* renamed from: fl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4149fl {
    public final Object a;
    public final EnumC7763uC1 b;

    public C4149fl(Object obj, EnumC7763uC1 enumC7763uC1) {
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.a = obj;
        this.b = enumC7763uC1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4149fl)) {
            return false;
        }
        C4149fl c4149fl = (C4149fl) obj;
        c4149fl.getClass();
        return this.a.equals(c4149fl.a) && this.b.equals(c4149fl.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ (((1000003 * 1000003) ^ this.a.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Event{code=null, payload=" + this.a + ", priority=" + this.b + "}";
    }
}
