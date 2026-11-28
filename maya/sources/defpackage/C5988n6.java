package defpackage;

/* renamed from: n6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5988n6 {
    public final InterfaceC0543Ff0 a;
    public Boolean b;
    public Boolean c;
    public final StringBuilder d;
    public volatile Boolean e;
    public final NL f;
    public volatile boolean g;

    public C5988n6(boolean z, boolean z2, C5488l6 c5488l6) {
        this.a = c5488l6;
        this.b = z ? null : Boolean.TRUE;
        this.c = z2 ? null : Boolean.TRUE;
        this.d = new StringBuilder();
        this.f = AbstractC6717q03.a();
        b();
    }

    public final synchronized void a(boolean z) {
        if (this.c == null) {
            this.c = Boolean.valueOf(z);
            b();
        }
    }

    public final void b() {
        if (this.e != null) {
            return;
        }
        Boolean bool = this.b;
        Boolean bool2 = this.c;
        Boolean bool3 = Boolean.FALSE;
        if (TX2.b(bool, bool3) || TX2.b(bool2, bool3)) {
            this.d.setLength(0);
            this.e = bool3;
            this.f.h0(bool3);
            return;
        }
        Boolean bool4 = Boolean.TRUE;
        if (TX2.b(bool, bool4) && TX2.b(bool2, bool4)) {
            this.e = bool4;
            if (this.d.length() > 0) {
                this.a.l(this.d.toString());
                this.d.setLength(0);
            }
            this.f.h0(bool4);
        }
    }

    public final synchronized void c(String str) {
        try {
            if (this.g) {
                return;
            }
            Boolean bool = this.e;
            if (TX2.b(bool, Boolean.TRUE)) {
                this.a.l(str);
            } else if (!TX2.b(bool, Boolean.FALSE) && bool == null) {
                this.d.append(str);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
