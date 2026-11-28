package androidx.compose.foundation.layout;

import defpackage.C7363sb1;
import defpackage.InterfaceC0216Cb1;
import defpackage.InterfaceC6426or;
import defpackage.JQ;
import defpackage.PW;
import defpackage.TX2;

/* loaded from: classes.dex */
public final class c implements InterfaceC6426or {
    public final PW a;
    public final long b;

    public c(long j, PW pw) {
        this.a = pw;
        this.b = j;
    }

    @Override // defpackage.InterfaceC6426or
    public final InterfaceC0216Cb1 a() {
        return new BoxChildDataElement(C7363sb1.S, true);
    }

    public final float b() {
        long j = this.b;
        if (!JQ.d(j)) {
            return Float.POSITIVE_INFINITY;
        }
        return this.a.y0(JQ.h(j));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return TX2.b(this.a, cVar.a) && JQ.c(this.b, cVar.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.a + ", constraints=" + ((Object) JQ.l(this.b)) + ')';
    }
}
