package defpackage;

import java.util.Map;

/* renamed from: xq0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8672xq0 implements InterfaceC8922yq0 {
    public final String a;
    public final Map b;

    public C8672xq0(String str, Map map) {
        this.a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8672xq0)) {
            return false;
        }
        C8672xq0 c8672xq0 = (C8672xq0) obj;
        return TX2.b(this.a, c8672xq0.a) && TX2.b(this.b, c8672xq0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Ok(state=" + this.a + ", all=" + this.b + ")";
    }
}
