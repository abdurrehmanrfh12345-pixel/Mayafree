package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class OO0 {
    public final List a;

    public OO0(ArrayList arrayList) {
        this.a = arrayList;
    }

    public final int a(int i) {
        int i2;
        NO0 no0 = (NO0) SK.N(i, this.a);
        if (no0 == null || (i2 = no0.a) == 0) {
            return 3;
        }
        return i2;
    }

    public final String b(int i) {
        int C = AbstractC8195vw.C(a(i));
        if (C == 0) {
            return "Boss ki";
        }
        if (C == 1) {
            return "tumhari";
        }
        if (C != 2) {
            throw new RuntimeException();
        }
        NO0 no0 = (NO0) SK.N(i, this.a);
        String str = no0 != null ? no0.b : null;
        if (str == null) {
            str = "";
        }
        return AbstractC6717q03.e(str).concat(" ki");
    }

    public final String c(int i) {
        int C = AbstractC8195vw.C(a(i));
        if (C == 0) {
            return "Boss";
        }
        if (C == 1) {
            return "tum";
        }
        if (C != 2) {
            throw new RuntimeException();
        }
        NO0 no0 = (NO0) SK.N(i, this.a);
        String str = no0 != null ? no0.b : null;
        if (str == null) {
            str = "";
        }
        return AbstractC6717q03.e(str);
    }
}
