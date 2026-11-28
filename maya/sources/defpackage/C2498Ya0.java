package defpackage;

import java.util.Iterator;

/* renamed from: Ya0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C2498Ya0 implements VT1 {
    public final VT1 a;
    public final boolean b;
    public final InterfaceC0543Ff0 c;

    public C2498Ya0(VT1 vt1, boolean z, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = vt1;
        this.b = z;
        this.c = interfaceC0543Ff0;
    }

    @Override // defpackage.VT1
    public final Iterator iterator() {
        return new C2394Xa0(this);
    }
}
