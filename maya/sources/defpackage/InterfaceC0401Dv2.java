package defpackage;

/* renamed from: Dv2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0401Dv2 {
    default AbstractC0089Av2 a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default AbstractC0089Av2 b(Class cls, C5872md1 c5872md1) {
        return a(cls);
    }

    default AbstractC0089Av2 c(WF wf, C5872md1 c5872md1) {
        return b(wf.a(), c5872md1);
    }
}
