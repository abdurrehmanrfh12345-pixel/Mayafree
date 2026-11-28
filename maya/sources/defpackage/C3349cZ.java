package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: cZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3349cZ extends AbstractC6104nZ {
    public final String c;
    public final List d;

    public C3349cZ(String str, ArrayList arrayList) {
        super(false, "ambiguous");
        this.c = str;
        this.d = arrayList;
    }

    @Override // defpackage.AbstractC6104nZ
    public final String a() {
        return AT0.i("'", AbstractC1564Pa2.s0(this.c).toString(), "' se ek se zyada document milte hain: ", C8356wZ2.k(this.d), ". Boss se poochho kaunsa badalna hai, phir wahi naam dekar dobara bulao. Kuch nahi badla.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3349cZ)) {
            return false;
        }
        C3349cZ c3349cZ = (C3349cZ) obj;
        return TX2.b(this.c, c3349cZ.c) && TX2.b(this.d, c3349cZ.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "Ambiguous(query=" + this.c + ", candidates=" + this.d + ")";
    }
}
