package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

/* renamed from: qK1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C6796qK1 extends AbstractC8108va0 {
    public static final C5173jq1 e;
    public final ClassLoader b;
    public final AbstractC8108va0 c = AbstractC8108va0.a;
    public final C0021Ae2 d = new C0021Ae2(new C5776mF1(this, 1));

    static {
        String str = C5173jq1.O;
        e = C3180bt0.l("/", false);
    }

    public C6796qK1(ClassLoader classLoader) {
        this.b = classLoader;
    }

    @Override // defpackage.AbstractC8108va0
    public final void a(C5173jq1 c5173jq1, C5173jq1 c5173jq12) {
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.AbstractC8108va0
    public final void b(C5173jq1 c5173jq1) {
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.AbstractC8108va0
    public final void c(C5173jq1 c5173jq1) {
        throw new IOException(this + " is read-only");
    }

    @Override // defpackage.AbstractC8108va0
    public final M50 e(C5173jq1 c5173jq1) {
        if (!C1310Mp0.d(c5173jq1)) {
            return null;
        }
        C5173jq1 c5173jq12 = e;
        c5173jq12.getClass();
        String p = AbstractC3206c.b(c5173jq12, c5173jq1, true).d(c5173jq12).N.p();
        for (C1727Qp1 c1727Qp1 : (List) this.d.getValue()) {
            M50 e2 = ((AbstractC8108va0) c1727Qp1.N).e(((C5173jq1) c1727Qp1.O).e(p));
            if (e2 != null) {
                return e2;
            }
        }
        return null;
    }

    @Override // defpackage.AbstractC8108va0
    public final LA0 f(C5173jq1 c5173jq1) {
        if (!C1310Mp0.d(c5173jq1)) {
            throw new FileNotFoundException("file not found: " + c5173jq1);
        }
        C5173jq1 c5173jq12 = e;
        c5173jq12.getClass();
        String p = AbstractC3206c.b(c5173jq12, c5173jq1, true).d(c5173jq12).N.p();
        for (C1727Qp1 c1727Qp1 : (List) this.d.getValue()) {
            try {
                return ((AbstractC8108va0) c1727Qp1.N).f(((C5173jq1) c1727Qp1.O).e(p));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + c5173jq1);
    }

    @Override // defpackage.AbstractC8108va0
    public final LA0 g(C5173jq1 c5173jq1) {
        throw new IOException("resources are not writable");
    }

    @Override // defpackage.AbstractC8108va0
    public final InterfaceC6994r72 h(C5173jq1 c5173jq1) {
        if (!C1310Mp0.d(c5173jq1)) {
            throw new FileNotFoundException("file not found: " + c5173jq1);
        }
        C5173jq1 c5173jq12 = e;
        c5173jq12.getClass();
        InputStream resourceAsStream = this.b.getResourceAsStream(AbstractC3206c.b(c5173jq12, c5173jq1, false).d(c5173jq12).N.p());
        if (resourceAsStream != null) {
            Logger logger = AbstractC1907Si1.a;
            return new C0450Ei(1, resourceAsStream, new Object());
        }
        throw new FileNotFoundException("file not found: " + c5173jq1);
    }
}
