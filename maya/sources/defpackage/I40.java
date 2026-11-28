package defpackage;

import java.io.File;
import java.util.Set;

/* loaded from: classes.dex */
public final class I40 implements J40 {
    public final HQ1 a;
    public final File b;
    public final InterfaceC5420kp1 c;
    public final InterfaceC0543Ff0 d;
    public final String e;

    public I40(HQ1 hq1, File file, InterfaceC5420kp1 interfaceC5420kp1, InterfaceC0543Ff0 interfaceC0543Ff0) {
        this.a = hq1;
        this.b = file;
        this.c = interfaceC5420kp1;
        this.d = interfaceC0543Ff0;
        this.e = "sealed:" + hq1.a + ":" + hq1.h;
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
        return this.a.g;
    }

    @Override // defpackage.J40
    public final String d() {
        return this.e;
    }

    @Override // defpackage.J40
    public final G40 getEngine() {
        return this.a.d;
    }
}
