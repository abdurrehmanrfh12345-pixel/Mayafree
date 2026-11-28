package androidx.compose.ui.input.key;

import defpackage.AbstractC0112Bb1;
import defpackage.AbstractC0840Ib1;
import defpackage.EB0;
import defpackage.InterfaceC0543Ff0;
import defpackage.TX2;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/key/KeyInputElement;", "LIb1;", "LEB0;", "ui_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public final /* data */ class KeyInputElement extends AbstractC0840Ib1 {
    public final InterfaceC0543Ff0 b;
    public final InterfaceC0543Ff0 c;

    public KeyInputElement(InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        this.b = interfaceC0543Ff0;
        this.c = interfaceC0543Ff02;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyInputElement)) {
            return false;
        }
        KeyInputElement keyInputElement = (KeyInputElement) obj;
        return TX2.b(this.b, keyInputElement.b) && TX2.b(this.c, keyInputElement.c);
    }

    public final int hashCode() {
        InterfaceC0543Ff0 interfaceC0543Ff0 = this.b;
        int hashCode = (interfaceC0543Ff0 == null ? 0 : interfaceC0543Ff0.hashCode()) * 31;
        InterfaceC0543Ff0 interfaceC0543Ff02 = this.c;
        return hashCode + (interfaceC0543Ff02 != null ? interfaceC0543Ff02.hashCode() : 0);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [Bb1, EB0] */
    @Override // defpackage.AbstractC0840Ib1
    public final AbstractC0112Bb1 m() {
        ?? abstractC0112Bb1 = new AbstractC0112Bb1();
        abstractC0112Bb1.a0 = this.b;
        abstractC0112Bb1.b0 = this.c;
        return abstractC0112Bb1;
    }

    @Override // defpackage.AbstractC0840Ib1
    public final void n(AbstractC0112Bb1 abstractC0112Bb1) {
        EB0 eb0 = (EB0) abstractC0112Bb1;
        eb0.a0 = this.b;
        eb0.b0 = this.c;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.b + ", onPreKeyEvent=" + this.c + ')';
    }
}
