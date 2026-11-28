package defpackage;

import java.util.Iterator;

/* renamed from: xb0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8612xb0 implements VT1 {
    public final VT1 a;
    public final InterfaceC0543Ff0 b;
    public final InterfaceC0543Ff0 c;

    public C8612xb0(VT1 vt1, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02) {
        this.a = vt1;
        this.b = interfaceC0543Ff0;
        this.c = interfaceC0543Ff02;
    }

    @Override // defpackage.VT1
    public final Iterator iterator() {
        return new C8362wb0(this);
    }
}
