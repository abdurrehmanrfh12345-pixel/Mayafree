package defpackage;

import java.util.List;

/* renamed from: sm2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7408sm2 {
    public final List a;
    public final boolean b;

    public C7408sm2(List list, boolean z) {
        this.a = list;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7408sm2)) {
            return false;
        }
        C7408sm2 c7408sm2 = (C7408sm2) obj;
        return TX2.b(this.a, c7408sm2.a) && this.b == c7408sm2.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Match(hits=" + this.a + ", approximate=" + this.b + ")";
    }
}
