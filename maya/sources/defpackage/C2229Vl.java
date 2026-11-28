package defpackage;

import android.util.Size;

/* renamed from: Vl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2229Vl {
    public String a;
    public Integer b;
    public int c;
    public Size d;
    public Integer e;
    public C2437Xl f;
    public Integer g;
    public Integer h;
    public Integer i;

    public final C2333Wl a() {
        String str = this.a == null ? " mimeType" : "";
        if (this.b == null) {
            str = str.concat(" profile");
        }
        if (this.c == 0) {
            str = AbstractC5894mj.j(str, " inputTimebase");
        }
        if (this.d == null) {
            str = AbstractC5894mj.j(str, " resolution");
        }
        if (this.e == null) {
            str = AbstractC5894mj.j(str, " colorFormat");
        }
        if (this.f == null) {
            str = AbstractC5894mj.j(str, " dataSpace");
        }
        if (this.g == null) {
            str = AbstractC5894mj.j(str, " frameRate");
        }
        if (this.h == null) {
            str = AbstractC5894mj.j(str, " IFrameInterval");
        }
        if (this.i == null) {
            str = AbstractC5894mj.j(str, " bitrate");
        }
        if (str.isEmpty()) {
            return new C2333Wl(this.a, this.b.intValue(), this.c, this.d, this.e.intValue(), this.f, this.g.intValue(), this.h.intValue(), this.i.intValue());
        }
        throw new IllegalStateException("Missing required properties:".concat(str));
    }
}
