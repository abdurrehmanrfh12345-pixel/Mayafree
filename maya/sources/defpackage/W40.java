package defpackage;

import java.util.LinkedHashMap;

/* loaded from: classes.dex */
public final class W40 {
    public static final W40 b = new W40(new C1724Qo2(null, null, null, null, false, null, 63));
    public final C1724Qo2 a;

    public W40(C1724Qo2 c1724Qo2) {
        this.a = c1724Qo2;
    }

    public final W40 a(W40 w40) {
        C1724Qo2 c1724Qo2 = w40.a;
        J90 j90 = c1724Qo2.a;
        C1724Qo2 c1724Qo22 = this.a;
        if (j90 == null) {
            j90 = c1724Qo22.a;
        }
        J90 j902 = j90;
        Q02 q02 = c1724Qo2.b;
        if (q02 == null) {
            q02 = c1724Qo22.b;
        }
        Q02 q022 = q02;
        C4762iC c4762iC = c1724Qo2.c;
        if (c4762iC == null) {
            c4762iC = c1724Qo22.c;
        }
        C4762iC c4762iC2 = c4762iC;
        EN1 en1 = c1724Qo2.d;
        if (en1 == null) {
            en1 = c1724Qo22.d;
        }
        EN1 en12 = en1;
        LinkedHashMap linkedHashMap = new LinkedHashMap(c1724Qo22.f);
        linkedHashMap.putAll(c1724Qo2.f);
        return new W40(new C1724Qo2(j902, q022, c4762iC2, en12, false, linkedHashMap, 16));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof W40) && TX2.b(((W40) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "EnterTransition.None";
        }
        StringBuilder sb = new StringBuilder("EnterTransition: \nFade - ");
        C1724Qo2 c1724Qo2 = this.a;
        J90 j90 = c1724Qo2.a;
        sb.append(j90 != null ? j90.toString() : null);
        sb.append(",\nSlide - ");
        Q02 q02 = c1724Qo2.b;
        sb.append(q02 != null ? q02.toString() : null);
        sb.append(",\nShrink - ");
        C4762iC c4762iC = c1724Qo2.c;
        sb.append(c4762iC != null ? c4762iC.toString() : null);
        sb.append(",\nScale - ");
        EN1 en1 = c1724Qo2.d;
        sb.append(en1 != null ? en1.toString() : null);
        return sb.toString();
    }
}
