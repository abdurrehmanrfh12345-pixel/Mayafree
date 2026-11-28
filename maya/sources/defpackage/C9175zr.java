package defpackage;

/* renamed from: zr, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9175zr extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C3625df0 R;
    public final /* synthetic */ C0070Ar S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9175zr(C3625df0 c3625df0, C0070Ar c0070Ar, CS cs) {
        super(2, cs);
        this.R = c3625df0;
        this.S = c0070Ar;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9175zr) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C9175zr(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C3124bf0 c;
        boolean contains;
        LX2.c(obj);
        C3625df0 c3625df0 = this.R;
        c3625df0.getClass();
        synchronized (C3625df0.h) {
            c = c3625df0.c(false);
        }
        C0070Ar c0070Ar = this.S;
        c0070Ar.getClass();
        c0070Ar.l = c.b;
        if (c0070Ar.i != 1) {
            C0142Bj c0142Bj = c.a;
            if (c0142Bj == null || !(true ^ AbstractC2396Xa2.p(c0142Bj.a))) {
                c0142Bj = null;
            }
            O7 o7 = c0070Ar.j;
            String str = o7 != null ? o7.b : null;
            if (c0142Bj == null) {
                if (str != null) {
                    c0070Ar.f.l("AGENTIC brain free model " + str + " is not usable any more (" + c.b + ") and none took its place");
                }
                c0070Ar.j = null;
            } else if (TX2.b(c0142Bj.a, str)) {
                c0070Ar.k = Boolean.valueOf(c0142Bj.c);
            } else {
                synchronized (c0070Ar) {
                    contains = c0070Ar.o.contains(c0142Bj.a);
                }
                if (!contains || str == null) {
                    InterfaceC0543Ff0 interfaceC0543Ff0 = c0070Ar.f;
                    String str2 = c0142Bj.a;
                    if (str == null) {
                        str = "none";
                    }
                    interfaceC0543Ff0.l(AT0.i("AGENTIC brain auto model=", str2, " was=", str, " - from the next round"));
                    c0070Ar.j = (O7) c0070Ar.c.j(c0142Bj.a, Boolean.TRUE);
                    c0070Ar.k = Boolean.valueOf(c0142Bj.c);
                } else {
                    c0070Ar.f.l(AT0.i("AGENTIC brain keeping ", str, " - the list's pick ", c0142Bj.a, " failed in this session"));
                }
            }
        }
        return c;
    }
}
