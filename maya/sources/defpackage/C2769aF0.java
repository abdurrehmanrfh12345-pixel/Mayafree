package defpackage;

import androidx.compose.foundation.lazy.layout.a;
import java.util.ArrayList;

/* renamed from: aF0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2769aF0 extends AbstractC0112Bb1 implements Z00 {
    public a a0;

    @Override // defpackage.AbstractC0112Bb1
    public final void I0() {
        this.a0.getClass();
    }

    @Override // defpackage.AbstractC0112Bb1
    public final void J0() {
        this.a0.e();
    }

    @Override // defpackage.Z00
    public final void e(WD0 wd0) {
        ArrayList arrayList = this.a0.h;
        if (arrayList.size() <= 0) {
            wd0.b();
        } else {
            AbstractC8232w42.l(arrayList.get(0));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2769aF0) && TX2.b(this.a0, ((C2769aF0) obj).a0);
    }

    public final int hashCode() {
        return this.a0.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.a0 + ')';
    }
}
