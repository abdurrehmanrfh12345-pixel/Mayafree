package defpackage;

import java.io.File;

/* renamed from: za0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C9108za0 extends AbstractC8358wa0 {
    public boolean b;
    public File[] c;
    public int d;
    public final /* synthetic */ C0003Aa0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9108za0(C0003Aa0 c0003Aa0, File file) {
        super(file);
        this.e = c0003Aa0;
    }

    @Override // defpackage.AbstractC0107Ba0
    public final File a() {
        InterfaceC0959Jf0 interfaceC0959Jf0;
        boolean z = this.b;
        C0003Aa0 c0003Aa0 = this.e;
        File file = this.a;
        if (!z) {
            InterfaceC0543Ff0 interfaceC0543Ff0 = c0003Aa0.Q.c;
            if (interfaceC0543Ff0 != null && !((Boolean) interfaceC0543Ff0.l(file)).booleanValue()) {
                return null;
            }
            this.b = true;
            return file;
        }
        File[] fileArr = this.c;
        if (fileArr != null && this.d >= fileArr.length) {
            InterfaceC0543Ff0 interfaceC0543Ff02 = c0003Aa0.Q.d;
            if (interfaceC0543Ff02 != null) {
                interfaceC0543Ff02.l(file);
            }
            return null;
        }
        if (fileArr == null) {
            File[] listFiles = file.listFiles();
            this.c = listFiles;
            if (listFiles == null && (interfaceC0959Jf0 = c0003Aa0.Q.e) != null) {
                interfaceC0959Jf0.j(file, new H0(file));
            }
            File[] fileArr2 = this.c;
            if (fileArr2 == null || fileArr2.length == 0) {
                InterfaceC0543Ff0 interfaceC0543Ff03 = c0003Aa0.Q.d;
                if (interfaceC0543Ff03 != null) {
                    interfaceC0543Ff03.l(file);
                }
                return null;
            }
        }
        File[] fileArr3 = this.c;
        int i = this.d;
        this.d = i + 1;
        return fileArr3[i];
    }
}
