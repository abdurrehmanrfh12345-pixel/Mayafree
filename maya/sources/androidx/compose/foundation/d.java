package androidx.compose.foundation;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.C7121rd1;
import defpackage.C9113zb1;
import defpackage.InterfaceC0216Cb1;

/* loaded from: classes.dex */
public abstract class d {
    static {
        new AbstractC0840Ib1() { // from class: androidx.compose.foundation.FocusableKt$FocusableInNonTouchModeElement$1
            public final boolean equals(Object obj) {
                return this == obj;
            }

            public final int hashCode() {
                return System.identityHashCode(this);
            }

            @Override // defpackage.AbstractC0840Ib1
            public final AbstractC0112Bb1 m() {
                return new AbstractC0112Bb1();
            }

            @Override // defpackage.AbstractC0840Ib1
            public final /* bridge */ /* synthetic */ void n(AbstractC0112Bb1 abstractC0112Bb1) {
            }
        };
    }

    public static final InterfaceC0216Cb1 a(InterfaceC0216Cb1 interfaceC0216Cb1, boolean z, C7121rd1 c7121rd1) {
        return interfaceC0216Cb1.k(z ? new FocusableElement(c7121rd1) : C9113zb1.b);
    }
}
