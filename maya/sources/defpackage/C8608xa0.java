package defpackage;

import java.io.File;

/* renamed from: xa0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8608xa0 extends AbstractC8358wa0 {
    public boolean b;
    public File[] c;
    public int d;
    public boolean e;
    public final /* synthetic */ C0003Aa0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8608xa0(C0003Aa0 c0003Aa0, File file) {
        super(file);
        this.f = c0003Aa0;
    }

    @Override // defpackage.AbstractC0107Ba0
    public final File a() {
        int i;
        boolean z = this.e;
        C0003Aa0 c0003Aa0 = this.f;
        File file = this.a;
        if (!z && this.c == null) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = c0003Aa0.Q.c;
            if (interfaceC0543Ff0 != null && !((Boolean) interfaceC0543Ff0.l(file)).booleanValue()) {
                return null;
            }
            File[] listFiles = file.listFiles();
            this.c = listFiles;
            if (listFiles == null) {
                InterfaceC0959Jf0 interfaceC0959Jf0 = c0003Aa0.Q.e;
                if (interfaceC0959Jf0 != null) {
                    interfaceC0959Jf0.j(file, new H0(file));
                }
                this.e = true;
            }
        }
        File[] fileArr = this.c;
        if (fileArr != null && (i = this.d) < fileArr.length) {
            this.d = i + 1;
            return fileArr[i];
        }
        if (!this.b) {
            this.b = true;
            return file;
        }
        InterfaceC0543Ff0 interfaceC0543Ff02 = c0003Aa0.Q.d;
        if (interfaceC0543Ff02 != null) {
            interfaceC0543Ff02.l(file);
        }
        return null;
    }
}
