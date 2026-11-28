package defpackage;

import java.util.HashSet;

/* renamed from: km0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5407km0 {
    public final InterfaceC0439Ef0 a;
    public boolean b;
    public final HashSet c = new HashSet();
    public String d;
    public int e;
    public long f;
    public long g;
    public long h;

    public C5407km0(InterfaceC0439Ef0 interfaceC0439Ef0) {
        this.a = interfaceC0439Ef0;
    }

    public final void a() {
        if (this.b && this.c.isEmpty() && ((Number) this.a.a()).longValue() - this.h >= 35000) {
            this.b = false;
            this.e = 0;
        }
    }

    public final void b() {
        if (!this.b) {
            this.g++;
        }
        this.b = true;
        this.e = 0;
        this.h = ((Number) this.a.a()).longValue();
    }
}
