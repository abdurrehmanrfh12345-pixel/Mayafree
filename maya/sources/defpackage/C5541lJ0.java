package defpackage;

import java.util.List;

/* renamed from: lJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5541lJ0 extends AbstractC5791mJ0 {
    @Override // defpackage.AbstractC5791mJ0
    public final void a(Object obj, long j) {
        ((AbstractC5963n0) ((InterfaceC1762Qy0) AbstractC9178zr2.c.i(obj, j))).N = false;
    }

    @Override // defpackage.AbstractC5791mJ0
    public final void b(Object obj, Object obj2, long j) {
        AbstractC8928yr2 abstractC8928yr2 = AbstractC9178zr2.c;
        InterfaceC1762Qy0 interfaceC1762Qy0 = (InterfaceC1762Qy0) abstractC8928yr2.i(obj, j);
        InterfaceC1762Qy0 interfaceC1762Qy02 = (InterfaceC1762Qy0) abstractC8928yr2.i(obj2, j);
        int size = interfaceC1762Qy0.size();
        int size2 = interfaceC1762Qy02.size();
        if (size > 0 && size2 > 0) {
            if (!((AbstractC5963n0) interfaceC1762Qy0).N) {
                interfaceC1762Qy0 = interfaceC1762Qy0.mutableCopyWithCapacity(size2 + size);
            }
            interfaceC1762Qy0.addAll(interfaceC1762Qy02);
        }
        if (size > 0) {
            interfaceC1762Qy02 = interfaceC1762Qy0;
        }
        AbstractC9178zr2.s(obj, j, interfaceC1762Qy02);
    }

    @Override // defpackage.AbstractC5791mJ0
    public final List c(Object obj, long j) {
        InterfaceC1762Qy0 interfaceC1762Qy0 = (InterfaceC1762Qy0) AbstractC9178zr2.c.i(obj, j);
        if (((AbstractC5963n0) interfaceC1762Qy0).N) {
            return interfaceC1762Qy0;
        }
        int size = interfaceC1762Qy0.size();
        InterfaceC1762Qy0 mutableCopyWithCapacity = interfaceC1762Qy0.mutableCopyWithCapacity(size == 0 ? 10 : size * 2);
        AbstractC9178zr2.s(obj, j, mutableCopyWithCapacity);
        return mutableCopyWithCapacity;
    }
}
