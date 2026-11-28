package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: Qo2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1724Qo2 {
    public final J90 a;
    public final Q02 b;
    public final C4762iC c;
    public final EN1 d;
    public final boolean e;
    public final Map f;

    public C1724Qo2(J90 j90, Q02 q02, C4762iC c4762iC, EN1 en1, boolean z, Map map) {
        this.a = j90;
        this.b = q02;
        this.c = c4762iC;
        this.d = en1;
        this.e = z;
        this.f = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1724Qo2)) {
            return false;
        }
        C1724Qo2 c1724Qo2 = (C1724Qo2) obj;
        return TX2.b(this.a, c1724Qo2.a) && TX2.b(this.b, c1724Qo2.b) && TX2.b(this.c, c1724Qo2.c) && TX2.b(this.d, c1724Qo2.d) && this.e == c1724Qo2.e && TX2.b(this.f, c1724Qo2.f);
    }

    public final int hashCode() {
        J90 j90 = this.a;
        int hashCode = (j90 == null ? 0 : j90.hashCode()) * 31;
        Q02 q02 = this.b;
        int hashCode2 = (hashCode + (q02 == null ? 0 : q02.hashCode())) * 31;
        C4762iC c4762iC = this.c;
        int hashCode3 = (hashCode2 + (c4762iC == null ? 0 : c4762iC.hashCode())) * 31;
        EN1 en1 = this.d;
        return this.f.hashCode() + AbstractC2628Zg2.h((hashCode3 + (en1 != null ? en1.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", hold=" + this.e + ", effectsMap=" + this.f + ')';
    }

    public /* synthetic */ C1724Qo2(J90 j90, Q02 q02, C4762iC c4762iC, EN1 en1, boolean z, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : j90, (i & 2) != 0 ? null : q02, (i & 4) != 0 ? null : c4762iC, (i & 8) == 0 ? en1 : null, (i & 16) != 0 ? false : z, (i & 32) != 0 ? I30.N : linkedHashMap);
    }
}
