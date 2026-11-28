package androidx.compose.foundation.relocation;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C2461Xr;
import defpackage.C2565Yr;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewRequesterElement;", "LIb1;", "LYr;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final class BringIntoViewRequesterElement extends AbstractC0840Ib1 {
    public final C2461Xr b;

    public BringIntoViewRequesterElement(C2461Xr c2461Xr) {
        this.b = c2461Xr;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof BringIntoViewRequesterElement) {
                if (TX2.b(this.b, ((BringIntoViewRequesterElement) obj).b)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, Yr] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C2565Yr c2565Yr = (C2565Yr) abstractC0112Bb1;
        C2461Xr c2461Xr = c2565Yr.a0;
        if (c2461Xr instanceof C2461Xr) {
            c2461Xr.a.n(c2565Yr);
        }
        C2461Xr c2461Xr2 = this.b;
        if (c2461Xr2 instanceof C2461Xr) {
            c2461Xr2.a.c(c2565Yr);
        }
        c2565Yr.a0 = c2461Xr2;
    }
}
