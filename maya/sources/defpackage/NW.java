package defpackage;

import java.util.Iterator;

/* loaded from: classes2.dex */
public final class NW implements VT1 {
    public final CharSequence a;
    public final int b;
    public final int c;
    public final InterfaceC0959Jf0 d;

    public NW(CharSequence charSequence, int i, int i2, InterfaceC0959Jf0 interfaceC0959Jf0) {
        this.a = charSequence;
        this.b = i;
        this.c = i2;
        this.d = interfaceC0959Jf0;
    }

    @Override // defpackage.VT1
    public final Iterator iterator() {
        return new MW(this);
    }
}
