package defpackage;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.Inflater;

/* renamed from: cH2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3280cH2 extends AbstractC8108va0 {
    public static final C5173jq1 e;
    public final C5173jq1 b;
    public final AbstractC8108va0 c;
    public final Map d;

    static {
        String str = C5173jq1.O;
        e = C3180bt0.l("/", false);
    }

    public C3280cH2(C5173jq1 c5173jq1, AbstractC8108va0 abstractC8108va0, LinkedHashMap linkedHashMap) {
        this.b = c5173jq1;
        this.c = abstractC8108va0;
        this.d = linkedHashMap;
    }

    @Override // defpackage.AbstractC8108va0
    public final void a(C5173jq1 c5173jq1, C5173jq1 c5173jq12) {
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.AbstractC8108va0
    public final void b(C5173jq1 c5173jq1) {
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.AbstractC8108va0
    public final void c(C5173jq1 c5173jq1) {
        throw new IOException("zip file systems are read-only");
    }

    @Override // defpackage.AbstractC8108va0
    public final M50 e(C5173jq1 c5173jq1) {
        M50 m50;
        Throwable th;
        C5173jq1 c5173jq12 = e;
        c5173jq12.getClass();
        C3030bH2 c3030bH2 = (C3030bH2) this.d.get(AbstractC3206c.b(c5173jq12, c5173jq1, true));
        Throwable th2 = null;
        if (c3030bH2 == null) {
            return null;
        }
        boolean z = c3030bH2.b;
        M50 m502 = new M50(!z, z, z ? null : Long.valueOf(c3030bH2.d), null, c3030bH2.f, null);
        long j = c3030bH2.g;
        if (j == -1) {
            return m502;
        }
        LA0 f = this.c.f(this.b);
        try {
            PE1 pe1 = new PE1(f.d(j));
            try {
                m50 = LU2.g(pe1, m502);
                try {
                    pe1.close();
                    th = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                try {
                    pe1.close();
                } catch (Throwable th5) {
                    AbstractC4817iP2.c(th4, th5);
                }
                th = th4;
                m50 = null;
            }
        } catch (Throwable th6) {
            if (f != null) {
                try {
                    f.close();
                } catch (Throwable th7) {
                    AbstractC4817iP2.c(th6, th7);
                }
            }
            m50 = null;
            th2 = th6;
        }
        if (th != null) {
            throw th;
        }
        try {
            f.close();
        } catch (Throwable th8) {
            th2 = th8;
        }
        if (th2 == null) {
            return m50;
        }
        throw th2;
    }

    @Override // defpackage.AbstractC8108va0
    public final LA0 f(C5173jq1 c5173jq1) {
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // defpackage.AbstractC8108va0
    public final LA0 g(C5173jq1 c5173jq1) {
        throw new IOException("zip entries are not writable");
    }

    @Override // defpackage.AbstractC8108va0
    public final InterfaceC6994r72 h(C5173jq1 c5173jq1) {
        PE1 pe1;
        Throwable th;
        C5173jq1 c5173jq12 = e;
        c5173jq12.getClass();
        C3030bH2 c3030bH2 = (C3030bH2) this.d.get(AbstractC3206c.b(c5173jq12, c5173jq1, true));
        if (c3030bH2 == null) {
            throw new FileNotFoundException("no such file: " + c5173jq1);
        }
        LA0 f = this.c.f(this.b);
        try {
            pe1 = new PE1(f.d(c3030bH2.g));
            try {
                f.close();
                th = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            if (f != null) {
                try {
                    f.close();
                } catch (Throwable th4) {
                    AbstractC4817iP2.c(th3, th4);
                }
            }
            pe1 = null;
            th = th3;
        }
        if (th != null) {
            throw th;
        }
        LU2.g(pe1, null);
        int i = c3030bH2.e;
        long j = c3030bH2.d;
        return i == 0 ? new C7112rb0(pe1, j, true) : new C7112rb0(new C3947ex0(new C7112rb0(pe1, c3030bH2.c, true), new Inflater(true)), j, false);
    }
}
