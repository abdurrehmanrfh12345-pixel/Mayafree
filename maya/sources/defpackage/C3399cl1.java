package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: cl1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3399cl1 implements InterfaceC4653hl1 {
    public final C0920Iv1 a;
    public final List b;

    public C3399cl1(C0920Iv1 c0920Iv1, ArrayList arrayList) {
        this.a = c0920Iv1;
        this.b = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3399cl1)) {
            return false;
        }
        C3399cl1 c3399cl1 = (C3399cl1) obj;
        return TX2.b(this.a, c3399cl1.a) && TX2.b(this.b, c3399cl1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Incomplete(bundle=" + this.a + ", missing=" + this.b + ")";
    }
}
