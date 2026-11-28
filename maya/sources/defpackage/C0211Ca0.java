package defpackage;

import java.io.File;
import java.util.Iterator;

/* renamed from: Ca0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0211Ca0 implements VT1 {
    public final File a;
    public final int b;
    public final InterfaceC0543Ff0 c;
    public final InterfaceC0543Ff0 d;
    public final InterfaceC0959Jf0 e;
    public final int f;

    public C0211Ca0(File file, int i, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0543Ff0 interfaceC0543Ff02, InterfaceC0959Jf0 interfaceC0959Jf0, int i2) {
        this.a = file;
        this.b = i;
        this.c = interfaceC0543Ff0;
        this.d = interfaceC0543Ff02;
        this.e = interfaceC0959Jf0;
        this.f = i2;
    }

    @Override // defpackage.VT1
    public final Iterator iterator() {
        return new C0003Aa0(this);
    }
}
