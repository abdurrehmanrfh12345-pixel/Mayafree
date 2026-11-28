package defpackage;

import java.io.File;
import java.util.Set;

/* loaded from: classes.dex */
public final class H40 implements J40 {
    public final C0920Iv1 a;
    public final File b;
    public final String c;

    public H40(C0920Iv1 c0920Iv1, File file) {
        this.a = c0920Iv1;
        this.b = file;
        this.c = "plain:" + c0920Iv1.a + ":" + c0920Iv1.g + ":" + new File(file, "bundle.json").lastModified();
    }

    @Override // defpackage.J40
    public final InterfaceC7669tp1 a() {
        return this.a.e;
    }

    @Override // defpackage.J40
    public final String b() {
        return this.a.a;
    }

    @Override // defpackage.J40
    public final Set c() {
        return this.a.f;
    }

    @Override // defpackage.J40
    public final String d() {
        return this.c;
    }

    @Override // defpackage.J40
    public final G40 getEngine() {
        return this.a.d;
    }
}
