package defpackage;

import android.view.Choreographer;

/* renamed from: pc, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6616pc extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6616pc) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new AbstractC8122vd2(2, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Choreographer.getInstance();
    }
}
