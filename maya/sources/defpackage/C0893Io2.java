package defpackage;

import java.util.Iterator;

/* renamed from: Io2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0893Io2 implements VT1 {
    public final VT1 a;
    public final InterfaceC0543Ff0 b;

    public C0893Io2(VT1 vt1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = vt1;
        this.b = interfaceC0543Ff0;
    }

    @Override // defpackage.VT1
    public final Iterator iterator() {
        return new C0789Ho2(this);
    }
}
