package defpackage;

import java.io.File;

/* loaded from: classes.dex */
public final class ZY extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ File P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ZY(File file, int i) {
        super(1);
        this.O = i;
        this.P = file;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                return Boolean.valueOf(new File(this.P, (String) obj).exists());
            case 1:
                String str = (String) obj;
                File file = this.P;
                return Boolean.valueOf(new File(file, str).exists() || C2848aZ.b.contains(new File(file, str).getAbsolutePath()));
            default:
                return Boolean.valueOf(new File(this.P, (String) obj).exists());
        }
    }
}
