package defpackage;

import java.util.ArrayList;
import java.util.List;

/* renamed from: iZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4854iZ extends AbstractC6104nZ {
    public final String c;
    public final List d;

    public C4854iZ(String str, ArrayList arrayList) {
        super(false, "not_found");
        this.c = str;
        this.d = arrayList;
    }

    @Override // defpackage.AbstractC6104nZ
    public final String a() {
        return AT0.i("'", AbstractC1564Pa2.s0(this.c).toString(), "' se koi document nahi mila. Mere banaye documents ye hain: ", C8356wZ2.k(this.d), ". Boss se poochho inme se kaunsa badalna hai. Kuch nahi badla.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4854iZ)) {
            return false;
        }
        C4854iZ c4854iZ = (C4854iZ) obj;
        return TX2.b(this.c, c4854iZ.c) && TX2.b(this.d, c4854iZ.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + (this.c.hashCode() * 31);
    }

    public final String toString() {
        return "NotFound(query=" + this.c + ", existing=" + this.d + ")";
    }
}
