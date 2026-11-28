package defpackage;

/* renamed from: So, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1929So {
    public final boolean a;
    public boolean b;
    public final Object c;

    public C1929So(C1825Ro c1825Ro, boolean z, boolean z2) {
        this.c = c1825Ro;
        this.a = z;
        this.b = z2;
    }

    public String a() {
        if (this.b) {
            return this.a ? "her" : "his";
        }
        this.b = true;
        return AbstractC6454oy.g(new StringBuilder(), (String) this.c, "'s");
    }

    public boolean b() {
        if (!this.a) {
            C1825Ro c1825Ro = (C1825Ro) this.c;
            if (!c1825Ro.a || c1825Ro.e) {
                return true;
            }
        }
        return false;
    }

    public boolean c() {
        if (!this.a && !this.b) {
            C1825Ro c1825Ro = (C1825Ro) this.c;
            if (!c1825Ro.a || c1825Ro.b) {
                return true;
            }
        }
        return false;
    }

    public String d() {
        C1825Ro c1825Ro = (C1825Ro) this.c;
        boolean z = c1825Ro.a;
        if (!z) {
            return "POWER saver off";
        }
        return AbstractC5894mj.k(b() ? "character" : "orb", " hotword=", c() ? "on" : "off", AbstractC8195vw.o("POWER saver on: guardian=", (!z || c1825Ro.d) ? "on" : "off", " screen=", (!z || c1825Ro.c) ? "on" : "off", " proactive=off hero="));
    }

    public C1929So(String str, boolean z) {
        this.c = str;
        this.a = z;
    }
}
