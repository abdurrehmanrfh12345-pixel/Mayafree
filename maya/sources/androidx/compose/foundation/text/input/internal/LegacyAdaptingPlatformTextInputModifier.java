package androidx.compose.foundation.text.input.internal;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C5783mH0;
import defpackage.C7032rH0;
import defpackage.C7111rb;
import defpackage.C8900yk2;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/input/internal/LegacyAdaptingPlatformTextInputModifier;", "LIb1;", "LmH0;", "foundation_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final /* data */ class LegacyAdaptingPlatformTextInputModifier extends AbstractC0840Ib1 {
    public final C7111rb b;
    public final C7032rH0 c;
    public final C8900yk2 d;

    public LegacyAdaptingPlatformTextInputModifier(C7111rb c7111rb, C7032rH0 c7032rH0, C8900yk2 c8900yk2) {
        this.b = c7111rb;
        this.c = c7032rH0;
        this.d = c8900yk2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacyAdaptingPlatformTextInputModifier)) {
            return false;
        }
        LegacyAdaptingPlatformTextInputModifier legacyAdaptingPlatformTextInputModifier = (LegacyAdaptingPlatformTextInputModifier) obj;
        return TX2.b(this.b, legacyAdaptingPlatformTextInputModifier.b) && TX2.b(this.c, legacyAdaptingPlatformTextInputModifier.c) && TX2.b(this.d, legacyAdaptingPlatformTextInputModifier.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        return new C5783mH0(this.b, this.c, this.d);
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        C5783mH0 c5783mH0 = (C5783mH0) abstractC0112Bb1;
        if (c5783mH0.Z) {
            c5783mH0.a0.f();
            c5783mH0.a0.k(c5783mH0);
        }
        C7111rb c7111rb = this.b;
        c5783mH0.a0 = c7111rb;
        if (c5783mH0.Z) {
            if (c7111rb.a != null) {
                throw new IllegalStateException("Expected textInputModifierNode to be null".toString());
            }
            c7111rb.a = c5783mH0;
        }
        c5783mH0.b0 = this.c;
        c5783mH0.c0 = this.d;
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.b + ", legacyTextFieldState=" + this.c + ", textFieldSelectionManager=" + this.d + ')';
    }
}
